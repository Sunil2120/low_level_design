package controller;

import java.util.*;

import domain.Receipt;
import domain.Ticket;
import service.PaymentService;
import service.PricingService;
import service.ReceiptService;
import service.SlotService;
import service.TicketService;

public class ExitController {

    private final TicketService ticketService;
    private final PricingService pricingService;
    private final PaymentService paymentService;
    private final SlotService slotService;
    private final ReceiptService receiptService;

    public ExitController(TicketService ticketService, PricingService pricingService,
            PaymentService paymentService, SlotService slotService, ReceiptService receiptService) {
        this.ticketService = ticketService;
        this.pricingService = pricingService;
        this.paymentService = paymentService;
        this.slotService = slotService;
        this.receiptService = receiptService;
    }

    public ExitResult exitVehicle(UUID ticketId) {
        System.out.println("[CONTROLLER] Vehicle exit request - Ticket: " + ticketId);
        try {
            Optional<Ticket> ticketOpt = ticketService.getTicketById(ticketId);
            if (ticketOpt.isEmpty()) {
                return new ExitResult(false, null, 0.0, "Ticket not found");
            }

            Ticket ticket = ticketOpt.get();

            // Fee calculated
            double fee = pricingService.calculateFee(ticket);

            // process payment
            boolean paymentSuccess = paymentService.processPayment(ticketId, fee);
            if (!paymentSuccess) {
                return new ExitResult(paymentSuccess, ticketId, fee, "Payment Unsuccessful");
            }

            // generate receipt
            Receipt receipt = receiptService.generateReceipt(ticket, fee);

            // release slot
            slotService.releaseSlot(ticket.getSlotId());

            // ticket deactivate
            ticketService.deactivateTicket(ticketId);
            System.out.println("[CONTROLLER] Vehicle exit successful - Receipt: " + receipt.getId());

            return new ExitResult(true, ticketId, fee, "Vehicle Exited Successfully");
        } catch (Exception e) {
            System.out.println("[CONTROLLER] Vehicle exit failed: " + e.getMessage());
            return new ExitResult(false, null, 0.0, e.getMessage());
        }
    }

    public static class ExitResult {
        private final boolean success;
        private final UUID receiptId;
        private final double fee;
        private final String message;

        public ExitResult(boolean success, UUID receiptId, double fee, String message) {
            this.success = success;
            this.receiptId = receiptId;
            this.fee = fee;
            this.message = message;
        }

        public boolean isSuccess() {
            return success;
        }

        public UUID getReceiptId() {
            return receiptId;
        }

        public double getFee() {
            return fee;
        }

        public String getMessage() {
            return message;
        }
    }
}