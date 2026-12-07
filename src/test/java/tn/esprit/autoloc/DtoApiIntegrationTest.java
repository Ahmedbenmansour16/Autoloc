package tn.esprit.autoloc;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DtoApiIntegrationTest {
    @LocalServerPort
    private int port;

    @Autowired private ObjectMapper json;
    @Autowired private ClientRepository clients;
    @Autowired private VehiculeRepository vehicules;
    @Autowired private ReservationRepository reservations;

    private final HttpClient http = HttpClient.newHttpClient();

    @BeforeEach
    void clearTestDatabase() {
        reservations.deleteAll();
        vehicules.deleteAll();
        clients.deleteAll();
    }

    @Test
    void createsAndReadsClientWithoutExposingEntityFields() throws Exception {
        var response = post("/api/clients", """
                {"nom":"Ben Ali","prenom":"Ahmed",
                 "email":"ahmed@example.com","telephone":"22123456"}
                """);
        assertEquals(200, response.statusCode());
        JsonNode body = json.readTree(response.body());
        long id = body.get("id").asLong();
        assertTrue(id > 0);
        assertEquals("Ben Ali", body.get("nom").asText());
        assertEquals("Ahmed", body.get("prenom").asText());
        assertEquals("22123456", body.get("telephone").asText());
        assertEquals(4, body.size());
        assertFalse(body.has("email"));
        assertFalse(body.has("numPermis"));
        assertFalse(body.has("reservations"));

        Client saved = clients.findById(id).orElseThrow();
        assertEquals("ahmed@example.com", saved.getEmail());
        assertNotNull(saved.getDateInscription());
        var read = get("/api/clients/" + id);
        assertEquals(200, read.statusCode());
        assertEquals(body, json.readTree(read.body()));
        assertEquals(404, get("/api/clients/99999999").statusCode());
    }

    @Test
    void acceptsOptionalFieldsAndRejectsInvalidNamesAndEmail() throws Exception {
        for (int i = 0; i < 2; i++) {
            var response = post("/api/clients", """
                    {"nom":"Trabelsi","prenom":"Sara"}
                    """);
            assertEquals(200, response.statusCode());
            JsonNode dto = json.readTree(response.body());
            Client saved = clients.findById(dto.get("id").asLong()).orElseThrow();
            assertNull(saved.getEmail());
            assertNull(saved.getTelephone());
            assertNull(saved.getNumPermis());
        }
        for (String invalid : new String[] {
                "{\"prenom\":\"Ahmed\"}",
                "{\"nom\":\"Ben Ali\"}",
                "{\"nom\":\"   \",\"prenom\":\"Ahmed\"}",
                "{\"nom\":\"Ali\",\"prenom\":\"Ahmed\",\"email\":\"invalid\"}"
        }) {
            assertEquals(400, post("/api/clients", invalid).statusCode());
        }
        assertEquals(2, clients.count());
    }

    @Test
    void listsFlattenedReservationsAndFiltersByClient() throws Exception {
        assertEquals(0, json.readTree(get("/api/reservations").body()).size());
        Client first = client("Ben Ali", "Ahmed");
        Client second = client("Trabelsi", "Sara");
        Vehicule vehicle = new Vehicule();
        vehicle.setImmatriculation("123-TUN-456");
        vehicle.setMarque("Renault");
        vehicle.setModele("Clio");
        vehicle.setCategorie(CategorieVehicule.CITADINE);
        vehicle.setTarifJournalier(new BigDecimal("80.00"));
        vehicle.setStatut(StatutVehicule.DISPONIBLE);
        vehicle = vehicules.save(vehicle);
        Reservation linked = reservation(first, vehicle);
        reservation(second, vehicle);
        Reservation unlinked = reservation(null, null);

        var allResponse = get("/api/reservations");
        assertEquals(200, allResponse.statusCode());
        JsonNode all = json.readTree(allResponse.body());
        assertEquals(3, all.size());
        for (JsonNode item : all) {
            assertEquals(9, item.size());
            assertFalse(item.has("client"));
            assertFalse(item.has("vehicule"));
            assertFalse(item.has("contrat"));
            if (item.get("idReservation").asLong() == unlinked.getIdReservation()) {
                assertTrue(item.get("nomClient").isNull());
                assertTrue(item.get("marqueVehicule").isNull());
            }
        }

        var filteredResponse = get("/api/reservations/client/" + first.getIdClient());
        assertEquals(200, filteredResponse.statusCode());
        JsonNode filtered = json.readTree(filteredResponse.body());
        assertEquals(1, filtered.size());
        JsonNode item = filtered.get(0);
        assertEquals(linked.getIdReservation().longValue(), item.get("idReservation").asLong());
        assertEquals("2026-12-10", item.get("dateDebut").asText());
        assertEquals("2026-12-12", item.get("dateFin").asText());
        assertEquals("CONFIRMEE", item.get("statut").asText());
        assertEquals("Ben Ali", item.get("nomClient").asText());
        assertEquals("Ahmed", item.get("prenomClient").asText());
        assertEquals("Renault", item.get("marqueVehicule").asText());
        assertEquals("Clio", item.get("modeleVehicule").asText());
        assertEquals("123-TUN-456", item.get("immatriculationVehicule").asText());
        var empty = get("/api/reservations/client/99999999");
        assertEquals(200, empty.statusCode());
        assertEquals(0, json.readTree(empty.body()).size());
    }

    private Client client(String nom, String prenom) {
        Client client = new Client();
        client.setNom(nom);
        client.setPrenom(prenom);
        return clients.save(client);
    }

    private Reservation reservation(Client client, Vehicule vehicle) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(LocalDate.of(2026, 12, 10));
        reservation.setDateFin(LocalDate.of(2026, 12, 12));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setClient(client);
        reservation.setVehicule(vehicle);
        return reservations.save(reservation);
    }

    private HttpResponse<String> get(String path) throws Exception {
        return http.send(HttpRequest.newBuilder(uri(path)).GET().build(),
                HttpResponse.BodyHandlers.ofString());
    }

    private HttpResponse<String> post(String path, String body) throws Exception {
        return http.send(HttpRequest.newBuilder(uri(path))
                        .header("Content-Type", "application/json")
                        .POST(HttpRequest.BodyPublishers.ofString(body)).build(),
                HttpResponse.BodyHandlers.ofString());
    }

    private URI uri(String path) {
        return URI.create("http://localhost:" + port + path);
    }
}
