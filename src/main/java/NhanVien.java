public class NhanVien {
    private String maNV;
    private String hoTen;
    private int tuoi;
    private float luong;
    private String phongBan;

    public NhanVien(String maNV, String hoTen, int tuoi, float luong, String phongBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.luong = luong;
        this.phongBan = phongBan;
    }

    public String getMaNV() {
        return maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public float getLuong() {
        return luong;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public void setLuong(float luong) {
        this.luong = luong;
    }

    public void setPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }
}
