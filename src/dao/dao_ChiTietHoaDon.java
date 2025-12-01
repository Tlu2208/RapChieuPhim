package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import connectDB.ConnectDB;

import entity.ChiTietHoaDon;

public class dao_ChiTietHoaDon {
	ArrayList<ChiTietHoaDon> list;
	
	public dao_ChiTietHoaDon() {
		// TODO Auto-generated constructor stub
		list = new ArrayList<ChiTietHoaDon>();
		
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * from ChiTietHoaDon";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while(rs.next()) {
				String maHD = rs.getString(1);
				String maVe = rs.getString(2);
				int soLuong= rs.getInt(3);
				float thanhTien = rs.getFloat(4);
				
				ChiTietHoaDon cthd = new ChiTietHoaDon(maHD, maVe, soLuong, thanhTien);
				list.add(cthd);
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	
	public ArrayList<ChiTietHoaDon> getCTHoaDon(String maHD){
		ArrayList<ChiTietHoaDon> l = new ArrayList<ChiTietHoaDon>();
		for(ChiTietHoaDon i : list) {
			if(i.getMaHD().equalsIgnoreCase(maHD))
				l.add(i);
		}
		return l;
	}
	
	public ArrayList<ChiTietHoaDon> getList(){
		return list;
	}
	
	
}
