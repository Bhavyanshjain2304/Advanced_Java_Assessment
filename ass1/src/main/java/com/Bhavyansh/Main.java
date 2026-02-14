package com.Bhavyansh;

import com.Bhavyansh.dao.ProductDAO;
import com.Bhavyansh.entity.Product;

public class Main {

    public static void main(String[] args) {
        ProductDAO dao = new ProductDAO();
        Product product = new Product(
                "Phone",
                "Android",
                "Electronics",
                10,
                20000,
                "SKU100",
                true
        );

        dao.save(product);

        dao.getAll().forEach(System.out::println);
    }
}