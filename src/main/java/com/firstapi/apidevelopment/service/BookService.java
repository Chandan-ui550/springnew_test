package com.firstapi.apidevelopment.service;


import com.firstapi.apidevelopment.entity.Book;
import com.firstapi.apidevelopment.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

@Autowired
private BookRepository bookRepository;
  //private static List<Book> list = new ArrayList<>();
//
//    static {
//        list.add(new Book(12, "java", "xyz"));
//        list.add(new Book(12323, "pythonbook", "atz"));
//        list.add(new Book(123, "phpbook", "abz"));
//    }

    //get all book
    public List<Book> getAllBooks() {
        List<Book> list=(List<Book>) this.bookRepository.findAll();
        return list;
    }
//Get all record by Id
    public Book getBookById(int id) {
        Book book = null;
        try {
            //book = list.stream().filter(e -> e.getId() == id).findFirst().get();
            book = this.bookRepository.findById(id);

        }
        catch(Exception e){
            e.printStackTrace();
            }
        return book;
    }
//Create the record
    public Book addBook(Book b) {
        //list.add(b);
        Book result = bookRepository.save(b);
        return result;

    }
//Delete record by id
    public void deleteBook(int bId) {
        //list = list.stream().filter(e -> e.getId() != bId).collect(Collectors.toList());
bookRepository.deleteById(bId);
    }
//Update by Id
    public void updateBook(Book book, int bookId) {
        book.setId(bookId);

        bookRepository.save(book);

//        list=list.stream().map(b -> {
//
//            if (b.getId() == bookId)
//            {
//                b.setContent(book.getContent());
//                b.setTitle(book.getTitle());
//            }
//            return b;
//        }).collect(Collectors.toList());

    }
}