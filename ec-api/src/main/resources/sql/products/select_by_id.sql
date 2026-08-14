WITH "target_row" AS (SELECT "id",
                             "sku",
                             "name",
                             "description",
                             "unit_price",
                             "image_url",
                             "is_active",
                             "units_in_stock"
                      FROM "products"
                      WHERE "id" = :id)
SELECT P.id,
       P.sku,
       P.name,
       P.description,
       P.unit_price,
       P.image_url,
       P.is_active,
       P.units_in_stock,
       C.id   AS "category_id",
       C.name AS "category_name"
FROM "target_row" AS P
         LEFT OUTER JOIN
     "product_categories" AS PC
     ON
         P.id = PC.product_id
         LEFT OUTER JOIN
     "categories" AS C
     ON
         PC.category_id = C.id