package gui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.concurrent.Flow;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;

import connectDB.ConnectDB;
import dao.DSPhim;
import entity.Phim;
import entity.TaiKhoan;
import gui.GUI_CaNhan;
import gui.GUI_HoaDon;
import gui.GUI_BanVe;
import gui.GUI_ThongKe;

public class Home extends JFrame implements ActionListener {
	private JPanel north, center, main, west, poster, listFilm, film1, film2, film3;
	private JButton  btnTrangChu, btnPhim, btnBanVe, btnHoaDon, btnThongKe, btnCaNhan, btnCapNhat, btnDangXuat;
	private JLabel lblTilte, lblImg1;
	private BufferedImage img1;
	private JScrollPane scroll;
	private JPanel listPanel;
	private GUI_CaNhan caNhan;
	private GUI_HoaDon hoaDon;	
	public DSPhim ds;
	private DsPhim dsPhim;
	private GUI_BanVe banVe;
	private GUI_ThongKe thongKe;
	
	
	public Home(TaiKhoan tkDangNhap) throws IOException {
		// TODO Auto-generated constructor stub
		ConnectDB.getInstance().connect();
		//NORTH
		north = new JPanel();
		north.setBackground(new Color(19, 15, 65));
		north.add(lblTilte = new JLabel("HỆ THỐNG QUẢN LÝ RẠP CHIẾU PHIM"));
		Font font = new Font("Arial", Font.BOLD, 30);
		lblTilte.setFont(font);
		lblTilte.setForeground(Color.WHITE);
		String mail = tkDangNhap.getEmail();
		
		//CENTER
		center = new JPanel(new CardLayout());
		main = new JPanel();
		dsPhim = new DsPhim();
		hoaDon = new GUI_HoaDon();
		banVe = new GUI_BanVe(mail);
		thongKe = new GUI_ThongKe();
		caNhan = new GUI_CaNhan(tkDangNhap);
		main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
		main.setBackground(new Color(19, 15, 65));
		center.setBackground(new Color(19, 15, 65));
		
		//Poster
		poster = new JPanel();
		poster.setBackground(new Color(19, 15, 65));
		img1 = ImageIO.read(new File("img/980x448_25_.jpg"));
		Dimension d = getScaledDimension(img1.getWidth(), img1.getHeight(), 800, 500);
		BufferedImage s = resizeImageHighQuality(img1, d.width, d.height);
		lblImg1 = new JLabel(new ImageIcon(s));
		lblImg1.setBorder(null);
		lblImg1.setOpaque(false);
		poster.add(lblImg1);
		
		//DSPhim trong trang chur
		listFilm = new JPanel();
		listFilm.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		listFilm.setBackground(new Color(19, 15, 65));
		
		//Lay dsPHim để thêm vào
		ds = new DSPhim();
		refeshListPhim(ds.getList());
		
		scroll = new JScrollPane();
		scroll.setBackground(new Color(19, 15, 65));
		scroll.setForeground(Color.WHITE);
		scroll.setBorder(new TitledBorder("Danh sách phim"));
		scroll.setViewportView(listFilm);
		main.add(poster);
		main.add(scroll);
		
		
		center.add(main, "Main");
		center.add(dsPhim, "DS_Phim");
		center.add(hoaDon, "Hoa_Don");
		center.add(banVe, "Ban_Ve");
		center.add(thongKe, "Thong_Ke");
		center.add(caNhan, "Ca_Nhan");
	
				
		
		west = new JPanel();
		west.setPreferredSize(new Dimension(180, 0));
		west.add(Box.createVerticalStrut(10));
		west.setLayout(new BoxLayout(west, BoxLayout.Y_AXIS));
		west.add(btnTrangChu = new JButton("Trang chủ"));
		west.add(Box.createVerticalStrut(10));
		
		west.add(btnPhim = new JButton("Danh sách phim"));
		west.add(Box.createVerticalStrut(10));
		
		west.add(btnBanVe = new JButton("Bán vé"));
		west.add(Box.createVerticalStrut(10));
		
		west.add(btnHoaDon= new JButton("Hóa đơn"));
		west.add(Box.createVerticalStrut(10));
				
		west.add(btnThongKe = new JButton("Thống kê doanh thu"));
		west.add(Box.createVerticalStrut(10));
		
		west.add(btnCaNhan = new JButton("Cá nhân"));
		
		btnTrangChu.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
		btnTrangChu.setBackground(new Color(19, 15, 55));
		btnTrangChu.setForeground(Color.white);
		btnTrangChu.setBorderPainted(false);
		btnTrangChu.setFocusPainted(false);
		
		styleButton(btnTrangChu);
		styleButton(btnHoaDon);
		styleButton(btnPhim);
		styleButton(btnThongKe);
		styleButton(btnBanVe);
		styleButton(btnCaNhan);
		
		west.setBackground(new Color(19, 15, 30));
		
		btnTrangChu.addActionListener(this);
		btnPhim.addActionListener(this);
		btnHoaDon.addActionListener(this);
		btnThongKe.addActionListener(this);
		btnBanVe.addActionListener(this);
		btnCaNhan.addActionListener(this);
		
		add(north, BorderLayout.NORTH);
		add(center, BorderLayout.CENTER);
		add(west, BorderLayout.WEST);
	
		showCard("Main");
		setSize(1200, 800);
		setLocationRelativeTo(null);
		setVisible(true);	
	}
	
	private void styleButton(JButton button) {
	    button.setMaximumSize(new Dimension(150, 40)); // Giới hạn chiều rộng
	    button.setAlignmentX(Component.CENTER_ALIGNMENT); // Căn giữa
	    button.setBackground(new Color(19, 15, 55));
	    button.setForeground(Color.WHITE);
	    button.setBorderPainted(false);
	    button.setFocusPainted(false);
	}
	
	
	public static BufferedImage resizeImageHighQuality(BufferedImage originalImage, int targetWidth, int targetHeight) {
	    BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, 
	            originalImage.getColorModel().hasAlpha() ? BufferedImage.TYPE_INT_ARGB : BufferedImage.TYPE_INT_RGB);
	    Graphics2D g2 = resizedImage.createGraphics();

	    g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
	    g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    g2.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
	    g2.dispose();

	    return resizedImage;
	}
	
	public static Dimension getScaledDimension(int srcWidth, int srcHeight, int maxWidth, int maxHeight) {
	    double ratio = Math.min((double)maxWidth / srcWidth, (double)maxHeight / srcHeight);
	    int newW = (int) Math.round(srcWidth * ratio);
	    int newH = (int) Math.round(srcHeight * ratio);
	    return new Dimension(newW, newH);
	}
	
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
		listFilm.removeAll();
		for(Phim i : li) {
			String po = "img/" + i.getPoster();
			JPanel p = createPhim(i.getTenPhim(), po);
			listFilm.add(p);
		}
		listFilm.revalidate();
		listFilm.repaint();
	}
	
	private void showCard(String name) {
		CardLayout cl = (CardLayout) center.getLayout();
		cl.show(center, name);
	}

	
//	public static void main(String[] args) {
//		try {
//			new Home(TaiKhoan tk);
//		} catch (Exception e) {
//			// TODO: handle exception
//		}
//	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object source = e.getSource();
		
		if(source.equals(btnPhim)) {
			showCard("DS_Phim");
		}
		
		if(source.equals(btnTrangChu)) {
			showCard("Main");
		}
		if(source.equals(btnBanVe)) {
			showCard("Ban_Ve");
		}
		if(source.equals(btnThongKe)) {
			showCard("Thong_Ke");
		}
		if(source.equals(btnHoaDon)) {
			showCard("Hoa_Don");
		}
		if(source.equals(btnCaNhan)) {
			showCard("Ca_Nhan");
		}
	}
}
