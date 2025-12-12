-- Align jobs table with fields used by the friend's project UI and filters
-- This migration is designed for PostgreSQL

BEGIN;

ALTER TABLE jobs
    ADD COLUMN IF NOT EXISTS location_name VARCHAR(255),
    ADD COLUMN IF NOT EXISTS location_latitude NUMERIC(9,6),
    ADD COLUMN IF NOT EXISTS location_longitude NUMERIC(9,6),
    ADD COLUMN IF NOT EXISTS modality VARCHAR(20),
    ADD COLUMN IF NOT EXISTS seniority VARCHAR(20),
    ADD COLUMN IF NOT EXISTS is_canadian_opportunity BOOLEAN DEFAULT FALSE;

-- Optional data quality constraints based on expected enum-like values
DO $$ BEGIN
    ALTER TABLE jobs
        ADD CONSTRAINT chk_jobs_modality
        CHECK (modality IS NULL OR modality IN ('Presencial','Hibrido','Remoto'));
EXCEPTION WHEN duplicate_object THEN NULL; END $$;

DO $$ BEGIN
    ALTER TABLE jobs
        ADD CONSTRAINT chk_jobs_seniority
        CHECK (seniority IS NULL OR seniority IN ('Junior','Pleno','Senior'));
EXCEPTION WHEN duplicate_object THEN NULL; END $$;

-- Helpful indexes for common filters
CREATE INDEX IF NOT EXISTS idx_jobs_is_canadian_opportunity ON jobs (is_canadian_opportunity);
CREATE INDEX IF NOT EXISTS idx_jobs_location_name ON jobs (location_name);

COMMIT;