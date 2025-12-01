package entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class VePhim {
	protected String maVe;
	protected String maGhe;
	protected String maSuatChieu;
	protected String maHoaDon;
	protected LocalDateTime thoiGianBan;
	protected float giaVe;
	public VePhim() {
		super();
		// TODO Auto-generated constructor stub
	}
	public VePhim(String maVe, String maGhe, String maSuatChieu, String maHoaDon, LocalDateTime thoiGianBan,
			float giaVe) {
		super();
		this.maVe = maVe;
		this.maGhe = maGhe;
		this.maSuatChieu = maSuatChieu;
		this.maHoaDon = maHoaDon;
		this.thoiGianBan = thoiGianBan;
		this.giaVe = giaVe;
	}
	public String getMaGhe() {
		return maGhe;
	}
	public void setMaGhe(String maGhe) {
		this.maGhe = maGhe;
	}
	public String getMaSuatChieu() {
		return maSuatChieu;
	}
	public void setMaSuatChieu(String maSuatChieu) {
		this.maSuatChieu = maSuatChieu;
	}
	public String getMaHoaDon() {
		return maHoaDon;
	}
	public void setMaHoaDon(String maHoaDon) {
		this.maHoaDon = maHoaDon;
	}
	public LocalDateTime getThoiGianBan() {
		return thoiGianBan;
	}
	public void setThoiGianBan(LocalDateTime thoiGianBan) {
		this.thoiGianBan = thoiGianBan;
	}
	public float getGiaVe() {
		return giaVe;
	}
	public void setGiaVe(float giaVe) {
		this.giaVe = giaVe;
	}
	public String getMaVe() {
		return maVe;
	}
	@Override
	public int hashCode() {
		return Objects.hash(maVe);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		VePhim other = (VePhim) obj;
		return Objects.equals(maVe, other.maVe);
	}
	
	
}
