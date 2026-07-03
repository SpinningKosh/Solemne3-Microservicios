INSERT INTO producto (id, nombre, descripcion, precio, stock, id_categoria) 
VALUES (1, 'Mouse Inalámbrico Ergonómico', 'Mouse inalámbrico con diseño ergonómico y receptor USB 2.4GHz', 29990.0, 80, 1) 
ON CONFLICT (id) DO NOTHING;

INSERT INTO producto (id, nombre, descripcion, precio, stock, id_categoria) 
VALUES (2, 'SSD 500GB SATA', 'Disco de estado sólido 500GB interfaz SATA III, lectura 550MB/s', 55990.0, 40, 2) 
ON CONFLICT (id) DO NOTHING;

SELECT setval(pg_get_serial_sequence('producto', 'id'), COALESCE((SELECT MAX(id) FROM producto), 1));
