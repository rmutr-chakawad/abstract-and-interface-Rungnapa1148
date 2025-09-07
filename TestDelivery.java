public class TestDelivery {
    public static void main(String[] args) {
        double weight = 10;

        Deliverable express = new ExpressDelivery("Express Service");
        Deliverable economy = new EconomyDelivery("Economy Service");

        double expressCost = express.calculateShippingCost(weight);
        double economyCost = economy.calculateShippingCost(weight);

        System.out.println("บริการ: ส่งแบบด่วนพิเศษ | ค่าขนส่ง: " + expressCost + "บาท" );
        System.out.println("บริการ: ส่งแบบประหยัด  | ค่าขนส่ง: " + economyCost + "บาท");

        if(expressCost < economyCost){
            System.out.println("บริการส่งแบบด่วนพิเศษถูกกว่า");
        } else if (expressCost > economyCost){
        System.out.println("บริการส่งแบบประหยัดถูกกว่า");
        }else {
            System.out.println("ค่าขนส่งเท่ากัน");
        }
    }

}
