package org.example;

import org.example.entities.Customer;
import org.example.entities.Order;
import org.example.entities.Product;

import java.util.*;
import java.util.stream.Collectors;

public class Application {
    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    public static void main(String[] args) {
        //ex.1
        Map<Customer, List<Order>> orderByCustomer = orders.stream().collect(Collectors.groupingBy(order -> order.getCustomer()));
        System.out.println(orderByCustomer);

        //ex.2
        Map<Customer, Double> expensePerCustomer = orders.stream().collect(Collectors.groupingBy((order -> order.getCustomer()), Collectors.summingDouble(order -> order.getTotal())));

        //ex.3
        List<Product> mostExpensiveProducts = products.stream().sorted(Comparator.comparingDouble(product -> product.getPrice())).toList().reversed();

        // ex.4
        OptionalDouble averageExpense = orders.stream().mapToDouble(order -> order.getTotal()).average();

        // ex.5
        
    }
}
