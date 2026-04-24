CREATE TABLE IF NOT EXISTS houses (
    id TEXT PRIMARY KEY,
    address TEXT NOT NULL,
    area INT NOT NULL,
    type TEXT NOT NULL,
    sold INT NOT NULL DEFAULT 0
);

INSERT INTO houses (id, address, area, type, sold) VALUES
('H001', 'Cau Giay, Ha Noi', 80, 'Apartment', 0),
('H002', 'Hai Ba Trung, Ha Noi', 65, 'Townhouse', 1),
('H003', 'Ngu Hanh Son, Da Nang', 120, 'Villa', 0),
('H004', 'Thu Duc, TP HCM', 75, 'Apartment', 0),
('H005', 'Ninh Kieu, Can Tho', 95, 'Townhouse', 1)
ON CONFLICT (id) DO NOTHING;
