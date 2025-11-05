package com.example.books.api.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReadingView {
    private final String clientFullName;
    private final LocalDate clientBirthDate;
    private final String bookName;
    private final String bookAuthor;
    private final String bookIsbn;
    private final LocalDateTime startDate;

    public ReadingView(String clientFullName, LocalDate clientBirthDate,
                       String bookName, String bookAuthor, String bookIsbn,
                       LocalDateTime startDate) {
        this.clientFullName = clientFullName;
        this.clientBirthDate = clientBirthDate;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.bookIsbn = bookIsbn;
        this.startDate = startDate;
    }

    public String getClientFullName() { return clientFullName; }
    public LocalDate getClientBirthDate() { return clientBirthDate; }
    public String getBookName() { return bookName; }
    public String getBookAuthor() { return bookAuthor; }
    public String getBookIsbn() { return bookIsbn; }
    public LocalDateTime getStartDate() { return startDate; }
}
