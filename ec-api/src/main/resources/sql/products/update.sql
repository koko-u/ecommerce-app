UPDATE "products"
SET "name"           = :name,
    "description"    = :description,
    "unit_price"     = :unitPrice,
    "image_url"      = :imageUrl,
    "is_active"      = :isActive,
    "units_in_stock" = :unitsInStock
WHERE "id" = :id