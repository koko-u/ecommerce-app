SELECT "id",
       "sku",
       "name",
       "description",
       "unit_price",
       "image_url",
       "is_active",
       "units_in_stock"
FROM "products"
WHERE "sku" = :sku;
