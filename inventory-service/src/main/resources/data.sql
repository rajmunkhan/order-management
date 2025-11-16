-- Create table if not exists
CREATE TABLE IF NOT EXISTS Inventory (
                                         item_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         stocks_left INT NOT NULL,
                                         product_name VARCHAR(255) NOT NULL
    );

-- Insert dummy data
INSERT INTO Inventory (stocks_left, product_name) VALUES (120, 'Wireless Mouse');
INSERT INTO Inventory (stocks_left, product_name) VALUES (85, 'Mechanical Keyboard');
INSERT INTO Inventory (stocks_left, product_name) VALUES (200, 'USB-C Charger');
INSERT INTO Inventory (stocks_left, product_name) VALUES (60, 'Laptop Stand');
INSERT INTO Inventory (stocks_left, product_name) VALUES (40, 'Noise Cancelling Headphones');
INSERT INTO Inventory (stocks_left, product_name) VALUES (150, 'HDMI Cable');
INSERT INTO Inventory (stocks_left, product_name) VALUES (95, 'Portable SSD');
INSERT INTO Inventory (stocks_left, product_name) VALUES (70, 'Bluetooth Speaker');
INSERT INTO Inventory (stocks_left, product_name) VALUES (30, 'Webcam 1080p');
INSERT INTO Inventory (stocks_left, product_name) VALUES (55, 'RGB Mouse Pad');
INSERT INTO Inventory (stocks_left, product_name) VALUES (130, 'WiFi Router');
INSERT INTO Inventory (stocks_left, product_name) VALUES (45, 'Gaming Chair Cushion');
INSERT INTO Inventory (stocks_left, product_name) VALUES (22, 'Smartwatch Strap');
INSERT INTO Inventory (stocks_left, product_name) VALUES (200, 'Power Bank 20,000mAh');
INSERT INTO Inventory (stocks_left, product_name) VALUES (75, 'USB Flash Drive 64GB');
