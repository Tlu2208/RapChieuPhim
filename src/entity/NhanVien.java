package entity;

import java.sql.Date;
import java.util.Objects;

public class NhanVien {
	private String maNV, hoTen, email, sdt;
	private Date ngaySinh ; 
	private String gioiTinh;
	public NhanVien(String maNV, String hoTen,  Date ngaySinh, String gioiTinh,String email, String sdt) {
		super();
		this.maNV = maNV;
		this.hoTen = hoTen;
		this.email = email;
		this.sdt = sdt;
		this.ngaySinh = ngaySinh;
		this.gioiTinh = gioiTinh;
	}
	public NhanVien() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getMaNV() {
		return maNV;
	}
	public void setMaNV(String maNV) {
		this.maNV = maNV;
	}
	public String getHoTen() {
		return hoTen;
	}
	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSdt() {
		return sdt;
	}
	public void setSdt(String sdt) {
		this.sdt = sdt;
	}
	public Date getNgaySinh() {
		return ngaySinh;
	}
	public void setNgaySinh(Date ngaySinh) {
		this.ngaySinh = ngaySinh;
	}
	public String getGioiTinh() {
		return gioiTinh;
	}
	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}
	@Override
	public int hashCode() {
		return Objects.hash(email, gioiTinh, hoTen, maNV, ngaySinh, sdt);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		NhanVien other = (NhanVien) obj;
		return Objects.equals(email, other.email) && gioiTinh == other.gioiTinh && Objects.equals(hoTen, other.hoTen)
				&& Objects.equals(maNV, other.maNV) && Objects.equals(ngaySinh, other.ngaySinh)
				&& Objects.equals(sdt, other.sdt);
	}
	
}	 
