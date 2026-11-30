package es.daw.bibliotecajdbc.mapper;

import es.daw.bibliotecajdbc.dto.LibroDto;
import es.daw.bibliotecajdbc.model.Autor;
import es.daw.bibliotecajdbc.model.Libro;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;

class LibroMapperTest {

    private final LibroMapper mapper = new LibroMapper();

    @Test
    void toDtoCopiaIsbnYTitulo() {
        // Arrange
        Libro libro = new Libro();
        libro.setIsbn("9788490000076");
        libro.setTitulo("Rayuela");
        libro.setAutor(new Autor(8, "kkk"));

        // Act
        LibroDto dto = mapper.toDto(libro);

        // Assert verifica si el isb del libro es el de dto, es decir que ha hecho el mapeo correctamente
        assertEquals("9788490000076", dto.getIsbn());
        assertEquals("Rayuela", dto.getTitulo());
    }
}