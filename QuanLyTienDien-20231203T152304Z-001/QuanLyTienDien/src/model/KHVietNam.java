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
public class KHVietNam extends KhachHang {

    private String doiTuongKH;
    private int dinhMuc;

    public KHVietNam() {
    }

    public KHVietNam(String doiTuongKH, int dinhMuc) {
        this.doiTuongKH = doiTuongKH;
        this.dinhMuc = dinhMuc;
    }

    public KHVietNam(String doiTuongKH, int dinhMuc, String maKH, String ten, String loaiKH, Date ngayRaHD, int soLuong, double donGia) {
        super(maKH, ten, loaiKH, ngayRaHD, soLuong, donGia);
        this.doiTuongKH = doiTuongKH;
        this.dinhMuc = dinhMuc;
    }

    

    public String getDoiTuongKH() {
        return doiTuongKH;
    }

    public void setDoiTuongKH(String doiTuongKH) {
        this.doiTuongKH = doiTuongKH;
    }

    public int getDinhMuc() {
        return dinhMuc;
    }

    public void setDinhMuc(int dinhMuc) {
        this.dinhMuc = dinhMuc;
    }

    @Override
    public double tinhThanhTien() {
        if (soLuong <= dinhMuc) {
            return soLuong * donGia;
        } else {
            return (soLuong * donGia * dinhMuc) + (soLuong - dinhMuc) * donGia * 2.5;
        }
    }

    public Object[] toArray() {
        return new Object[]{loaiKH, maKH, ten, soLuong, donGia,tinhThanhTien(), null, null, null,};
    }

}
