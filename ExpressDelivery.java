public class ExpressDelivery extends LogisticsService implements Deliverable {
    public ExpressDelivery(String serviceName){
        super(serviceName);
    }

    @Override
    public double calculateShippingCost(double weight) {
        return 50 + (weight * 10);
    }

    @Override
    public String getServiceType() {
        return "ส่งแบบด่วนพิเศษ";
    }
}
