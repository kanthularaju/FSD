package com.example.productdemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class ProductDAO {

    private SessionFactory sessionFactory = Utility.getSessionFactory();

    // 1. Insert
    public void insert(Product product) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        session.persist(product);

        session.getTransaction().commit();
        session.close();
    }

    // 2. Update
    public void update(int id, String name, double price) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        Product product = session.find(Product.class, id);

        if (product != null) {
            product.setName(name);
            product.setPrice(price);
        }

        session.getTransaction().commit();
        session.close();
    }

    // 3. Delete
    public void delete(int id) {
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        Product product = session.find(Product.class, id);

        if (product != null) {
            session.remove(product);
        }

        session.getTransaction().commit();
        session.close();
    }

    // 4. Get Product by ID
    public Product getProduct(int id) {
        Session session = sessionFactory.openSession();

        Product product = session.find(Product.class, id);

        session.close();

        return product;
    }

    // 5. Display All Products
    public void displayAll() {
        Session session = sessionFactory.openSession();

        List<Product> products =
                session.createQuery("from Product", Product.class).list();

        for (Product p : products) {
            System.out.println(
                    p.getId() + " " +
                    p.getName() + " " +
                    p.getPrice()
            );
        }

        session.close();
    }
}