INSERT INTO "categories" ("name")
VALUES ('Books');

INSERT INTO "products" ("sku",
                        "name",
                        "description",
                        "unit_price",
                        "image_url",
                        "is_active",
                        "units_in_stock")
VALUES ('BOOK-TECH-1000'/*sku*/,
        'Spring Framework Tutorial'/*name*/,
        'Learn Spring'/*description*/,
        29.99/*unit_price*/,
        'assets/images/products/placeholder.png'/*image_url*/,
        TRUE/*is_active*/,
        100/*units_in_stock*/
       ),
       ('BOOK-TECH-1002'/*sku*/,
        'Kubernetes - Deploying Containers'/*name*/,
        'Learn Kubernetes'/*description*/,
        24.99/*unit_price*/,
        'assets/images/products/placeholder.png'/*image_url*/,
        TRUE/*is_active*/,
        100/*units_in_stock*/
       ),
       ('BOOK-TECH-1003'/*sku*/,
        'Internet of Things (IoT) - Getting Started'/*name*/,
        'Learn IoT'/*description*/,
        29.99/*unit_price*/,
        'assets/images/products/placeholder.png'/*image_url*/,
        TRUE/*is_active*/,
        100/*units_in_stock*/
       ),
       ('BOOK-TECH-1004'/*sku*/,
        'The Go Programming Language: A to Z'/*name*/,
        'Learn Go'/*description*/,
        24.99/*unit_price*/,
        'assets/images/products/placeholder.png'/*image_url*/,
        TRUE/*is_active*/,
        100/*units_in_stock*/
       );

INSERT INTO "product_categories" ("product_id", "category_id")
SELECT P.id, C.id
FROM "products" AS P
         CROSS JOIN "categories" AS C;
