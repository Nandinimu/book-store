package com.nandini.books_store.mapper;

import com.nandini.books_store.dto.BookDto;
import com.nandini.books_store.entity.Book;

public class BookMapper {

    public static BookDto toDto(Book book){
        return new BookDto(book.bookId(),book.name(),book.price(), book.author(),book.description());
    }

    public static Book toEntity(BookDto bookDto){
        return new Book(bookDto.bookId(), bookDto.name(), bookDto.price(), bookDto.author(), bookDto.description());
    }
}
