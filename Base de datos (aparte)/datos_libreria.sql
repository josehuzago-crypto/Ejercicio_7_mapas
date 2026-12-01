USE libreria;

INSERT INTO editorial (id_editorial, nombre) VALUES (1, 'Porrúa');
INSERT INTO editorial (id_editorial, nombre) VALUES (2, 'Planeta');
INSERT INTO editorial (id_editorial, nombre) VALUES (3, 'Fondo de Cultura Económica');

INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (1, 'El llano en llamas', 'Juan Rulfo', 1953, 5, 1);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (2, 'Cien años de soledad', 'Gabriel García Márquez', 1967, 3, 2);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (3, 'Pedro Páramo', 'Juan Rulfo', 1955, 4, 1);
INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) VALUES (4, 'La sombra del viento', 'Carlos Ruiz Zafón', 2001, 2, 2);