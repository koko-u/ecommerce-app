-- migrate:up
CREATE TABLE IF NOT EXISTS "products"
(
    "id"             BIGINT         NOT NULL GENERATED ALWAYS AS IDENTITY,
    "sku"            VARCHAR(255)   NOT NULL,
    "name"           VARCHAR(255)   NOT NULL,
    "description"    TEXT           NULL,
    "unit_price"     DECIMAL(13, 2) NOT NULL DEFAULT 0,
    "image_url"      VARCHAR(2048)  NULL,
    "is_active"      BOOLEAN        NOT NULL DEFAULT TRUE,
    "units_in_stock" INTEGER        NOT NULL DEFAULT 0,
    "created_at"     TIMESTAMPTZ    NOT NULL DEFAULT now(),
    "updated_at"     TIMESTAMPTZ    NOT NULL DEFAULT now(),
    CONSTRAINT "products_pkey" PRIMARY KEY ("id"),
    CONSTRAINT "uq_products_sku" UNIQUE ("sku")
);

CREATE INDEX IF NOT EXISTS "idx_products_name" ON "products" ("name");
CREATE INDEX IF NOT EXISTS "idx_products_name_like" ON "products" USING gin ("name" gin_trgm_ops);
CREATE INDEX IF NOT EXISTS "idx_products_active" ON "products" ("is_active");


CREATE OR REPLACE TRIGGER "tgr_products_update_at"
    BEFORE UPDATE
    ON "products"
    FOR EACH ROW
EXECUTE PROCEDURE moddatetime("updated_at");

-- migrate:down
DROP TABLE IF EXISTS "products";

