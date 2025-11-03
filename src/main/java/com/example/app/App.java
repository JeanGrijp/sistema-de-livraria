package com.example.app;

/**
 * Classe principal de exemplo para o projeto Java 21.
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Olá, Java 21! Projeto: sistema-de-livraria");

        Book sample = new Book("978-0201633610", "Design Patterns", "Gamma, Helm, Johnson, Vlissides");
        System.out.println(sample);
    }
}

