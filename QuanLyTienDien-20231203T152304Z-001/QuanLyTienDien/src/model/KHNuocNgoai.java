/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.Date;

/**
 *
 * @author vy746
 */
public class KHNuocNgoai extends KhachHang{
    private String quocTich;
    
    public KHNuocNgoai(){}

    public KHNuocNgoai(String quocTich) {
        this.quocTich = quocTich;
    }

    public KHNuocNgoai(String quocTich, String maKH, String ten, String loaiKH, Date ngayRaHD, int soLuong, double donGia) {
        super(maKH, ten, loaiKH, ngayRaHD, soLuong, donGia);
        this.quocTich = quocTich;
    }

    public KHNuocNgoai(String loaiKH, String ma, String ten, java.sql.Date ngay, String doiTuong, int soLuong, double donGia, int dinhMuc, String quocTich, double thanhTien) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public String getQuocTich() {
        return quocTich;
    }

    public void setQuocTich(String quocTich) {
        this.quocTich = quocTich;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong*donGia;
    }

    @Override
    public String toString() {
        return "KHNuocNgoai{" +super.toString()+ "quocTich=" + quocTich + '}';
    }
    
    public Object[] toArray()
    {
        return new Object[]{loaiKH,quocTich,maKH,ten,soLuong,donGia,tinhThanhTien(),null,null,null};
    }
}
