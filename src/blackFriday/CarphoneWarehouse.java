package blackFriday;

public class CarphoneWarehouse {
    public static void main(String[] args) {
        MobilePhone m1 =  new MobilePhone();
        MobilePhone m2 = new MobilePhone("Samsung", "Mario Galaxy", 2);
        m1.setMake("Huawei");
        m1.setModel("SpyMaster+");
        m1.setRating(5);

        System.out.println(m2);
        System.out.println(m1 + " by the CCP!");
    }
}
