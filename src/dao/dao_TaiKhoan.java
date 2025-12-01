package dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.concurrent.ForkJoinPool;

import javax.swing.JOptionPane;

import connectDB.ConnectDB;
import entity.TaiKhoan;

public class dao_TaiKhoan {
	ArrayList<TaiKhoan> list;
	public dao_TaiKhoan() {
		// TODO Auto-generated constructor stub
		list = new ArrayList<TaiKhoan>();
		try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "Select * from TaiKhoan";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while (rs.next()) {
				String email = rs.getString("email");
				String mk = rs.getString("matKhau");
				TaiKhoan tk = new TaiKhoan(email, mk);
				list.add(tk);
			}
			} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	public boolean check(String email, String pass) {
	    for (TaiKhoan taiKhoan : list) {
	        if (taiKhoan.getEmail() != null && taiKhoan.getMatKhau() != null) {
	            if (taiKhoan.getEmail().equalsIgnoreCase(email) &&
	                taiKhoan.getMatKhau().equalsIgnoreCase(pass)) {
	                return true;
	            }
	        }
	    }
	    return false;
	}
	public TaiKhoan getTaiKhoan(String email) {
	    for (TaiKhoan tk : list) {
	        if(tk.getEmail().equalsIgnoreCase(email)) {
	            return tk;
	        }
	    }
	    return null;
	}

}
