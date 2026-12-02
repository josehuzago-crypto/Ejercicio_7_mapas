USE libreria;

INSERT INTO editorial (id_editorial, nombre) VALUES (1, 'Porrúa');
INSERT INTO editorial (id_editorial, nombre) VALUES (2, 'Planeta');
INSERT INTO editorial (id_editorial, nombre) VALUES (3, 'Fondo de Cultura Económica');

INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (1, 'El llano en llamas', 'Juan Rulfo', 1953, 5, 1);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (2, 'Cien años de soledad', 'Gabriel García Márquez', 1967, 3, 2);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (3, 'Pedro Páramo', 'Juan Rulfo', 1955, 4, 1);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (4, 'La sombra del viento', 'Carlos Ruiz Zafón', 2001, 2, 2);

INSERT INTO cliente (id_cliente, nombre, nacionalidad) VALUES (1, 'Ana García', 'Mexicana');
INSERT INTO cliente (id_cliente, nombre, nacionalidad) VALUES (2, 'Luis Pérez', 'Mexicano');
INSERT INTO biblioteca (id_biblioteca, nombre, ciudad, pais) VALUES (1, 'Biblioteca Central', 'Ciudad de México', 'México');
INSERT INTO biblioteca_libro (id_biblioteca, id_libro) VALUES (1, 1);
INSERT INTO biblioteca_libro (id_biblioteca, id_libro) VALUES (1, 2);
INSERT INTO prestamo (id_prestamo, id_cliente, id_libro, fecha_prestamo, fecha_devolucion) VALUES (1, 1, 2, '2026-11-30', '2026-12-07');

SELECT cliente.nombre, libro.titulo, prestamo.fecha_prestamo, prestamo.fecha_devolucion
FROM prestamo
         JOIN cliente ON prestamo.id_cliente = cliente.id_cliente
         JOIN libro ON prestamo.id_libro = libro.id_libro;