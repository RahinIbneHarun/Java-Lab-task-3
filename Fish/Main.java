import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("How many fish you want ???:: ");
        int n = obj.nextInt();
        obj.nextLine();

        Fish[] f = new Fish[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Fish details :: " + (i + 1) + ":");

            System.out.print("Enter ID: ");
            int id = obj.nextInt();
            obj.nextLine();

            System.out.print("Enter Name: ");
            String name = obj.nextLine();

            System.out.print("Enter Price: ");
            double price = obj.nextDouble();
            obj.nextLine();

            System.out.print("Enter Weight : ");
            double weight = obj.nextDouble();
            obj.nextLine();

            System.out.print("Enter Pice : ");
            int pice = obj.nextInt();
            obj.nextLine();

            f[i] = new Fish();
            f[i].setId(id);
            f[i].setName(name);
            f[i].setPrice(price);
            f[i].setWeight(weight);
            f[i].setPice(pice);
        }

        System.out.println("\n===== All Fish Details =======");
        for (int i = 0; i < n; i++) {
            System.out.println("\nFish " + (i + 1) + ":");
            f[i].show();
        }

        obj.close();
    }
}
