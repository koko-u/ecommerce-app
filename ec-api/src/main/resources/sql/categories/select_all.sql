SELECT C.id,
       C.name,
       P.id             AS product_id,
       P.sku            AS product_sku,
       P.name           AS product_name,
       P.description    AS product_description,
       P.unit_price     AS product_unit_price,
       P.image_url      AS product_image_url,
       P.is_active      AS product_is_active,
       P.units_in_stock AS product_units_in_stock
FROM "categories" AS C
         LEFT OUTER JOIN
     "product_categories" AS PC
     ON
         C."id" = PC."category_id"
         LEFT OUTER JOIN
     "products" AS P
     ON
         PC."product_id" = P."id"
;