public class OrderService {

    private PaymentMethod paymentMethod;
    private DiscountStrategy discountStrategy;
    private NotificationService notificationService;

    public OrderService(
            PaymentMethod paymentMethod,
            DiscountStrategy discountStrategy,
            NotificationService notificationService) {

        this.paymentMethod = paymentMethod;
        this.discountStrategy = discountStrategy;
        this.notificationService = notificationService;
    }

    public Order checkout(Cart cart, User user) {

        if (user.getStatus() != 1)
            throw new RuntimeException("User locked");

        double total = 0;

        for (Item i : cart.getItems()) {
            total += i.getPrice() * i.getQuantity();
        }

        if (discountStrategy != null) {
            total = discountStrategy.apply(total);
        }

        paymentMethod.pay(total);

        Order order = new Order(user, total, "SUCCESS");

        notificationService.send(user, order);

        return order;
    }
}