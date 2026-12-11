CREATE TABLE IF NOT EXISTS franchises (
    franchise_id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS branches (
    branch_id BIGSERIAL PRIMARY KEY,
    franchise_id BIGINT NOT NULL REFERENCES franchises (franchise_id) ON DELETE CASCADE,
    name VARCHAR(150) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    product_id BIGSERIAL PRIMARY KEY,
    branch_id BIGINT NOT NULL REFERENCES branches (branch_id) ON DELETE CASCADE,
    name VARCHAR(150) NOT NULL,
    stock INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0)
);

CREATE INDEX IF NOT EXISTS idx_branches_franchise_id ON branches (franchise_id);
CREATE INDEX IF NOT EXISTS idx_products_branch_id ON products (branch_id);
