package com.abhi.myproject.Repository;

import com.abhi.myproject.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Integer> {
    public Book findBookByTitle(String title);
}
