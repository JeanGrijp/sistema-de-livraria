package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void bookRecordWorks() {
        Book b = new Book("978-1", "Livro Exemplo", "Autor Exemplo");
        assertEquals("Livro Exemplo", b.title());
        assertEquals("Autor Exemplo", b.author());
    }
}

