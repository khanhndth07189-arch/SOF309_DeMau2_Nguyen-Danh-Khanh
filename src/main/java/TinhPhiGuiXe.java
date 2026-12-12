public class TinhPhiGuiXe {
    public double tinhPhi(double soGio) {
        // Kiem tra ngoai le
         if(soGio <= 0.0 || soGio > 24.0) {
             throw new IllegalArgumentException("So gio phai nam trong khoang tu 0 - 24");
         }

         if(soGio <= 2.0 ) {
             return 5000;
         }
         else if(soGio <= 8.0) {
             return 10000;
         }
         else {
             return 20000;
         }
    }
}
