import java.util.*;

public class NhanVienService {
    private List<NhanVien> dsNhanVien = new ArrayList<>();

    // Them
    public boolean themNhanVien(NhanVien nv) {
        // Validate null
        if(nv == null) {
            throw new IllegalArgumentException("Ds ko dc de null");
        }
        // Validate cac truong ko dc de trong
        if(nv.getMaNV() == null || nv.getMaNV().trim().isEmpty() ||
           nv.getHoTen() == null || nv.getHoTen().trim().isEmpty() ||
           nv.getPhongBan() == null || nv.getPhongBan().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong ko dc de trong");
        }
        // Validate ma nv ko dc trung
        for(NhanVien item : dsNhanVien) {
            if(item.getMaNV().equals(nv.getMaNV())) {
                throw new IllegalArgumentException("Ma NV ko dc trung nhau" +nv.getMaNV());
            }
        }
        // Validate tuoi 18-60
        if(nv.getTuoi() < 18 || nv.getTuoi() > 60) {
            throw new IllegalArgumentException("Tuoi nv phai nam trong khoang tu 18-60");
        }
        dsNhanVien.add(nv);
        return true;
    }
}
