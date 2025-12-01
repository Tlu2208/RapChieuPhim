package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.concurrent.Flow;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import connectDB.ConnectDB;
import dao.DSPhim;
import dao.DSSuatChieu;
import dao.dsPhong;
import entity.Phim;
import entity.Phong;
import entity.SuatChieu;

public class DsPhim extends JPanel implements ActionListener, MouseListener {
	private JPanel north, center, findPanel, btnPanel, listPanel, addPanel;
	private JLabel lblFind;
	private JTextField txtFind;
	private JPanel[] list;
	private JScrollPane scroll;
	private JButton btnSua, btnXoa, btnFind, btnRefesh, btnSuatChieu;
	private JPanel selectedPanel = null;
	private Phim selectedPhim = null;
	
	public DSPhim dsPhim;
	public ArrayList<Phim> ds; 
	public dsPhong dsPhongChieu;
	public ArrayList<Phong> phong;
	public DSSuatChieu dsSuatChieu;
	public ArrayList<SuatChieu> scs;
	String [] listPhong;
	String [] listSc;
	
	public DsPhim() {
		ConnectDB.getInstance().connect();
		
		
		setLayout(new BorderLayout());
		setSize(1000, 700);
		dsPhim = new DSPhim();
		north = new JPanel();
		
		
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.setBackground(new Color(19, 15, 65));
		
		findPanel = new JPanel();
		findPanel.setBackground(new Color(19, 15, 65));
		findPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		findPanel.add(lblFind = new JLabel("Nhập tên phim: "));
		lblFind.setForeground(Color.WHITE);
		findPanel.add(txtFind = new JTextField(30));
		findPanel.add(btnFind = new JButton("Tìm"));
		
		btnPanel = new JPanel();
		btnPanel.setBackground(new Color(19, 15, 65));
		btnPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		btnPanel.add(btnSua = new JButton("Cập nhật thông tin phim"));
		btnPanel.add(btnXoa = new JButton("Xóa phim"));
		btnPanel.add(btnSuatChieu = new JButton("Thêm suất chiếu"));
		btnPanel.add(btnRefesh = new JButton("Xem tất cả phim"));
		
		btnSuatChieu.setEnabled(false);
		btnSua.setEnabled(false);
		btnXoa.setEnabled(false);
		
		north.add(findPanel);
		north.add(btnPanel);
		
		
		center = new JPanel();
		center.setBackground(new Color(19, 15, 65));
		listPanel = new JPanel();
		listPanel.setBackground(new Color(19, 15, 65));
		listPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		//Thêm Panel mặc định
		addPanel = createDefaultPanel();
		ds = dsPhim.getList();
		dsPhongChieu = new dsPhong();
		phong = dsPhongChieu.getList();
		int count = 0;
		listPhong = new String[6];
		for(Phong i : phong) {
			listPhong[count] = i.getMaPhong();
			count++;
		}
		
		dsSuatChieu = new DSSuatChieu();
		
		dsSuatChieu.taoSlotHomNayChoTatCaPhong();
		
		scs = dsSuatChieu.getList();
		
		
		
		refeshListPhim(ds);
		
		listPanel.add(addPanel);
		
		addPanel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				showAddDialog();
			}
		});
		
		float height = (float)dsPhim.getSize()/4;
		int h = (int)Math.ceil(height);
		listPanel.setPreferredSize(new Dimension(1000, h * 500));
		
		scroll = new JScrollPane();
		scroll.setBackground(new Color(19, 15, 65));
		scroll.setForeground(new Color(19, 15, 65));
		scroll.setBorder(new TitledBorder("Danh sách phim"));
		scroll.setPreferredSize(new Dimension(1000, 600));
		scroll.setViewportView(listPanel);
//		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		
		btnFind.addActionListener(this);
		btnXoa.addActionListener(this);
		btnSua.addActionListener(this);
		btnRefesh.addActionListener(this);
		btnSuatChieu.addActionListener(this);
		
		center.add(scroll);		
		add(north, BorderLayout.NORTH);
		add(center, BorderLayout.CENTER);
		
	}
	
	
	
	public static ArrayList<Phim> findPhim(String name, ArrayList<Phim> li) {
		ArrayList<Phim> l = new ArrayList<Phim>();
		for(Phim i : li) {
			String temp = i.getTenPhim().trim().toLowerCase();
			if(temp.contains(name.toLowerCase()))
				l.add(i);
		}
		
		if(l.isEmpty()) return null;
		return l;
	}

	public void showAddDialog() {
		JPanel form = new JPanel();
		form.setPreferredSize(new Dimension(500, 270));
		
		JLabel lblMaPhim = new JLabel("Mã phim: ");
		JLabel lblTenPhim = new JLabel("Tên phim: ");
		JLabel lblTheLoai = new JLabel("Thể loại: ");
		JLabel lblThoiLuong = new JLabel("Thời lượng(phút): ");
		JLabel lblMoTa = new JLabel("Mô tả: ");
		JLabel lblPoster = new JLabel("Link ảnh Poster" );
		
		lblMaPhim.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblTenPhim.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblTheLoai.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblPoster.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblMoTa.setPreferredSize(lblThoiLuong.getPreferredSize());
		
		
		JTextField txtMaPhim = new JTextField(30);
		JTextField txtTenPhim = new JTextField(30);
		JTextField txtTheLoai = new JTextField(30);
		JTextField txtPoster = new JTextField(30);
		JTextField txtThoiLuong = new JTextField(30);
		JTextArea txtMoTa = new JTextArea(4, 30);
		txtMoTa.setLineWrap(true);
		txtMoTa.setWrapStyleWord(true);
		
		form.add(lblMaPhim);
		form.add(txtMaPhim);
		
		form.add(lblTenPhim);
		form.add(txtTenPhim);
		form.add(lblTheLoai);
		form.add(txtTheLoai);
		form.add(lblThoiLuong);
		form.add(txtThoiLuong);
		form.add(lblPoster);
		form.add(txtPoster);
		form.add(lblMoTa);
		form.add(txtMoTa);
		
		int option = JOptionPane.showConfirmDialog(this, form, "Thêm phim mới", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		
		if(option == JOptionPane.OK_OPTION) {
			String ma = txtMaPhim.getText().trim();
			String ten = txtTenPhim.getText().trim();
			String theLoai = txtTheLoai.getText().trim();
			String thoiLuongStr = txtThoiLuong.getText().trim();
			String path = txtPoster.getText().trim();
			String moTa = txtMoTa.getText().trim();
			
			if(ma.isEmpty() || ten.isEmpty() || theLoai.isEmpty() || thoiLuongStr.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Không được để trống thông tin phim!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				return;
			}
			int thoiLuong = 0;
			try {
				if(!thoiLuongStr.isEmpty())
					thoiLuong = Integer.parseInt(thoiLuongStr);
			} catch (NumberFormatException e) {
				// TODO: handle exception
				JOptionPane.showMessageDialog(this, "Thời lượng phim phải là số nguyên!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				return;
			}
			if(thoiLuong <= 0) {
				JOptionPane.showMessageDialog(this, "Thời lượng phim phải lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			Phim newPhim = new Phim(ma, ten, theLoai, thoiLuong, moTa, path);
			boolean add = dsPhim.addPhim(newPhim);
			if(add == false) {
				JOptionPane.showMessageDialog(this, "Thêm phim thất bại do mã bị trùng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
				return;
			}
			
			String poster = "img/"+path;
			JPanel newPanel = createPhim(ten, poster);
			newPanel.addMouseListener(new MouseAdapter() {
			    @Override
			    public void mouseClicked(MouseEvent e) {
			        selectPanel(newPanel, newPhim);
			        if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
						JDialog panel = inforPhim(newPhim);
						JOptionPane.showMessageDialog(DsPhim.this, panel, "Thông tin phim", JOptionPane.INFORMATION_MESSAGE);
	                }
			    }
			});	
			int idx = findAddPanel();
			if(idx >= 0) {
				listPanel.add(newPanel, idx);
			}
			listPanel.revalidate();
			listPanel.repaint();
			
			JOptionPane.showMessageDialog(this, "Thêm phim: " + ten + " thành công!");
		}
		
	}
	
	public int findAddPanel() {
		Component[] comps = listPanel.getComponents();
		for(int i = 0; i < comps.length; i++)
			if(comps[i] == addPanel)
				return i;
		return -1;
	}

//Hàm tạo panel mặc định khi bấm và sẽ tạo phim	
	public static JPanel createDefaultPanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridBagLayout());
		panel.setPreferredSize(new Dimension(220, 300));
		panel.setBackground(new Color(40, 40, 80));
		JLabel lblT = new JLabel("+");
		lblT.setFont(new Font("SansSerif", Font.BOLD, 90));
		lblT.setForeground(Color.gray);
		panel.add(lblT);
		
		panel.addMouseListener(new MouseAdapter() {
		
			@Override
            public void mouseEntered(MouseEvent e) {
                panel.setBackground(new Color(235, 235, 255));
                lblT.setForeground(Color.BLACK);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                panel.setBackground(Color.WHITE);
                lblT.setForeground(Color.GRAY);
            }

		});
		
		return panel;
	}
	
//Hàm tạo Panel cho từng phim
	public static JPanel createPhim(String tenPhim, String path){
		JPanel p = new JPanel();
		p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
		p.setPreferredSize(new Dimension(220, 300));;
		p.setBackground(new Color(40, 40, 80));
		p.setBorder(new LineBorder(Color.white, 2));
		
		ImageIcon iconImg = new ImageIcon(path);
		Image img = iconImg.getImage().getScaledInstance(180, 200, Image.SCALE_SMOOTH);
		JLabel lblImg = new JLabel(new ImageIcon(img));
		lblImg.setHorizontalAlignment(SwingConstants.CENTER);
		lblImg.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		JLabel lblPhim = new JLabel(tenPhim, SwingConstants.CENTER);
		lblPhim.setForeground(Color.WHITE);
		lblPhim.setFont(new Font("Arial", Font.BOLD, 16));
		lblPhim.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		p.add(Box.createVerticalStrut(10));
		p.add(lblImg);
		p.add(Box.createVerticalStrut(15));
		p.add(lblPhim);
		
		return p;
	}
	
	public void refeshListPhim(ArrayList<Phim> li) {
		listPanel.removeAll();
		for(Phim i : li) {
			String po = "img/" + i.getPoster();
			JPanel p = createPhim(i.getTenPhim(), po);

			p.addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					selectPanel(p, i);
					if (e.getClickCount() == 2 && SwingUtilities.isLeftMouseButton(e)) {
						inforPhim(i);
	                }
				}
			});

			listPanel.add(p);
		}
		listPanel.add(addPanel);
		listPanel.revalidate();
		listPanel.repaint();
		if(dsPhim.getSize() == 0) {
			btnSua.setEnabled(false);
			btnXoa.setEnabled(false);
		}
	}
	
	public void selectPanel(JPanel panel, Phim phim) {
		if(selectedPanel != null && selectedPanel != panel) {
			selectedPanel.setBorder(new LineBorder(Color.white, 2));
			selectedPanel.setBackground(new Color(40, 40, 80));
		}
		
		 if (selectedPanel == panel) {
		        selectedPanel.setBorder(new LineBorder(Color.white, 2));
		        selectedPanel.setBackground(new Color(40, 40, 80));
		        selectedPanel = null;
		        selectedPhim = null;
		        btnSua.setEnabled(false);
		        btnXoa.setEnabled(false);
		        btnSuatChieu.setEnabled(false);
		    } else {
		        // chọn panel mới
		        panel.setBorder(new LineBorder(Color.YELLOW, 3));
		        panel.setBackground(new Color(60, 60, 120));
		        selectedPanel = panel;
		        selectedPhim = phim;
		        btnSua.setEnabled(true);
		        btnXoa.setEnabled(true);
		        btnSuatChieu.setEnabled(true);
		    }
	}
	
	public void showUpdatePhim(Phim phim) {
		JPanel form = new JPanel();
		form.setPreferredSize(new Dimension(500, 270));
		JTextField txtTen = new JTextField(phim.getTenPhim(), 40);
		JTextField txtTheloai = new JTextField(phim.getTheLoai(), 40);
		JTextField txtThoiLuong = new JTextField(String.valueOf(phim.getThoiLuong()), 40);
		JTextField txtPoster = new JTextField(phim.getPoster(), 40);
		JTextArea txtMota = new JTextArea(phim.getMoTa(), 4, 40);
		
		form.add(new Label("Tên phim:"));	form.add(txtTen);
		form.add(new Label("Thể loại: "));	form.add(txtTheloai);
		form.add(new Label("Thời lượng: ")); form.add(txtThoiLuong);
		form.add(new Label("Link ảnh: ")); form.add(txtPoster);
		form.add(new Label("Mô tả: ")); form.add(txtMota);
		
		int option = JOptionPane.showConfirmDialog(this, form, "Cập nhật thông tin phim", JOptionPane.OK_CANCEL_OPTION);
		if(option == JOptionPane.OK_OPTION) {
			int choice = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn cập nhật thông tin phim?", "Thông báo", JOptionPane.YES_NO_OPTION);
			if(choice == JOptionPane.YES_OPTION) {
				if(txtTen.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(this, "Không được để trống tên phim!", "Lỗi", JOptionPane.ERROR_MESSAGE);
		            return;
				}
				if(txtTheloai.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(this, "Không được để trống thể loại phim!", "Lỗi", JOptionPane.ERROR_MESSAGE);
		            return;
				}
				if(txtThoiLuong.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(this, "Không được để trống thời lượng phim!", "Lỗi", JOptionPane.ERROR_MESSAGE);
		            return;
				}
				
				phim.setTenPhim(txtTen.getText().trim());
				phim.setTheLoai(txtTheloai.getText().trim());
				try {
					if(Integer.parseInt(txtThoiLuong.getText().trim()) > 0)
						phim.setThoiLuong(Integer.parseInt(txtThoiLuong.getText().trim()));
					else {
						JOptionPane.showMessageDialog(this, "Thời lượng phải là lớn hơn 0!", "Lỗi", JOptionPane.ERROR_MESSAGE);
			            return;
					}
				} catch (NumberFormatException e) {
					// TODO: handle exception
					JOptionPane.showMessageDialog(this, "Thời lượng phải là số", "Lỗi", JOptionPane.ERROR_MESSAGE);
		            return;
				}
				phim.setPoster(txtPoster.getText().trim());
				phim.setMoTa(txtMota.getText().trim());
				dsPhim.fixPhim(phim);
				refeshListPhim(dsPhim.getList());
				JOptionPane.showMessageDialog(this, "Cập nhật thành công", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
				
			}
		}
	}
	
	public void showDeletePhim(Phim phim) {
		int choice = JOptionPane.showConfirmDialog(this, "Bạn có chắc muốn xóa phim không ?", "Thông báo", JOptionPane.YES_NO_OPTION);
		if(choice == JOptionPane.YES_OPTION) {
			boolean k = dsPhim.removePhim(phim.getMaPhim());
			if(k == true) {
				refeshListPhim(dsPhim.getList());
				JOptionPane.showMessageDialog(this, "Xóa phim thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
			}
			else {
				JOptionPane.showMessageDialog(this, "Không thể xóa phi vì các suất chiếu đã được đặt!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
				return;
			}
		}
		else {
			JOptionPane.showMessageDialog(this, "Bạn đã không xóa!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
			return;
		}
	}
	
	public JDialog inforPhim(Phim phim) {
		JDialog temp = new JDialog();
		temp.setSize(650, 400);
		temp.setLayout(new BorderLayout(10, 10));
		temp.setBackground(new Color(253, 252, 240));
		temp.setLocationRelativeTo(null);
		
		
		JPanel imgPanel = new JPanel();
		imgPanel.setLayout(new BoxLayout(imgPanel, BoxLayout.Y_AXIS));
		imgPanel.setBackground(new Color(253, 252, 240));
		imgPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		ImageIcon i = new ImageIcon("img/" + phim.getPoster());
		Image icon = i.getImage().getScaledInstance(220, 270, Image.SCALE_SMOOTH);
		JLabel img = new JLabel(new ImageIcon(icon));
		img.setAlignmentY(Component.CENTER_ALIGNMENT);
		imgPanel.add(img);
		
		
		JPanel textPanel = new JPanel();
		textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
		textPanel.setBackground(new Color(253, 252, 240));
		textPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
		JLabel p1, p2, p3, p4;
		
		textPanel.add(Box.createVerticalStrut(10));
		textPanel.add(p1 = new JLabel("Tên phim: " + phim.getTenPhim()));
		textPanel.add(Box.createVerticalStrut(10));
		textPanel.add(p2 = new JLabel("Thể loại: " + phim.getTheLoai()));
		textPanel.add(Box.createVerticalStrut(10));
		textPanel.add(p3 = new JLabel("Thời lượng: " + phim.getThoiLuong() + " phút"));
		textPanel.add(Box.createVerticalStrut(10));
		textPanel.add(p4 = new JLabel("<html><body style = 'width:220px;'> Mô tả: " + phim.getMoTa().replaceAll("\n", "<br>") +"</body></html>"));
		
		p1.setFont(new Font("Arial", Font.BOLD ,20));
		p2.setFont(new Font("Arial", Font.PLAIN ,17));
		p3.setFont(new Font("Arial", Font.PLAIN ,17));

		
		
		temp.add(imgPanel, BorderLayout.WEST);
		temp.add(textPanel, BorderLayout.CENTER);
		temp.setVisible(true);
		
		return temp;

	}
	
	public void themSuatChieu(Phim phim) {
	    JPanel form = new JPanel();
	    form.setPreferredSize(new Dimension(420, 180));
	    form.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

	    JLabel lblTenPhim = new JLabel("Tên phim:");
	    JTextField txtTenPhim = new JTextField(phim.getTenPhim(), 30);
	    txtTenPhim.setEditable(false);

	    JLabel lblMaPhong = new JLabel("Phòng:");
	    JComboBox<String> cbPhong = new JComboBox<>(listPhong);

	    JLabel lblGio = new JLabel("Chọn suất (mã - giờ):");
	    JComboBox<String> cbSlot = new JComboBox<>();

	    // mặc định ngày hiện tại (nếu cần cho người chọn ngày, sửa phần này)
	    java.time.LocalDate ngay = java.time.LocalDate.now();

	    // khi đổi phòng -> load slot trống
	    cbPhong.addActionListener(e -> {
	        cbSlot.removeAllItems();
	        String maPhong = (String) cbPhong.getSelectedItem();
	        if (maPhong == null) return;
	        ArrayList<SuatChieu> slots = loadAvailableSlots(maPhong, ngay);
	        if (slots.isEmpty()) {
	            cbSlot.addItem("---- Không còn slot trống ----");
	            cbSlot.setEnabled(false);
	        } else {
	            cbSlot.setEnabled(true);
	            for (SuatChieu s : slots) {
	                // hiển thị: maSuat - HH:mm
	                String item = s.getMaSuatChieu() + " - " + s.getGioChieu().toString();
	                cbSlot.addItem(item);
	            }
	        }
	    });

	    // khởi tạo lần đầu với phòng đầu tiên
	    if (cbPhong.getItemCount() > 0) {
	        cbPhong.setSelectedIndex(0);
	        cbPhong.getActionListeners()[0].actionPerformed(null); // gọi load một lần
	    }

	    form.add(lblTenPhim); form.add(txtTenPhim);
	    form.add(lblMaPhong); form.add(cbPhong);
	    form.add(lblGio); form.add(cbSlot);

	    int option = JOptionPane.showConfirmDialog(this, form, "Thêm suất chiếu", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
	    if (option == JOptionPane.OK_OPTION) {
	        if (!cbSlot.isEnabled() || cbSlot.getItemCount() == 0 || cbSlot.getSelectedItem() == null) {
	            JOptionPane.showMessageDialog(this, "Không có slot trống để gán phim vào!", "Thông báo", JOptionPane.WARNING_MESSAGE);
	            return;
	        }
	        String selected = (String) cbSlot.getSelectedItem();
	        if (selected.startsWith("----")) {
	            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng khác hoặc tạo slot.", "Thông báo", JOptionPane.WARNING_MESSAGE);
	            return;
	        }
	        String maSuatChieu = selected.split(" - ")[0];

	        // Cập nhật DB: gán maPhim cho suất đã chọn
	        try {
	            java.sql.Connection con = ConnectDB.getConnection();
	            String sql = "UPDATE SuatChieu SET maPhim = ? WHERE maSuatChieu = ?";
	            java.sql.PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, phim.getMaPhim());
	            ps.setString(2, maSuatChieu);
	            int updated = ps.executeUpdate();
	            ps.close();

	            if (updated > 0) {
	                // reload danh sách suất trong DAO để GUI cập nhật
	                dsSuatChieu = new DSSuatChieu(); // reload
	                scs = dsSuatChieu.getList();

	                JOptionPane.showMessageDialog(this, "Gán suất chiếu thành công!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            } else {
	                JOptionPane.showMessageDialog(this, "Gán suất chiếu thất bại (slot có thể đã được gán).", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            }
	        } catch (Exception ex) {
	            ex.printStackTrace();
	            JOptionPane.showMessageDialog(this, "Lỗi khi cập nhật DB: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
	        }
	    }
	}

	
	private ArrayList<SuatChieu> loadAvailableSlots(String maPhong, java.time.LocalDate ngay) {
	    ArrayList<SuatChieu> slots = new ArrayList<>();
	    try {
	        java.sql.Connection con = ConnectDB.getConnection();
	        String sql = "SELECT maSuatChieu, gioChieu FROM SuatChieu WHERE maPhong = ? AND ngayChieu = ? AND maPhim IS NULL ORDER BY gioChieu";
	        java.sql.PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, maPhong);
	        ps.setObject(2, ngay);
	        java.sql.ResultSet rs = ps.executeQuery();
	        while(rs.next()) {
	            String maSuat = rs.getString("maSuatChieu");
	            java.time.LocalTime gio = rs.getObject("gioChieu", java.time.LocalTime.class);
	            slots.add(new SuatChieu(maSuat, ngay, gio, null, maPhong));
	        }
	        rs.close();
	        ps.close();
	    } catch (Exception ex) {
	        ex.printStackTrace();
	    }
	    return slots;
	}


	
	
	
	public static void main(String[] args) {
		new DsPhim();
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub 
		
		
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object source = e.getSource();
		if(source.equals(btnFind)) {
			String ten = txtFind.getText().trim();
			ArrayList<Phim> result = findPhim(ten, dsPhim.getList());
			if(result == null) {
				JOptionPane.showMessageDialog(this, "Không tìm thấy phim", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
				return;
			}
			else {
				refeshListPhim(result);
			}
		}
		
		else if(source.equals(btnRefesh)) {
			refeshListPhim(dsPhim.getList());
		}
		
		else if(source.equals(btnSua)) {
			if(selectedPhim == null) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phim cần cập nhật", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
				return;
			}
			else {
				showUpdatePhim(selectedPhim);
			}
		}
		else if(source.equals(btnXoa)) {
			showDeletePhim(selectedPhim);
		}
		
		else if(source.equals(btnSuatChieu)) {
			if(selectedPanel == null) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn phim cần thêm suất chiếu", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
				return;
			}
			else {
			themSuatChieu(selectedPhim);	
			}
		}
	}
}
