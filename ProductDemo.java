import java.util.Scanner;

public class ProductDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many products you have? ");
        int product = sc.nextInt();
        sc.nextLine();
        Product[] arr = new Product[product];
        for(int i = 0; i < arr.length; i++) {
            System.out.print("Product name: ");
            String name = sc.nextLine();
            System.out.print("Stock: ");
            int stock = sc.nextInt();
            sc.nextLine();
            arr[i] = new Product(name, stock);
        }
        while (true) {
            System.out.println("Enter product name to buy or Q to quit: ");
            String name2 = sc.nextLine();
            if (name2.equalsIgnoreCase("Q")) {
                break;
            }

            int a;
            for (a = 0; a < product; a++) {
                if (arr[a].getName().equalsIgnoreCase(name2)) {
                    arr[a].buyOne();
                    break;
                }
            }

            if (a == product) {
                System.out.println("No such product!");
            }

        }
        System.out.println("Final product list:");
        for (int j = 0; j < product; j++) {
            arr[j].printInfo();

        }

    }
}
