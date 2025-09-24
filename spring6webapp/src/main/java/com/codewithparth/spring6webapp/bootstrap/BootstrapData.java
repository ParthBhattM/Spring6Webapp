package com.codewithparth.spring6webapp.bootstrap;

import com.codewithparth.spring6webapp.domain.Author;
import com.codewithparth.spring6webapp.domain.Book;
import com.codewithparth.spring6webapp.repositories.AuthorRepository;
import com.codewithparth.spring6webapp.repositories.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BootstrapData implements CommandLineRunner {

    private AuthorRepository authorRepository;
    private BookRepository bookRepository;

    public BootstrapData(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Author rowling = new Author();
        rowling.setFname("JK");
        rowling.setLname("Rowling");

        Author martin = new Author();
        martin.setFname("George R R");
        martin.setLname("Martin");


        Book hp = new Book();
        hp.setTitle("Harry potter and Chambers of secret");
        hp.setIsbn(true);

        Book got = new Book();
        got.setTitle("Song of ice and fire");
        got.setIsbn(true);


        rowling.getBooks().add(hp);
        martin.getBooks().add(got);
        Author savedRowling=authorRepository.save(rowling);
        Author savedMartin =authorRepository.save(martin);





//        Book savedhp=bookRepository.save(hp);
//        Book savedgot=bookRepository.save(got);

        System.out.println("author count ="+authorRepository.count());
        System.out.println("book count ="+bookRepository.count());



    }
}
