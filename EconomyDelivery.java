public class EconomyDelivery extends LogisticsService implements Deliverable{
    public  EconomyDelivery(String serviceName){
        super(serviceName);
    }

    @Override
    public double calculateShippingCost(double weight) {
        return 20 + (weight * 5);
    }

    @Override
    public String getServiceType() {
        return "ส่งแบบประหยัด";
    }
}
