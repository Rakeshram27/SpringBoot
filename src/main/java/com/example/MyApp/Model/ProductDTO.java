package com.example.MyApp.Model;

public record ProductDTO(Long id, String name, String description, Double price) {
}

/*
Java record feature that automatically generates getter and setter methods, toString(), equals() and hashcode() methods..
DTO stands for Data Transfer Object.
it transfer data from one object to another.(server to client)
 */
