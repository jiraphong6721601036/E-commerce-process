package Lib;

public class ShipmentFactory {
    public Shipment createShipment(String type) {
        if (type == null) return new StandardShipment();
        switch (type.toUpperCase()) {
            case "EXPRESS": return new ExpressShipment();
            case "STANDARD":
            default: return new StandardShipment();
        }
    }
}