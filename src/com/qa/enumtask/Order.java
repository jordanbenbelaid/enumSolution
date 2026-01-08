package com.qa.enumtask;

public class Order {
    private int orderId;
    private OrderStatus status;

    public Order(int orderId, OrderStatus status) {
        this.orderId = orderId;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void cancelOrder() {
        if (status.canBeCancelled()) {
            status = OrderStatus.CANCELLED;
            System.out.println("Order cancelled successfully.");
        } else {
            System.out.println("Order cannot be cancelled in its current state.");
        }
    }

    public void printStatusMessage() {
        switch (status) {
            case NEW:
                System.out.println("Your order has been placed.");
                break;
            case PROCESSING:
                System.out.println("Your order is being prepared.");
                break;
            case SHIPPED:
                System.out.println("Your order is on the way!");
                break;
            case DELIVERED:
                System.out.println("Thank you for shopping with us!");
                break;
            case CANCELLED:
                System.out.println("This order has been cancelled.");
                break;
        }
    }
}
