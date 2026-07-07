public class HelloWorld {

    public static void main(String[] args) {

        Order order = new Order(
                "A001",
                "ノートPC",
                2,
                "横浜市"
        );

        System.out.println(order.getOrderNo());
        System.out.println(order.getProductName());
        System.out.println(order.getQuantity());
        System.out.println(order.getDeliveryAddress());

        order.setQuantity(3);
        order.setDeliveryAddress("川崎市");

        System.out.println(order.getQuantity());
        System.out.println(order.getDeliveryAddress());
        order.setQuantity(-1);
    }
}