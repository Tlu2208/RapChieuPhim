package entity;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class SuatChieu {
	protected String maSuatChieu;
	protected LocalDate ngayChieu;
	protected LocalTime gioChieu;
	protected String maPhim;
	protected String maPhong;
	public SuatChieu() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SuatChieu(String maSuatChieu, LocalDate ngayChieu, LocalTime gioChieu, String maPhim, String maPhong) {
		super();
		this.maSuatChieu = maSuatChieu;
		this.ngayChieu = ngayChieu;
		this.gioChieu = gioChieu;
		this.maPhim = maPhim;
		this.maPhong = maPhong;
	}


	public LocalDate getNgayChieu() {
		return ngayChieu;
	}

	public void setNgayChieu(LocalDate ngayChieu) {
		this.ngayChieu = ngayChieu;
	}

	public LocalTime getGioChieu() {
		return gioChieu;
	}

	public void setGioChieu(LocalTime gioChieu) {
		this.gioChieu = gioChieu;
	}

	public String getMaPhim() {
		return maPhim;
	}

	public void setMaPhim(String maPhim) {
		this.maPhim = maPhim;
	}

	public String getMaPhong() {
		return maPhong;
	}

	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}

	public String getMaSuatChieu() {
		return maSuatChieu;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maSuatChieu);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SuatChieu other = (SuatChieu) obj;
		return Objects.equals(maSuatChieu, other.maSuatChieu);
	}
	
	
}
