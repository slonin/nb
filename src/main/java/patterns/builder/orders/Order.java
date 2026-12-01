package patterns.builder.orders;

import java.util.ArrayList;

public class Order {
    private String orderId;
    private ArrayList<String> items;
    private int discount;
    private Payment paymentMethod;

    private Order(OrderBuilder builder) {
        this.orderId = builder.orderId;
        this.items = new ArrayList<>(builder.items);
        this.discount = builder.discount;
        this.paymentMethod = builder.paymentMethod;
    }

    public ArrayList<String> getItems() {
        return items;
    }

    public int getDiscount() {
        return discount;
    }

    public Payment getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", items=" + items +
                ", discount=" + discount +
                ", paymentMethod=" + paymentMethod +
                '}';
    }

    static class OrderBuilder {
        private String orderId;
        private ArrayList<String> items = new ArrayList<>();
        private int discount = 0;
        private Payment paymentMethod = Payment.CASH;

        public OrderBuilder(String orderId) {
            this.orderId = orderId;
        }

        public OrderBuilder addItem(String newItem) {
            items.add(newItem);
            return this;
        }

        public OrderBuilder addDiscount(int discount) {
            this.discount = discount;
            return this;
        }

        public OrderBuilder addPaymentMethod(Payment paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Order build() {
            return new Order(this);
        }

    }
}
