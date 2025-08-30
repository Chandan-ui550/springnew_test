package com.firstapi.apidevelopment.repository;

import com.firstapi.apidevelopment.entity.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book,Integer> {
    public Book findById(int Id);


}
