import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("How many books: ");
        int n = obj.nextInt();
        obj.nextLine();

        Book[] b = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Book " + (i + 1) + " details:");

            System.out.print("Enter ID: ");
            int id = obj.nextInt();
            obj.nextLine();

            System.out.print("Enter Name: ");
            String name = obj.nextLine();

            System.out.print("Enter Price: ");
            double price = obj.nextDouble();
            obj.nextLine();

            System.out.print("Enter Topic: ");
            String topic = obj.nextLine();

            System.out.print("Enter Page: ");
            int page = obj.nextInt();
            obj.nextLine();

            b[i] = new Book();
            b[i].setId(id);
            b[i].setName(name);
            b[i].setPrice(price);
            b[i].setTopic(topic);
            b[i].setPage(page);
        }

        System.out.println("\n===== All Book Information =====");
        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            b[i].show();
        }

        obj.close();
    }
}
