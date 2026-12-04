SELECT * FROM libro WHERE id_libro = 4;

UPDATE libro SET existencias = 4 WHERE id_libro = 4;

INSERT INTO libro (id_libro, titulo, autor, anioPublicado, existencias, id_editorial) 
VALUES (5, 'Libro de prueba', 'Autor Prueba', 2024, 1, 1);

SELECT * FROM libro WHERE id_libro = 5;

DELETE FROM libro WHERE id_libro = 5;

SELECT * FROM libro

