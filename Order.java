public class Order {

    private String orderNo;
    public String getOrderNo() {
        return orderNo;
    }


    private String productName;
    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }


    private int quantity;
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if(quantity<=0){
            throw new IllegalArgumentException("数量は1以上");
        }
        this.quantity = quantity;
    }


    private String deliveryAddress;
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public Order(String orderNo, String productName, int quantity, String deliveryAddress) {
        this.orderNo = orderNo;
        this.productName = productName;
        if(quantity<=0){
            throw new IllegalArgumentException("数量は1以上");
        }
        this.quantity = quantity;
        this.deliveryAddress = deliveryAddress;
    }

}