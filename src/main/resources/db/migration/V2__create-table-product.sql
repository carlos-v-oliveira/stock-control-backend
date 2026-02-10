CREATE TABLE product (
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    code VARCHAR(100) NOT NULL,
    name VARCHAR(250) NOT NULL,
    price NUMERIC(10,2) NOT NULL CHECK (price >=0),
    raw_materials JSONB NOT NULL DEFAULT '[]'
);