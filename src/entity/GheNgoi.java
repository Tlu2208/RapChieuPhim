package entity;

import java.util.Objects;

public class GheNgoi {
	protected String maGhe;
	protected String trangThai;
	protected String row;
	protected String col;
	protected String maSuatChieu;
	public GheNgoi() {
		super();
		// TODO Auto-generated constructor stub
	}
	public GheNgoi(String maGhe, String trangThai, String row, String col, String maSuatChieu) {
		super();
		this.maGhe = maGhe;
		this.trangThai = trangThai;
		this.row = row;
		this.col = col;
		this.maSuatChieu = maSuatChieu;
	}
	public String getMaGhe() {
		return maGhe;
	}
	public void setMaGhe(String maGhe) {
		this.maGhe = maGhe;
	}
	public String getTrangThai() {
		return trangThai;
	}
	public void setTrangThai(String trangThai) {
		this.trangThai = trangThai;
	}
	public String getRow() {
		return row;
	}
	public void setRow(String row) {
		this.row = row;
	}
	public String getCol() {
		return col;
	}
	public void setCol(String col) {
		this.col = col;
	}
	public String getMaSuatChieu() {
		return maSuatChieu;
	}
	public void setMaSuatChieu(String maSuatChieu) {
		this.maSuatChieu =maSuatChieu;
	}
	@Override
	public int hashCode() {
		return Objects.hash(maGhe);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		GheNgoi other = (GheNgoi) obj;
		return Objects.equals(maGhe, other.maGhe);
	}
	
	
}
