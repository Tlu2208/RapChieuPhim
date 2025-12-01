package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.Phong;

public class dsPhong {
	ArrayList<Phong> list;
	
	public dsPhong() {
		list = new ArrayList<Phong>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * FROM PhongChieu";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while(rs.next()) {
				String maPhong = rs.getString(1);
				int soHang = rs.getInt(2);
				int soCot = rs.getInt(3);
				String trangThai = rs.getNString(4);
				
				Phong p = new Phong(maPhong, soHang, soCot, trangThai);
				list.add(p);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public Phong find(String code) {
		for(Phong i : list)
			if(i.getMaPhong().equalsIgnoreCase(code))
				return i;
		return null;
	}
	
	public int findIndex(String code) {
		Phong p = find(code);
		if(p != null)
			return list.indexOf(p);
		return -1;
	}
	
	public boolean addPhong(Phong p) {
		Phong k = find(p.getMaPhong());
		if(k == null) {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			PreparedStatement state = null;
			int n = 0;
			try {
				state = con.prepareStatement("INSERT INTO PhongChieu values(?, ?, ?, ?)");
				state.setString(1, p.getMaPhong());
				state.setInt(2, p.getSoHang());
				state.setInt(3, p.getSoCot());
				state.setNString(4, p.getTrangThai());
				n = state.executeUpdate();
				if(n > 0) {
					list.add(p);
					return true;
				}
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
				return false;
			}
		}
		return false;
	}
	
	public ArrayList<Phong> getList(){
		return list;
	}
}
