-- Select your existing AutoLoc MySQL database before executing this migration.
-- Email and telephone are optional in the activity. The request DTO does not
-- include numPermis, which is therefore also optional for this exercise.
-- Existing records and unique indexes are preserved.
ALTER TABLE client
    MODIFY COLUMN email VARCHAR(100) NULL,
    MODIFY COLUMN telephone VARCHAR(20) NULL,
    MODIFY COLUMN num_permis VARCHAR(30) NULL;
