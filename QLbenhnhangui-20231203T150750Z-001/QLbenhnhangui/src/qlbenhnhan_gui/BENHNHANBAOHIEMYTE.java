/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package QLBENHNHAN_GUI;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author ADMIN
 */
public class BENHNHANBAOHIEMYTE extends BENHNHAN {
    private String MSBH;

    public String getMSBH() {
        return MSBH;
    }

    public void setMSBH(String MSBH) {
        this.MSBH = MSBH;
    }
    
    public BENHNHANBAOHIEMYTE() {
        super();
    }

    public BENHNHANBAOHIEMYTE(char LoaiBH, String MABN, String Hoten, Date Ngaynhapvien, String MSBH, Boolean PhongTYC) {
        super(LoaiBH, MABN, Hoten, Ngaynhapvien, PhongTYC);
        this.MSBH = MSBH;
    }
    
    @Override
    public void Xuat() {
        super.Xuat();
        System.out.println("Mã số bảo hiểm y tế: " + this.MSBH);
        System.out.println("Hóa đơn viện phí: " + this.TinhhoadonVP());
    }
    
    @Override
    public void Nhap() {
        super.Nhap();
        super.LoaiBH = 'y';
        System.out.print("Nhập mã số bảo hiểm y tế: ");
        this.MSBH = super.sc.nextLine();
    }
    
    @Override
    public double TinhhoadonVP() {
        if (super.PhongTYC = true) {
            return (super.Songaynhapvien() * super.DGP * 200000) - ((super.Songaynhapvien() * super.DGP) * 0.7);
        }
        else {
            return (super.Songaynhapvien() * super.DGP) - ((super.Songaynhapvien() * super.DGP) * 0.7);
        }
    }
    
    @Override
    public String toString() {
        SimpleDateFormat fmd = new SimpleDateFormat("dd/MM/yyyy");
        return  "@" + "\r\n"
                + "Mabenhnhan: " + super.MABN + "\r\n"
                + "Hoten: " + super.Hoten + "\r\n"
                + "Ngaynhapvien: " + fmd.format(super.Ngaynhapvien) + "\r\n"
                + "Phongtheoyeucau: " + super.PhongTYC + "\r\n"
                + "Loaibaohiem: " + super.LoaiBH + "\r\n"
                + "Mabaohiem: " + this.MSBH + "\r\n";      
    }
}
