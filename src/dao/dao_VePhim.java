package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.VePhim;

public class dao_VePhim {
	ArrayList<VePhim> list;
	public dao_VePhim() {
		list = new ArrayList<VePhim>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * from VePhim";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while(rs.next()) {
				String maVe = rs.getString(1);
				String maGhe = rs.getString(2);
				String maSuatChieu = rs.getString(3);
				String maHD = rs.getString(4);
				java.sql.Timestamp thoiGianBan = rs.getTimestamp(5);
				LocalDateTime thoigian = thoiGianBan.toLocalDateTime();
				float gia = rs.getFloat(6);
				VePhim ve = new VePhim(maVe, maGhe, maSuatChieu, maHD, thoigian, gia);
				list.add(ve);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public VePhim getVe(String maVe) {
		for(VePhim i : list)
			if(i.getMaVe().equalsIgnoreCase(maVe))
				return i;
		return null;
	}
}
