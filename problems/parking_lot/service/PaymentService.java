package service;

import java.util.UUID;

import adapter.PaymentGatewayAdapter;
import adapter.RazorPayAdapter;
import domain.Payment;
import domain.Payment.PaymentGateway;
import repository.PaymentRepository;

public class PaymentService {
    private final PaymentRepository paymentRepository;
    private PaymentGatewayAdapter paymentGatewayAdapter;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
        this.paymentGatewayAdapter = new RazorPayAdapter();
        System.out.println("[SERVICE] PaymentService initialized with default gateway: Razorpay");
    }

    public boolean processPayment(UUID ticketId, double amount) {
        System.out.println("[SERVICE] Processing payment for ticket: " + ticketId + " amount: " + amount);
        Payment payment = new Payment(ticketId, amount, PaymentGateway.RAZORPAY);
        paymentRepository.save(payment);

        boolean success = paymentGatewayAdapter.pay(ticketId, amount);
        if (success) {
            payment.markAsSuccess();
        } else
            payment.markAsFailed();

        paymentRepository.update(payment);
        System.out.println("[SERVICE] Payment processed with status: " + (success ? "SUCCESS" : "FAILED"));
        return success;
    }
}
