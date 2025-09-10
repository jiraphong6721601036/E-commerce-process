package Lib;
public class InsuranceDecorator extends ShipmentDecorator {
    private double productPrice;

    public InsuranceDecorator(Shipment shipment, double productPrice) {
        super(shipment);
        this.productPrice = productPrice;
    }

    @Override
    public String getInfo() {
        return wrappedShipment.getInfo() + " + Insurance";
    }

    @Override
    public double getCost() {
        // ✅ คำนวณจากราคาสินค้าหลังส่วนลด
        return wrappedShipment.getCost() + (productPrice * 0.10);
    }
}
