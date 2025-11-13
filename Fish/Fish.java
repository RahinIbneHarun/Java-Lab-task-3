import java.lang.*;

public class Fish {
    private int id;
    private String name;
    private double price;
    private double weight;
    private int pice;

    public Fish() {
    }

    public Fish(int id, String name, double price, double weight, int pice) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.weight = weight;
        this.pice = pice;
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

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPice(int pice) {
        this.pice = pice;
    }

    public int getPice() {
        return pice;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void show() {
        System.out.println("Id      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Price   : " + price);
        System.out.println("Weight  : " + weight);
        System.out.println("Pice    : " + pice);
    }
}
