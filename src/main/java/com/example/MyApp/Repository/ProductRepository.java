package com.example.MyApp.Repository;

import com.example.MyApp.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository <Product,Long>{
}

/*
Jpa Repository is used to perform CRUD operations on the database.
it uses save(), findAll(), findById(), deleteById() methods.
 */
