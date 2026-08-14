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
FROM "products" AS P
         LEFT OUTER JOIN
     "product_categories" AS PC
     ON
         P.id = PC.product_id
         LEFT OUTER JOIN
     "categories" AS C
     ON
         PC.category_id = C.id
ORDER BY P.id,
         C.id;