CREATE EXTENSION IF NOT EXISTS "pgcrypto";

CREATE TABLE raw_material (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    name VARCHAR(250) NOT NULL,
    quantity INTEGER DEFAULT 0 CHECK (quantity >=0)
);