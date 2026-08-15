-- 'names' parameter should be passed by
-- .param("names", SqlArrayValue("text", *names))
-- where names variable is an array of strings: Array<String>
WITH "params" AS (SELECT unnest(:categoryNames) AS "name"),
     "target_categories" AS (SELECT C."id" AS "category_id"
                             FROM "categories" AS C
                                      INNER JOIN
                                  "params" AS P
                                  ON
                                      C."name" = P."name")
INSERT
INTO "product_categories" ("product_id", "category_id")
SELECT :productId, T."category_id"
FROM "target_categories" AS T;