-- migrate:up
CREATE TABLE IF NOT EXISTS "categories"
(
    "id"         BIGINT       NOT NULL GENERATED ALWAYS AS IDENTITY,
    "name"       VARCHAR(255) NOT NULL,
    "created_at" TIMESTAMPTZ  NOT NULL DEFAULT now(),
    "updated_at" TIMESTAMPTZ  NOT NULL DEFAULT now(),
    CONSTRAINT "categories_pkey" PRIMARY KEY ("id")
);

CREATE INDEX IF NOT EXISTS "idx_categories_name" ON "categories" ("name");
CREATE INDEX IF NOT EXISTS "idx_categories_name_like" ON "categories" USING gin ("name" gin_trgm_ops);

CREATE OR REPLACE TRIGGER "tgr_categories_update_at"
    BEFORE UPDATE
    ON "categories"
    FOR EACH ROW
EXECUTE PROCEDURE moddatetime("updated_at");

-- migrate:down
DROP TABLE IF EXISTS "categories";
