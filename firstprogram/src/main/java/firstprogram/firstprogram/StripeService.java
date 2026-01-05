package firstprogram.firstprogram;

import org.springframework.stereotype.Component;


public class StripeService implements PaymentService{
	
	@Override
	public void paymentservice(double amount) {
		System.out.println("Stripe Payment Service");
		System.out.println("Amount : "+ amount);
	}
	
	@Override
	public String paymentname() {
		return "StripeService";
	}
}
