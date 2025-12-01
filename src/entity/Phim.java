package entity;

import java.util.Objects;

public class Phim {
	protected String maPhim;
	protected String tenPhim;
	protected String theLoai;
	protected String poster;
	protected int thoiLuong;
	protected String moTa;
	
	
	
	public Phim() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Phim(String maPhim, String tenPhim, String theLoai, int thoiLuong, String moTa, String poster) {
		super();
		this.maPhim = maPhim;
		this.tenPhim = tenPhim;
		this.theLoai = theLoai;
		this.thoiLuong = thoiLuong;
		this.moTa = moTa;
		this.poster = poster;
	}



	public String getMaPhim() {
		return maPhim;
	}



	public void setMaPhim(String maPhim) {
		this.maPhim = maPhim;
	}



	public String getTenPhim() {
		return tenPhim;
	}



	public void setTenPhim(String tenPhim) {
		this.tenPhim = tenPhim;
	}



	public String getTheLoai() {
		return theLoai;
	}



	public void setTheLoai(String theLoai) {
		this.theLoai = theLoai;
	}



	public int getThoiLuong() {
		return thoiLuong;
	}



	public void setThoiLuong(int thoiLuong) {
		this.thoiLuong = thoiLuong;
	}



	public String getMoTa() {
		return moTa;
	}



	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}
	
	



	public String getPoster() {
		return poster;
	}



	public void setPoster(String poster) {
		this.poster = poster;
	}



	@Override
	public int hashCode() {
		return Objects.hash(maPhim);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Phim other = (Phim) obj;
		return Objects.equals(maPhim, other.maPhim);
	}
}
