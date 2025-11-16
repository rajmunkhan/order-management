CREATE TABLE IF NOT EXISTS ORDERS ( order_id UUID PRIMARY KEY, consumer_name VARCHAR(255) NOT NULL, consumer_address VARCHAR(255) NOT NULL, mail_id VARCHAR(255) NOT NULL, order_item VARCHAR(255) NOT NULL );

INSERT INTO ORDERS (order_id, consumer_name, consumer_address, mail_id, order_item) VALUES
                                                                                   (UUID(), 'Prakash Singh', 'Delhi, India', 'prakash@example.com', 'Bluetooth Headphones'),
                                                                                   (UUID(), 'Pooja Sharma', 'Mumbai, India', 'pooja@example.com', 'Cotton Bedsheet'),
                                                                                   (UUID(), 'Rohit Verma', 'Bangalore, India', 'rohit@example.com', 'Wireless Mouse'),
                                                                                   (UUID(), 'Sarah Johnson', 'New York, USA', 'sarah@example.com', 'Smart Watch'),
                                                                                   (UUID(), 'Peter Parker', 'Queens, USA', 'peter@example.com', 'Gaming Keyboard'),
                                                                                   (UUID(), 'Michael Brown', 'London, UK', 'michael@example.com', 'Running Shoes'),
                                                                                   (UUID(), 'Priya Nair', 'Kerala, India', 'priya@example.com', 'Pressure Cooker'),
                                                                                   (UUID(), 'David Wilson', 'Toronto, Canada', 'david@example.com', 'Electric Kettle'),
                                                                                   (UUID(), 'Emily Davis', 'Sydney, Australia', 'emily@example.com', 'Yoga Mat'),
                                                                                   (UUID(), 'Karthik Rao', 'Hyderabad, India', 'karthik@example.com', 'Laptop Stand'),
                                                                                   (UUID(), 'Jessica Miller', 'Berlin, Germany', 'jessica@example.com', 'Noise Cancelling Earbuds'),
                                                                                   (UUID(), 'Nikhil Gupta', 'Pune, India', 'nikhil@example.com', 'Travel Backpack'),
                                                                                   (UUID(), 'Paul Walker', 'California, USA', 'paul@example.com', 'Sunglasses'),
                                                                                   (UUID(), 'Harsh Patel', 'Ahmedabad, India', 'harsh@example.com', 'Portable Charger'),
                                                                                   (UUID(), 'Sana Khan', 'Doha, Qatar', 'sana@example.com', 'Fitness Band');