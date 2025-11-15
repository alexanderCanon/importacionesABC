create table suppliers (
    supplier_id serial primary key,
    name VARCHAR(50) NOT NULL,
    lastname VARCHAR(50),
    phone VARCHAR(50)
);

create table products (
    sku VARCHAR(50) PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL DEFAULT 0.00
);

create table movements (
    movement_id serialY PRIMARY KEY,
    sku VARCHAR(50) NOT NULL,
    supplier_id INT NULL, 
    movement_type VARCHAR(10) NOT NULL 
    CHECK (movement_type IN ('entrada', 'salida', 'ajuste')),  
    quantity INT NOT NULL, 
    movement_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    unit_cost DECIMAL(10, 2) NULL, 
    FOREIGN KEY (sku) REFERENCES products(sku),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
);