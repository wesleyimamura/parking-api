CREATE TABLE parking (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     license_plate VARCHAR(10) NOT NULL,
     entry_time DATETIME(3) NOT NULL,
     occupancy_rate DECIMAL(10,2) NOT NULL,
     price_rate DECIMAL(10,2) NOT NULL,
     status ENUM('ENTRY', 'PARKED', 'EXIT') NOT NULL,
     spot_id INT NULL,
     sector VARCHAR(10) NULL,
     exit_time DATETIME(3) NULL,
     charge_amount DECIMAL(10,2) NULL,
     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

     CONSTRAINT fk_parking_spot
         FOREIGN KEY (spot_id)
             REFERENCES spot(id)
             ON DELETE SET NULL,

     INDEX idx_license_plate (license_plate),
     INDEX idx_status (status),
     INDEX idx_entry_time (entry_time),
     INDEX idx_spot_id (spot_id)
);