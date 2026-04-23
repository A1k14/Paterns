package Facade;

class OrderFacade {
    private Inventory inventory;
    private PaymentService payment;
    private DeliveryService delivery;

    public OrderFacade() {
        inventory = new Inventory();
        payment = new PaymentService();
        delivery = new DeliveryService();
    }

    public void placeOrder(String product) {
        if (inventory.checkProduct(product)) {
            payment.pay();
            delivery.deliver();
            System.out.println("Order completed");
        } else {
            System.out.println("Product not available");
        }
    }
}
