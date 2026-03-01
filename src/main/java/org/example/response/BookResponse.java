package org.example.response;

import org.example.entity.Book;

public class BookResponse {

    private Long id;
    private String title;
    private Integer pageCount;
    private AuthorResponse author;

    public BookResponse(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.pageCount = book.getPageCount();
        if (book.getAuthor() != null) {
            this.author = new AuthorResponse(book.getAuthor());
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public AuthorResponse getAuthor() {
        return author;
    }

    public void setAuthor(AuthorResponse author) {
        this.author = author;
    }
}