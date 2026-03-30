package Ecommerce_Order_Engine_Hackathon;

import java.util.Random;

public class PaymentService {
    private Random random = new Random();

    public boolean processPayment() {
        return random.nextBoolean();
    }
}
