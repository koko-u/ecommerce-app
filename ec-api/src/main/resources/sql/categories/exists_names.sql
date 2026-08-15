-- 'names' parameter should be passed by
-- .param("names", SqlArrayValue("text", *names))
-- where names variable is an array of strings: Array<String>
WITH "params" AS (SELECT unnest(:names) AS "name")
SELECT P.name,
       CASE
           WHEN C.id IS NULL THEN false
           ELSE true
           END AS "exists"
FROM "params" AS P
         LEFT OUTER JOIN
     "categories" AS C
     ON
         P."name" = C."name"
