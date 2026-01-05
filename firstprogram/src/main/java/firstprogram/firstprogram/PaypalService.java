package firstprogram.firstprogram;

import org.springframework.stereotype.Component;

@Component
public class PaypalService implements PaymentService {
    @Override
    public void  paymentservice(double amount){
        System.out.println("PAYPAL");
        System.out.println("Amount :"+ amount);

    }
	
	@Override
	public String paymentname() {
		return "PaypalService";
	}
}
