package controller;

import java.util.*;

import domain.ParkingSlot;
import domain.Ticket;
import domain.Vehicle;
import domain.Vehicle.VehicleType;
import service.SlotService;
import service.TicketService;

public class EntryController {

    private final TicketService ticketService;
    private final SlotService slotService;

    public EntryController(TicketService ticketService, SlotService slotService) {
        this.ticketService = ticketService;
        this.slotService = slotService;
    }

    public EntryResult enterVehicle(VehicleType vehicleType, String licensePlate) {
        System.out.println("[CONTROLLER] Vehicle entry request - License: " + licensePlate + ", Type: " + vehicleType);
        try {
            // create a vehicle
            Vehicle vehicle = new Vehicle(licensePlate, vehicleType);

            // Allocate a slot
            ParkingSlot slot = slotService.allocateSlot(vehicleType).get();

            if (slot.getId() != null) {
                return new EntryResult(false, null, null, "No available slots for vehicle type: " + vehicleType);
            }
            // Generate a ticket
            Ticket ticket = ticketService.generateTicket(vehicle, slot.getId());
            System.out.println(
                    "[CONTROLLER] Vehicle entry successful - Ticket: " + ticket.getId() + ", Slot: " + slot.getId());

            return new EntryResult(true, ticket.getId(), slot.getId(), licensePlate);

        } catch (Exception e) {
            System.out.println("[CONTROLLER] Vehicle entry failed: " + e.getMessage());
            return new EntryResult(false, null, null, licensePlate);
        }
    }

    public static class EntryResult {
        private final boolean success;
        private final UUID ticketId;
        private final UUID slotId;
        private final String message;

        public EntryResult(boolean success, UUID ticketId, UUID slotId, String message) {
            this.success = success;
            this.ticketId = ticketId;
            this.slotId = slotId;
            this.message = message;
        }

        public boolean isSuccess() {
            return success;
        }

        public UUID getTicketId() {
            return ticketId;
        }

        public UUID getSlotId() {
            return slotId;
        }

        public String getMessage() {
            return message;
        }
    }
}