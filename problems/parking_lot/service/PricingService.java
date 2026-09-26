package service;

import java.util.Optional;

import domain.PricingRule;
import domain.Ticket;
import domain.Vehicle.VehicleType;
import repository.PricingRuleRepository;

public class PricingService {
    private final PricingRuleRepository pricingRuleRepository;

    public PricingService(PricingRuleRepository pricingRuleRepository) {
        this.pricingRuleRepository = pricingRuleRepository;
    }

    public double calculateFee(Ticket ticket) {
        System.out.println("[SERVICE] Calculating fee for ticket: " + ticket.getId());
        // demo
        VehicleType vehicleType = VehicleType.CAR;

        Optional<PricingRule> rule = pricingRuleRepository.findByVehicleType(vehicleType);

        if (rule.isEmpty()) {
            throw new IllegalStateException("No pricing rule found for vehicleType : " + vehicleType);
        }

        PricingRule pricingRule = rule.get();
        // Calculate fee
        double flatFee = pricingRule.getFlatRate();
        double hourlyFee = calculateHourlyFee(ticket, pricingRule.getRatePerHour());

        double totalFee = Math.min(flatFee, hourlyFee);

        System.out.println("[SERVICE] Flat fee: " + flatFee + ", Hourly fee: " + hourlyFee + ", Final fee: " + finalFee
                + " for vehicle type: " + vehicleType);
        return totalFee;
    }

    private double calculateHourlyFee(Ticket ticket, double ratePerHour) {
        java.time.Duration duration = java.time.Duration.between(ticket.getEntryTime(), java.time.LocalDateTime.now());
        long hours = duration.toHours();

        // Minimum 1 hour charge
        if (hours < 1) {
            hours = 1;
        }

        return hours * ratePerHour;
    }
}
