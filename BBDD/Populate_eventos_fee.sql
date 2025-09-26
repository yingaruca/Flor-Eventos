USE EVENTOS_FP_FEE;

insert into perfiles values(1,'ADMIN'), (2,'CLIENTE');

insert into usuarios values
(1, 'ramon@fp.com', '12345', 'Ramon', 'Santaolaya Lopez',1,  '2024-03-15', 1),
(2, 'eva@fp.com', '12345', 'Eva', 'Goma Papel',1,  '2025-01-15', 2),
(3, 'sara@fp.com', '12345', 'Sara', 'jshfgk',1, '2025-02-13', 2);

INSERT INTO tipos (id_tipo, nombre, descripcion) VALUES
(1, 'sakura', 'es tipo de flor sakura'),
(2, 'wisteria', 'es tipo de flor wisteria'),
(3, 'tulipan', 'es tipo de flor tulipan'),
(4, 'rosa', 'es tipo de flor rosa'),
(5, 'Poenía', 'es tipo de flor girasol'),
(6, 'hortensia', 'es tipo de flor hortensia'),
(7, 'lavanda', 'es tipo de flor lavanda'),
(8, 'flor de ciruelo', 'es tipo de flor flor de ciruelo');


INSERT INTO eventos (nombre, descripcion, fecha_inicio, unidad_duracion, duracion, direccion, aforo_maximo, estado, destacado, precio, id_tipo, fecha_alta) VALUES
('Cherry Blossom Festivals (Hanami)', 'Celebración de la floración del sakura en parques de Japón', '2025-03-01', 'meses', 2, 'Tokio, Kioto, Osaka - Japón', 10000, 'ACTIVO', 'S', 0, 1, '2025-05-19'),
('Festival de Wisteria (Fuji Matsuri)', 'Festival floral dedicado a la floración de las glicinas en Japón', '2025-04-01', 'meses', 1, 'Ashikaga Flower Park, Tochigi', 8000, 'ACTIVO', 'S', 0, 2, '2025-05-19'),
('Keukenhof Tulip Festival', 'Festival de tulipanes en los jardines de Keukenhof, Países Bajos', '2025-03-15', 'meses', 2, 'Lisse, Países Bajos', 20000, 'ACTIVO', 'S', 20.00, 3, '2025-05-19'),
('Bollenstreek – Ruta de los campos de tulipanes', 'Ruta en bici entre los campos de tulipanes, narcisos y jacintos en Países Bajos', '2025-04-01', 'meses', 2, 'Región entre Haarlem y Leiden, Países Bajos', 15000, 'ACTIVO', 'S', 0, 3, '2025-05-19'),
('Tulipanes en el Parque de El Retiro – Madrid', 'Exhibiciones de tulipanes en el Parque de El Retiro', '2025-04-01', 'meses', 1, 'Madrid, España', 5000, 'ACTIVO', 'S', 0, 3, '2025-05-19'),
('Festival de Tulipanes en Castellón', 'Exhibiciones estacionales de tulipanes en Castellón, España', '2025-04-01', 'meses', 1, 'Vilafranca y Benicàssim, España', 4000, 'ACTIVO', 'S', 0, 3, '2025-05-19'),
('Bon Air Park – Jardín Conmemorativo de Rosas', 'Jardín con más de 1,200 rosales en Arlington, Virginia, EE.UU.', '2025-05-01', 'meses', 3, 'Arlington, Virginia, EE.UU.', 8000, 'ACTIVO', 'S', 0, 4, '2025-05-19'),
('Victoria State Rose Garden', 'Más de 5,000 rosales en forma de rosa Tudor en Werribee, Australia', '2025-11-01', 'meses', 5, 'Werribee, VIC, Australia', 5000, 'ACTIVO', 'S', 10.00, 4, '2025-05-19'),
('Keukenhof 2025 - Festival de Peonías', 'Festival floral anual en Lisse, entre Ámsterdam y La Haya. Jardines temáticos con más de 7 millones de tulipanes y peonías.', '2025-03-20', 'DIAS', 53, 'Stationsweg 166A, 2161 AM Lisse, Países Bajos', 50000, 'ACTIVO', 'S', 20.0, 5, '2025-05-19'),
('Campos de Hortensias en Boseong', 'Campos de hortensias entre plantaciones de té en Boseong, Corea del Sur', '2025-06-01', 'meses', 2, 'Boseong, Corea del Sur', 6000, 'ACTIVO', 'S', 0, 6, '2025-05-19'),
('Oedo Botania – Jardines Isleños con Vistas al Mar', 'Jardines isleños con vistas espectaculares al mar, en Geoje, Corea del Sur', '2025-06-01', 'meses', 2, 'Geoje, Corea del Sur', 4000, 'ACTIVO', 'S', 0, 6, '2025-05-19'),
('Lavanda en Plateau de Valensole', 'Campos infinitos de lavanda cerca de Moustiers-Sainte-Marie, Francia', '2025-06-30', 'meses', 2, 'Plateau de Valensole, Francia', 12000, 'ACTIVO', 'S', 15.00, 7,'2025-05-19'),
('Lavanda en Abbaye de Sénanque', 'Campos de lavanda frente a una abadía medieval cerca de Gordes, Francia', '2025-06-01', 'meses', 3, 'Gordes, Francia', 8000, 'ACTIVO', 'S', 10.00, 7, '2025-05-19'),
('Floración de Lavanda en Sault', 'Lavanda en Sault, una zona de altitud en Francia, menos turística', '2025-07-01', 'meses', 2, 'Sault, Francia', 5000, 'ACTIVO', 'S', 10.00, 7, '2025-05-19'),
('Festival de Flor de Ciruelo en Nanjing', 'Gran festival anual en el Parque Meihuashan, China, con más de 35,000 árboles de ciruelo', '2025-02-01', 'meses', 1, 'Nanjing, China', 15000, 'ACTIVO', 'S', 0, 8, '2025-05-19'),
('Hanami en Ueno Kōen', 'Observación de los cerezos (Hanami) en Ueno Kōen, Tokio, Japón', '2025-03-25', 'meses', 1, 'Distrito de Taitō, Tokio, Japón', 12000, 'ACTIVO', 'S', 0, 1, '2025-05-19');

INSERT INTO RESERVAS (ID_USUARIO, ID_EVENTO, PRECIO_VENTA, OBSERVACIONES, CANTIDAD) VALUES
(2, 8, 0, 'Primera reserva para el Hanami', 2),
(2, 3, 0, 'Asistiremos en grupo al evento del sakura', 3),
(1, 9, 0, 'sugdfjhr', 7);

