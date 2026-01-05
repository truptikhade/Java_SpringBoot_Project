package firstprogram.firstprogram;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class OrderService {
	
	//	constrictor injection
	private PaymentService paymentService;
	@Autowired
	public OrderService(PaymentService paymentService){
		this.paymentService=paymentService;
	}
	//	setter injection
	public void setPaymentService(PaymentService paymentService) {
		this.paymentService = paymentService;
 	}
	public void  placeorder(){
		if(Objects.equals(paymentService.paymentname(), "StripeService"))
			paymentService.paymentservice(90);
		else
			paymentService.paymentservice(100);
    }
}
