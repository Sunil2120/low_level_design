package adapter;

import java.util.*;

public interface PaymentGatewayAdapter{
    boolean pay(UUID ticketId, double amount);
}