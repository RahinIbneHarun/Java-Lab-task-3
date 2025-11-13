import java.lang.*;
import java.util.Scanner;

public class Book {
    private int id;
    private String name;
    private double price;
    private String topic;
    private int page;

    public Book() {
    }

    public Book(int id, String name, double price, String topic, int page) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.topic = topic;
        this.page = page;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getTopic() {
        return topic;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getPage() {
        return page;
    }

    public void show() {
        System.out.println("Id     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Price  : " + price);
        System.out.println("Topic  : " + topic);
        System.out.println("Page   : " + page);
    }
}
