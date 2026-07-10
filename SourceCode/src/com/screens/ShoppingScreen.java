package com.screens;

import com.database.ProductDatabase;
import com.models.Cart;
import com.models.Product;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ShoppingScreen {

    public static void main(String[] args) {
//        ProductDatabase productDatabase = new ProductDatabase();
//
//        List<Product> products = productDatabase.getAll();
//        System.out.println(products);
//
//        System.out.println("\n\n");
//        System.out.println("1. Order 2.add to your favorite list a product 3. back ");


        List<String> countries = new ArrayList();
        countries.add("iran");
        countries.add("iraq");
        countries.add("turkey");
        countries.add("netherland");
        countries.add("germany");
        countries.add("united kingdom");
        countries.add("united state");


        Product product1 = new Product();
        Product product2 = new Product();

        product1.setId(1);
        product2.setId(1);


//        countries.stream().anyMatch(s -> {
//            if (s.equalsIgnoreCase("iran")) {
//                return true;
//            }
//            return false;
//        });
//
//        for (String element :countries) {
//
//        }
//
//        System.out.println(isAnyIran);

        List<Integer> number = Arrays.asList(2,3,4,5);
        List square = number.stream().map(x-> x*x).collect(Collectors.toList());

        square.stream().forEach(System.out::println);
    }

}
