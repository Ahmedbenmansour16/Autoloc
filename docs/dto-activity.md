# DTO activity

Both scenarios are implemented in the local project's `dto` branch. The existing
CRUD endpoints are retained; the activity has dedicated DTO controllers.

## Configuration

The application uses port **9090** by default. Start it with `bash mvnw spring-boot:run`
and open `http://localhost:9090/swagger-ui/index.html`.

MapStruct generates `ClientMapperImpl` and `ReservationMapperImpl` during Maven
compilation. Lombok and MapStruct processors, including their binding processor,
are configured in `pom.xml`.

Email and telephone are optional. Because the activity's request does not contain
`numPermis`, the licence number is also optional for this exercise. Unique indexes
are retained. The service sets `dateInscription` on creation.

For an existing MySQL schema whose columns are still NOT NULL, run
`docs/sql/dto-client-nullability.sql` against the selected AutoLoc database.
The script does not delete records. New schemas use the entity's nullable columns.

## Scenario 1: clients

POST `/api/clients` with Content-Type `application/json`:

```json
{"nom":"Ben Ali","prenom":"Ahmed","email":"ahmed@example.com","telephone":"22123456"}
```

Repeat with only required fields:

```json
{"nom":"Trabelsi","prenom":"Sara"}
```

Both return HTTP 200 with `id`, `nom`, `prenom`, and `telephone` only.
The generated ID is mapped from the entity's `idClient`. Email and entity
relationships are excluded from responses. GET `/api/clients/{id}` returns the
same DTO, or HTTP 404 for an unknown ID. Missing or blank names, invalid email,
and fields exceeding the entity's column lengths return HTTP 400.

## Scenario 2: reservations

- GET `/api/reservations`
- GET `/api/reservations/client/{idClient}`

Responses are arrays containing `idReservation`, `dateDebut`, `dateFin`, `statut`,
`nomClient`, `prenomClient`, `marqueVehicule`, `modeleVehicule`, and
`immatriculationVehicule`. They contain no nested Client, Vehicule, or Contrat
objects. Empty results return `[]`; missing relationships produce null flattened
fields. Use existing reservations linked to a client and vehicle to see their
details. The existing repository query filters by client ID.

## Verification

Run `bash mvnw test`. Tests use only a temporary H2 database, not local MySQL.
HTTP integration tests cover creation with/without optional fields, response
field restrictions, validation, client lookup/404, flattened reservations,
client filtering, empty results, and missing relationships. Mapping is verified
with Open EntityManager in View disabled so conversion occurs in the service
transaction.
