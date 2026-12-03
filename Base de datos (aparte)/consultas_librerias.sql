SELECT * FROM libro WHERE autor = 'Juan Rulfo' ORDER BY anioPublicado;

SELECT editorial.nombre, COUNT(*) FROM libro JOIN editorial ON libro.id_editorial = editorial.id_editorial GROUP BY editorial.nombre;

SELECT cliente.nombre, COUNT(*) FROM cliente JOIN prestamo ON cliente.id_cliente = prestamo.id_cliente GROUP BY cliente.nombre;