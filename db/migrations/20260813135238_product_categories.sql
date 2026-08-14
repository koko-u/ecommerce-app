-- migrate:up
CREATE TABLE IF NOT EXISTS "product_categories"
(
    "product_id"  BIGINT NOT NULL,
    "category_id" BIGINT NOT NULL,
    CONSTRAINT "product_categories_pkey" PRIMARY KEY ("product_id", "category_id"),
    CONSTRAINT "product_categories_product_id_fkey" FOREIGN KEY ("product_id") REFERENCES "products" ("id") ON DELETE CASCADE,
    CONSTRAINT "product_categories_category_id_fkey" FOREIGN KEY ("category_id") REFERENCES "categories" ("id") ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS "idx_product_categories_product_id" ON "product_categories" USING btree ("product_id");
CREATE INDEX IF NOT EXISTS "idx_product_categories_category_id" ON "product_categories" USING btree ("category_id");

-- migrate:down
DROP TABLE IF EXISTS "product_categories";
