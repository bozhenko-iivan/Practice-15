package ua.university;

import javax.lang.model.type.DeclaredType;
import java.io.Serializable;

public class Book implements Serializable, Cloneable, Runnable {
    private String title;
    protected String author;
    public int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    private void doSmth() {}
    public String getTitle() { return title; }
    protected void setYear(int year) { this.year = year; }

    @Override
    public void run() {

    }
}
