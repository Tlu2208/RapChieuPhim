package gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

import javax.swing.*;
import javax.xml.transform.Source;

import connectDB.ConnectDB;
import dao.dao_TaiKhoan;
import entity.TaiKhoan;

public class GUI_DangNhap extends JFrame implements ActionListener {

    private Box boxChinh, box1, box2, box3;
    private JLabel lblTitle, lblquenmk, lblLogo;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JButton btnRegister;
    private JToggleButton btnTogglePassword;
    public dao_TaiKhoan tk;
	private TaiKhoan tkDangNhap;
    public GUI_DangNhap() {
    	ConnectDB.getInstance().connect();
    	tk = new dao_TaiKhoan();
        boxChinh = new Box(BoxLayout.Y_AXIS);

        // ---------------- PHẦN TRÊN ----------------
        box1 = new Box(BoxLayout.Y_AXIS);
        box1.setPreferredSize(new Dimension(500, 50));
        box1.add(Box.createVerticalGlue());
        ImageIcon icon = new ImageIcon("img/logo.jpg");
        Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        lblLogo = new JLabel(new ImageIcon(img));
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        box1.add(lblLogo);

        boxChinh.add(box1);

        // ---------------- PHẦN GIỮA ----------------
        box2 = new Box(BoxLayout.Y_AXIS);
        box2.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        lblTitle = new JLabel("Đăng nhập", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        box2.add(lblTitle);
        box2.add(Box.createVerticalStrut(10));

        txtEmail = new JTextField();
        txtEmail.setBorder(BorderFactory.createTitledBorder("Email"));
        txtEmail.setMaximumSize(new Dimension(400,50));
        box2.add(txtEmail);
        box2.add(Box.createVerticalStrut(10));

        // Panel chứa password field và nút toggle
        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BorderLayout());
        passwordPanel.setMaximumSize(new Dimension(400, 50));
        passwordPanel.setBorder(BorderFactory.createTitledBorder("Mật khẩu"));
        
        txtPassword = new JPasswordField();
        txtPassword.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passwordPanel.add(txtPassword, BorderLayout.CENTER);
        
        // Nút toggle ẩn/hiện mật khẩu
        btnTogglePassword = new JToggleButton(new ImageIcon(new ImageIcon("img/eye.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        btnTogglePassword.setFont(new Font("", Font.PLAIN, 16));
        btnTogglePassword.setPreferredSize(new Dimension(45, 30));
        btnTogglePassword.setFocusPainted(false);
        btnTogglePassword.setBorderPainted(false);
        btnTogglePassword.setContentAreaFilled(false);
        btnTogglePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTogglePassword.addActionListener(this);
        passwordPanel.add(btnTogglePassword, BorderLayout.EAST);
        box2.add(passwordPanel);
        box2.add(Box.createVerticalStrut(20));

        btnRegister = new JButton("ĐĂNG NHẬP TÀI KHOẢN");
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setBackground(new Color(0, 32, 96));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        btnRegister.setMaximumSize(new Dimension(400, 50));	
        btnRegister.addActionListener(this);
        box2.add(btnRegister);
        box2.add(Box.createVerticalStrut(15));

        lblquenmk = new JLabel("Quên mật khẩu?");
        lblquenmk.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblquenmk.setForeground(Color.BLUE);
        lblquenmk.setCursor(new Cursor(Cursor.HAND_CURSOR));
        box2.add(lblquenmk);

        boxChinh.add(box2);

        // ---------------- PHẦN DƯỚI ----------------
        box3 = new Box(BoxLayout.Y_AXIS);
        box3.setPreferredSize(new Dimension(500, 50));
        box3.add(Box.createVerticalGlue());
        boxChinh.add(box3);

        add(boxChinh, BorderLayout.CENTER);
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GUI_DangNhap();
    }

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		 if (btnTogglePassword.isSelected()) {
             txtPassword.setEchoChar((char) 0); // Hiện mật khẩu
         } else {
             txtPassword.setEchoChar('•'); // Ẩn mật khẩu
         }
		 if(e.getSource()== btnRegister) {
	            String email = txtEmail.getText().trim();
	            String pass = new String(txtPassword.getPassword());
			 if(tk.check(email, pass)) {
				 JOptionPane.showMessageDialog(null,"Đăng nhập thành công","Thông báo", JOptionPane.INFORMATION_MESSAGE);
				 tkDangNhap = tk.getTaiKhoan(email); 
				 try {
					new Home(tkDangNhap);
					dispose();
					} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			 }
			 else {
				 JOptionPane.showMessageDialog(null,"Sai email hoặc mật khẩu","Thông báo", JOptionPane.INFORMATION_MESSAGE);
			 }
		 }
	}
}

