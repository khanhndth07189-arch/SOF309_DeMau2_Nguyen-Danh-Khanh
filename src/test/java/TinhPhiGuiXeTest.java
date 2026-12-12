import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhPhiGuiXeTest {
    // Khai bao Class
     private TinhPhiGuiXe tinhPhiGuiXe;
     @BeforeEach
    void setUp() {
         tinhPhiGuiXe = new TinhPhiGuiXe();
     }

     // Bien HP: 2, 8, 24
     @Test
     public void HL_bien2() {
         assertEquals(5000, tinhPhiGuiXe.tinhPhi(2.0));
     }
     @Test
     public void HL_bien8() {
         assertEquals(10000, tinhPhiGuiXe.tinhPhi(8.0));
     }
     @Test
    public void HL_bien24() {
         assertEquals(20000, tinhPhiGuiXe.tinhPhi(24.0));
     }

     // Bien KHL: 0, 25
     @Test
    public void KHL_bien0() {
         assertThrows(IllegalArgumentException.class, ()->tinhPhiGuiXe.tinhPhi(0));
     }
     @Test
    public void KHL_bien25() {
         assertThrows(IllegalArgumentException.class, ()->tinhPhiGuiXe.tinhPhi(25));
     }

     // Phan vung tuong duong: 1, 5, 20
    @Test
    public void HL_EP1() {
         assertEquals(5000, tinhPhiGuiXe.tinhPhi(1.0));
    }
    @Test
    void HL_EP5() {
         assertEquals(10000, tinhPhiGuiXe.tinhPhi(5.0));
    }
    @Test
    void HL_EP20() {
         assertEquals(20000, tinhPhiGuiXe.tinhPhi(20.0));
    }
}