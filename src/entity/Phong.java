package entity;

import java.util.Objects;

public class Phong {
	protected String maPhong;
	protected int soHang ;
	protected int soCot;
	protected String trangThai;
	public Phong() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Phong(String maPhong, int soHang, int soCot, String trangThai) {
		super();
		this.maPhong = maPhong;
		this.soHang = soHang;
		this.soCot = soCot;
		this.trangThai = trangThai;
	}

	
	
	public String getMaPhong() {
		return maPhong;
	}
	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}
	public int getSoHang() {
		return soHang;
	}
	public void setSoHang(int soHang) {
		this.soHang = soHang;
	}
	public int getSoCot() {
		return soCot;
	}
	public void setSoCot(int soCot) {
		this.soCot = soCot;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
	@Override
	public int hashCode() {
		return Objects.hash(maPhong);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Phong other = (Phong) obj;
		return Objects.equals(maPhong, other.maPhong);
	}
	
	
}
