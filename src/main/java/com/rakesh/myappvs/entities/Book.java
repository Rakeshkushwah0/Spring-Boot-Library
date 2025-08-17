package com.rakesh.myappvs.entities;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="books")
public class Book {

    @Id
    private int id;
    private String author;
    private String title;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {  
        this.id = id;
    }
    @Override
    public String toString() {
        return "Book [id=" + id + ", Author=" + author + ", Title=" + title + "]";
    }
    public Book(int id, String author, String title) {
        this.id = id;
        this.author = author;
        this.title = title;
    }
    public Book() {
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
        // System.out.println(Author);
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    
}
