package com.example.productdemo;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {

            System.out.println("\n1. Insert");
            System.out.println("2. Update");
            System.out.println("3. Delete");
            System.out.println("4. Get Product By Id");
            System.out.println("5. Display All Products");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

            case 1:
                Product p = new Product();

                System.out.print("Enter Id: ");
                p.setId(sc.nextInt());

                System.out.print("Enter Name: ");
                p.setName(sc.next());

                System.out.print("Enter Price: ");
                p.setPrice(sc.nextDouble());

                dao.insert(p);

                System.out.println("Product inserted successfully.");
                break;

            case 2:
                System.out.print("Enter Id to update: ");
                int id = sc.nextInt();

                System.out.print("Enter new Name: ");
                String name = sc.next();

                System.out.print("Enter new Price: ");
                double price = sc.nextDouble();

                dao.update(id, name, price);

                System.out.println("Product updated successfully.");
                break;

            case 3:
                System.out.print("Enter Id to delete: ");
                int deleteId = sc.nextInt();

                dao.delete(deleteId);

                System.out.println("Product deleted successfully.");
                break;

            case 4:
                System.out.print("Enter Id: ");
                int searchId = sc.nextInt();

                Product product = dao.getProduct(searchId);

                if (product != null) {
                    System.out.println("Id: " + product.getId());
                    System.out.println("Name: " + product.getName());
                    System.out.println("Price: " + product.getPrice());
                } else {
                    System.out.println("Product not found.");
                }

                break;

            case 5:
                dao.displayAll();
                break;

            case 6:
                Utility.shutDown();
                sc.close();
                System.out.println("Program exited.");
                System.exit(0);

            default:
                System.out.println("Invalid choice!");
            }
        }
    }
}