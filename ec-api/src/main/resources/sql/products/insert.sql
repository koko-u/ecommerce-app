INSERT INTO "products" ("sku",
                        "name",
                        "description",
                        "unit_price",
                        "image_url",
                        "is_active",
                        "units_in_stock")
VALUES (:sku,
        :name,
        :description,
        :unit_price,
        :image_url,
        :is_active,
        :units_in_stock)
RETURNING "id";