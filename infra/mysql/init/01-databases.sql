CREATE DATABASE IF NOT EXISTS customer_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS inventory_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE DATABASE IF NOT EXISTS orders_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
GRANT ALL PRIVILEGES ON customer_db.* TO 'orders_app'@'%';
GRANT ALL PRIVILEGES ON inventory_db.* TO 'orders_app'@'%';
GRANT ALL PRIVILEGES ON orders_db.* TO 'orders_app'@'%';
FLUSH PRIVILEGES;
