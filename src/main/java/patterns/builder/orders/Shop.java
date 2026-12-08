package patterns.builder.orders;

public class Shop {
    static void main() {
        Order order = new Order.OrderBuilder("123")
                .addItem("apples")
                .addItem("bananas")
                .addDiscount(5)
                .addPaymentMethod(Payment.CARD)
                .build();

        System.out.println(order);
    }
}
