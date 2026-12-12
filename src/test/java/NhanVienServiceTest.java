import org.checkerframework.checker.units.qual.N;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {
    // Khai bao class
    private NhanVienService service;
    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // Bien tuoi HL: 18, 19, 59, 60
    @Test
    public void HL_themNV_bien18() {
       NhanVien nv = new NhanVien("NV01", "Nguyen Danh Khanh", 18, 20000000, "Dev");
       assertTrue(service.themNhanVien(nv));
    }
    @Test
    public void HL_themNV_bien19() {
        NhanVien nv = new NhanVien("NV02", "Trinh Minh Duc", 19, 15000000, "Dev");
        assertTrue(service.themNhanVien(nv));
    }
    @Test
    public void HL_themNV_bien59() {
        NhanVien nv = new NhanVien("NV03", "Duong Minh Hieu", 59, 10000000, "Tester");
        assertTrue(service.themNhanVien(nv));
    }
    @Test
    public void HL_themNV_bien60() {
        NhanVien nv = new NhanVien("NV04", "Nguyen Duc Thai Son", 60, 5000000, "Tester");
        assertTrue(service.themNhanVien(nv));
    }

    // Bien tuoi KHL: 17, 61
    @Test
    public void KHL_themNV_bien17() {
        NhanVien nv = new NhanVien("NV01", "Nguyen Danh Khanh", 17, 250000000, "Dev");
        assertThrows(IllegalArgumentException.class, ()-> service.themNhanVien(nv));
    }
    @Test
    public void KHL_themNV_bien61() {
        NhanVien nv = new NhanVien("NV01", "Nguyen Danh Khanh", 61, 100000000, "Dev");
        assertThrows(IllegalArgumentException.class, ()->service.themNhanVien(nv));
    }

    // Ko dc null
    @Test
    public void KHL_themNV_dsNull() {
        assertThrows(IllegalArgumentException.class, ()->service.themNhanVien(null));
    }

    // Cac truong ko dc de trong
    @Test
    public void KHL_themNV_trongMa() {
        NhanVien nv = new NhanVien("", "Trinh Minh Duc", 19, 15000000, "Dev");
        assertThrows(IllegalArgumentException.class,()->service.themNhanVien(nv));
    }
    @Test
    public void KHL_themNV_trongHoTen() {
        NhanVien nv = new NhanVien("NV02", "", 19, 15000000, "Dev");
        assertThrows(IllegalArgumentException.class,()->service.themNhanVien(nv));
    }
    @Test
    public void KHL_themNV_trongPhongBan() {
        NhanVien nv = new NhanVien("NV02", "Trinh Minh Duc", 19, 15000000, "");
        assertThrows(IllegalArgumentException.class,()->service.themNhanVien(nv));
    }

    // Ma NV ko dc trung
    @Test
    public void KHL_themNV_maTrungNhau() {
        NhanVien nv1 = new NhanVien("NV05", "Nguyen Ngoc Minh", 20, 17000000, "Designer");
        assertTrue(service.themNhanVien(nv1));
        NhanVien nv2 = new NhanVien("NV05", "Nguyen Ngoc Minh", 20, 17000000, "Designer");
        assertThrows(IllegalArgumentException.class, ()-> service.themNhanVien(nv2));
    }

    // Bonus: Phan vung tuong duong HL
    @Test
    public void HL_themNV_EPHopLe() {
        NhanVien nv = new NhanVien("NV02", "Trinh Minh Duc", 30, 15000000, "Dev");
        assertTrue(service.themNhanVien(nv));
    }

    // Bonus: Phan vung tuong duong KHL
    @Test
    public void KHL_themNV_EPKHLTuoiNhoHon18() {
        NhanVien nv = new NhanVien("NV02", "Trinh Minh Duc", 15, 15000000, "Dev");
        assertThrows(IllegalArgumentException.class, ()-> service.themNhanVien(nv));
    }
    @Test
    public void KHL_themNV_EPKHLTuoiLonHon60() {
        NhanVien nv = new NhanVien("NV02", "Trinh Minh Duc", 70, 15000000, "Dev");
        assertThrows(IllegalArgumentException.class, ()-> service.themNhanVien(nv));
    }

}