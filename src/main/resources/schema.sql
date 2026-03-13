DROP TABLE products CASCADE CONSTRAINTS;

CREATE TABLE products (
   product_id VARCHAR2(100) PRIMARY KEY,
   title VARCHAR2(200),
   description VARCHAR2(200),
   price VARCHAR2(10),
   discount VARCHAR2(10),
   discounted_price VARCHAR2(10)
);