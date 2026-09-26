package repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

import domain.*;
import domain.Vehicle.VehicleType;

public class SlotRepository {
    private Map<UUID, ParkingSlot> slots = new ConcurrentHashMap<>();

    public ParkingSlot save(ParkingSlot slot) {
        slots.put(slot.getId(), slot);
        return slot;
    }

    public Optional<ParkingSlot> allocateSlot(VehicleType vehicleType) {
        return slots.values().stream()
                .filter(slot -> slot.getSlotType() == vehicleType && !slot.isOccupied())
                .findFirst()
                .map(slot -> {
                    slot.setOccupied(true);
                    return slot;
                });
    }

    public void releaseSlot(UUID slotId) {
        slots.computeIfPresent(slotId, (id, slot) -> {
            slot.setOccupied(false);
            return slot;
        });
    }
}
