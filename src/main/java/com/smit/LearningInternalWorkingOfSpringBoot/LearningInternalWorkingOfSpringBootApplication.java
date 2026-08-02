package com.smit.LearningInternalWorkingOfSpringBoot;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LearningInternalWorkingOfSpringBootApplication implements CommandLineRunner {

	public static void main(String[] args) {
		 SpringApplication.run(LearningInternalWorkingOfSpringBootApplication.class, args);
	}

	private PaymentService paymentService;
	public LearningInternalWorkingOfSpringBootApplication(PaymentService paymentService){
		this.paymentService = paymentService;
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(paymentService.pay());
	}
}

