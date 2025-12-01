package dao;

import java.sql.Statement;
import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import connectDB.ConnectDB;
import entity.Phim; 

public class DSPhim {
	ArrayList<Phim> list;
	public DSPhim() {
		// TODO Auto-generated constructor stub
		list = new ArrayList<Phim>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			System.out.println("Connection = " + con);
			String sql = "Select * from Phim";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			
			while(rs.next()) {
				String maPhim = rs.getString(1);
				String tenPhim = rs.getNString(2);
				String theLoai = rs.getNString(3);
				int thoiLuong = rs.getInt(4);
				String moTa= rs.getNString(5);
				String poster = rs.getNString(6);
				Phim ph = new Phim(maPhim, tenPhim, theLoai, thoiLuong, moTa, poster);
				list.add(ph);		
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public Phim find(String code) {
		for(Phim i : list)
			if(i.getMaPhim().equalsIgnoreCase(code))
				return i;
		return null;
	}
	
	public int findIndex(String code) {
		Phim p = find(code);
		if(p != null)
			return list.indexOf(p);
		return -1;
	}
	
	public boolean addPhim(Phim p) {
		Phim k = find(p.getMaPhim());
		if( k == null) {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			PreparedStatement state = null;
			int n = 0;
			try {
				state = con.prepareStatement("INSERT INTO " + "PHIM values(?,?,?,?,?,?)");
				state.setNString(1, p.getMaPhim());
				state.setNString(2, p.getTenPhim());
				state.setNString(3, p.getTheLoai());
				state.setInt(4, p.getThoiLuong());
				state.setNString(5, p.getMoTa());
				state.setNString(6, p.getPoster());
				
				n = state.executeUpdate();
                if (n > 0) {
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
	
	public boolean removePhim(String code) {
		Phim k = find(code);
		if(k != null) {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			PreparedStatement state = null;
			int n = 0;
			try {
				state = con.prepareStatement("DELETE FROM Phim WHERE maPhim = ?");
				state.setNString(1, code);
				n = state.executeUpdate();
				if(n > 0) {
					list.remove(k);
					return true;
				}
				else return false;
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return false;
	}
	
	public boolean fixPhim(Phim p) {
		Phim k = find(p.getMaPhim());
		if(k != null) {

			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			PreparedStatement state = null;
			int n = 0;
			try {
				state = con.prepareStatement("UPDATE Phim SET tenPhim = ?, theLoai = ?, thoiLuong = ?, moTa = ?, poster = ? WHERE maPhim = ?");
				state.setNString(1, p.getTenPhim());
				state.setNString(2, p.getTheLoai());
				state.setInt(3, p.getThoiLuong());
				state.setNString(4, p.getMoTa());
				state.setNString(5, p.getPoster());		
				state.setString(6, p.getMaPhim());
				
				n = state.executeUpdate();
				if(n>0) {
					list.set(findIndex(p.getMaPhim()), p);
					return true;
				}
				else return false;
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return false;
	}
	
	public int getSize() {
		return list.size();
	}
	
	public ArrayList<Phim> getList() {
		return list;
	}
}
