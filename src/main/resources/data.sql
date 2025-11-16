INSERT INTO users (name, email, password, phone, role) VALUES
('Pradeep', 'pradeep@example.com', '1234', '9876543210', 'USER'),
('Admin User', 'admin@example.com', 'admin123', '9998887776', 'ADMIN');

-- INSERT SAMPLE VEHICLES
INSERT INTO vehicles (name, model, type, price_per_day, provider_name, provider_contact, area, district, state, pincode, image)
VALUES
('Mahindra Tractor', 'Mahindra 575', 'Tractor', 1500, 'Kumar', '9876501234', 'Town Center', 'Chennai', 'Tamil Nadu', '600001', NULL),
('Honda Activa', 'Activa 6G', 'Bike', 400, 'Ramesh', '9876541112', 'Anna Nagar', 'Chennai', 'Tamil Nadu', '600040', NULL),
('Maruti Swift', 'Swift VXI', 'Car', 2500, 'Vinoth', '9812345678', 'Peelamedu', 'Coimbatore', 'Tamil Nadu', '641004', NULL);
