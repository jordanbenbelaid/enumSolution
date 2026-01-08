package com.qa.enumtask;

public class Runner {

    public static void main(String[] args) {

        Order order = new Order(1, OrderStatus.NEW);

        order.printStatusMessage();

        order.setStatus(OrderStatus.SHIPPED);

        order.cancelOrder();

        System.out.println("Final status: " + order.getStatus());
        System.out.println("Description: " + order.getStatus().getDescription());
    }
}
