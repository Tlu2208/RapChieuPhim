USE [master]
GO

/****** Object:  Database [CinemaDB]    Script Date: 01/11/2025 4:43:25 CH ******/
CREATE DATABASE [CinemaDB]
 CONTAINMENT = NONE
 ON  PRIMARY	
( NAME = N'CinemaDB', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL16.MSSQLSERVER\MSSQL\DATA\CinemaDB.mdf' , SIZE = 8192KB , MAXSIZE = UNLIMITED, FILEGROWTH = 65536KB )
 LOG ON 
( NAME = N'CinemaDB_log', FILENAME = N'C:\Program Files\Microsoft SQL Server\MSSQL16.MSSQLSERVER\MSSQL\DATA\CinemaDB_log.ldf' , SIZE = 8192KB , MAXSIZE = 2048GB , FILEGROWTH = 65536KB )
 WITH CATALOG_COLLATION = DATABASE_DEFAULT, LEDGER = OFF
GO

USE [CinemaDB]
go

CREATE TABLE TaiKhoan (
    email VARCHAR(30) PRIMARY KEY,
    matKhau VARCHAR(255) NOT NULL
);

CREATE TABLE NhanVien (
    maNV varchar(30)  PRIMARY KEY,
    hoTen NVARCHAR(100) NOT NULL,
    ngaySinh DATE  NOT NULL,
    gioiTinh VARCHAR(3) CHECK (gioiTinh IN ('Nam','Nữ'))  NOT NULL,
    email VARCHAR(30) NOT NULL,
    soDienThoai VARCHAR(15)  NOT NULL,
    FOREIGN KEY (email) REFERENCES TaiKhoan(email)
);

CREATE TABLE KhachHang(
	maKH varchar(30) PRIMARY KEY,
	tenKH nvarchar(50)  NOT NULL,
	sdt varchar(15)  NOT NULL,
	gioiTinh VARCHAR(3) CHECK (gioiTinh IN ('Nam','Nữ')) NOT NULL
);
CREATE TABLE Phim(
	maPhim VARCHAR(30) primary key,
	tenPhim NVARCHAR(30)  NOT NULL,
	theLoai NVARCHAR(40)  NOT NULL,
	thoiLuong int  NOT NULL,
	moTa NVARCHAR(Max)  NOT NULL,
	poster NVARCHAR (30)  NOT NULL
);
CREATE TABLE HoaDon(
	maHoaDon varchar(30) PRIMARY KEY,
	maNV varchar(30) NOT NULL,
	maKH varchar(30) NOT NULL,
	ngayLap datetime NOT NULL DEFAULT GETDATE(),
	tongTien int not null,
	trangThai NVARCHAR(30) DEFAULT 'ChuaThanhToan',
	FOREIGN KEY (maNV) REFERENCES NhanVien(maNV),
    FOREIGN KEY (maKH) REFERENCES KhachHang(maKH)
);


CREATE TABLE PhongChieu(
	maPhong VARCHAR (30) primary key,
	soHang int NOT NULL,
	soCot int NOT NULL,
	trangThaiPhong nvarchar(20) DEFAULT 'TRONG' NOT NULL
);
CREATE TABLE SuatChieu(
	maSuatChieu VARCHAR (30) primary key ,
	ngayChieu DATE NOT NULL,
	gioChieu TIME NOT NULL,
	maPhim VARCHAR (30) NULL,
	maPhong VARCHAR (30) NOT NULL,
	FOREIGN KEY (maPhim) REFERENCES Phim(maPhim),
	FOREIGN KEY (maPhong) REFERENCES PhongChieu(maPhong)
	);
CREATE TABLE GheNgoi(
	maGhe VARCHAR (30) primary key,
	trangThaiGhe nvarchar(20) NOT NULL,
	row_idx varchar(5) NOT NULL,
	col_idx varchar(5) NOT NULL,
	maSuatChieu varchar(30) NOT NULL,
	FOREIGN KEY (maSuatChieu) REFERENCES SuatChieu(maSuatChieu)
);
CREATE TABLE VePhim(
	maVe varchar(30) PRIMARY KEY,
	maGhe varchar (30) NOT NULL,
	maSuatChieu varchar(30) NOT NULL,
	maHoaDon varchar(30) NOT NULL,
	thoiGianBan datetime NOT NULL,
	giaVe float NOT NULL,
	FOREIGN KEY (maGhe) REFERENCES GheNgoi(maGhe),
	FOREIGN KEY (maSuatChieu) REFERENCES SuatChieu(maSuatChieu),
	FOREIGN KEY (maHoaDon) REFERENCES HoaDon(maHoaDon),
	CONSTRAINT UQ_VePhim_Suat_Ghe UNIQUE (maSuatChieu, maGhe)
);

CREATE TABLE ChiTietHoaDon (
    maHoaDon VARCHAR(30) NOT NULL,
    maVe VARCHAR(30) NOT NULL,
    soLuong INT NOT NULL,
    thanhTien FLOAT NOT NULL,
    PRIMARY KEY (maHoaDon, maVe),
    FOREIGN KEY (maHoaDon) REFERENCES HoaDon(maHoaDon),
    FOREIGN KEY (maVe) REFERENCES VePhim(maVe)
);


INSERT PHIM([maPhim], [tenPhim], [theLoai], [thoiLuong], [moTa], [poster]) 
VALUES(N'p101', N'Quỷ Ẩn Tạng', N'Kinh Dị', 150, N'Săn quỷ, trừ tà Thái Lan', N'poster0.jpg');

INSERT PHIM([maPhim], [tenPhim], [theLoai], [thoiLuong], [moTa], [poster]) 
VALUES(N'p102', N'Làm Giàu Với Ma', N'Hài Kinh Dị', 180, N'Phiêu lưu, hài, tâm lý, tình cảm gia đình', N'poster1.jpg');

INSERT PHIM([maPhim], [tenPhim], [theLoai], [thoiLuong], [moTa], [poster]) 
VALUES(N'p103', N'One Piece Movie 0', N'Anime', 190, N'Phiêu lưu truy tìm kho báu', N'poster2.jpg');

INSERT PHIM([maPhim], [tenPhim], [theLoai], [thoiLuong], [moTa], [poster]) 
VALUES(N'p104', N'Truy Tìm Long Viên Hương', N'Hài hành động võ thuật', 130, N'Cuộc truy tìm và bảo vệ bảo vật của biển cả', N'poster3.jpg');

INSERT PHIM([maPhim], [tenPhim], [theLoai], [thoiLuong], [moTa], [poster]) 
VALUES(N'p105', N'Quỷ Cầu', N'Kinh Dị', 145, N'Sự trả thù của loài chó', N'poster4.jpg');


ALTER TABLE Phim
ALTER COLUMN moTa NVARCHAR(MAX);

UPDATE Phim
SET moTa = N'Ba năm sau cái chết của Yam, Yak vẫn tiếp tục săn lùng linh hồn bí ẩn mặc áo choàng đen. Gặp một cô gái có triệu chứng giống Yam, Yak phát hiện ra người bảo vệ linh hồn, pháp sư ẩn dật Puang, sống trong một khu rừng đầy nguy hiểm. Giữa những phép thuật ma quỷ và những sinh vật nguy hiểm. Khi họ đuổi theo linh hồn mặc áo choàng đen, tiếng kêu đầy ám ảnh của Tee Yod sắp quay trở lại một lần nữa…'
WHERE maPhim = N'p101';

UPDATE Phim
SET moTa = N'Trong Làm Giàu Với Ma, Tuấn Trần vào vai Lanh – một thanh niên lêu lổng, ngờ nghệch, dính vào cờ bạc nợ nần. Trên quãng đường chạy trốn khỏi đám giang hồ chủ nợ hung hãn, anh vô tình "đụng" phải ma nữ Na (Diệp Bảo Ngọc) và bị cô nàng nhờ vả giúp mình tìm gặp đứa con mà cô đã phải lìa xa từ lúc chào đời. Đổi lại, cô sẽ dùng quyền năng tâm linh để giúp anh "làm giàu".'
WHERE maPhim = N'p102';

UPDATE Phim
SET moTa = N'Cốt truyện của bộ phim tập trung vào cuộc gặp gỡ giữa băng hải tặc Mũ Rơm và Ulta - một nữ ca sĩ hết sức nổi tiếng với giọng hát tuyệt vời. Khi nghe tin về buổi biểu diễn của Ulta tại hòn đảo Elegia, Luffy và đồng đội quyết định tham gia. Tuy nhiên, họ sớm nhận ra rằng Ulta đang che giấu một bí mật đáng sợ. Do đó, họ phải đối mặt và giải quyết những mâu thuẫn xoay quanh bí mật đó.'
WHERE maPhim = N'p103';

UPDATE Phim
SET moTa = N'Báu vật làng biển Long Diên Hương bị đánh cắp, mở ra cuộc hành trình truy tìm đầy kịch tính. Không chỉ có võ thuật mãn nhãn, bộ phim còn mang đến tiếng cười, sự gắn kết và những giá trị nhân văn của con người làng chài.'
WHERE maPhim = N'p104';

INSERT INTO TaiKhoan (email, matKhau) VALUES
('nguyennhut@gmail.com', '123456'),
('trananh@gmail.com', 'abcdef'),
('lehong@gmail.com', 'password1'),
('phamtu@gmail.com', 'qwerty123'),
('hoanglinh@gmail.com', 'pass@2025');


INSERT INTO KhachHang(maKH, tenKH, sdt, gioiTinh) VALUES
('kh1', N'Nguyễn Thế Luân', '0939926137','Nam')

INSERT INTO KhachHang(maKH, tenKH, sdt, gioiTinh) VALUES
('kh2', N'Nguyễn Hồng vũ', '0942854095','Nam'),
('kh3', N'Lê Minh Duy', '0332189939','Nam')

INSERT INTO KhachHang(maKH, tenKH, sdt, gioiTinh) VALUES
('kh4', N'Nguyễn Văn Nhựt', '0392967872','Nam'),
('kh5', N'Hồ Hoàng minh', '0987654321','Nữ')

INSERT INTO PhongChieu (maPhong,soCot, soHang, trangThaiPhong) VALUES
('p1', 8, 6, 'TRONG'),
('p2', 8, 6, 'TRONG'),
('p3', 8, 6, 'TRONG'),
('p4', 8, 6, 'TRONG'),
('p5', 8, 6, 'TRONG'),
('p6', 8, 6, 'TRONG')

use master
go

--ALTER DATABASE CinemaDB SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
--DROP DATABASE CinemaDB;

--SELECT name, state_desc, user_access_desc FROM sys.databases WHERE name='CinemaDB';

--ALTER DATABASE CinemaDB SET MULTI_USER WITH ROLLBACK IMMEDIATE;
--GO


