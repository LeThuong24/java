/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vy746
 */
public class DSKhachHang {
    ArrayList<KhachHang> dskh = new ArrayList<>();
    public DSKhachHang(){
        dskh.add(new KHNuocNgoai("My","KH01","Thomas","KH Nuoc Ngoai",null,10,2));
        dskh.add(new KHNuocNgoai("Han","KH02","Rosie","KH Nuoc Ngoai",null,20,5));
        dskh.add(new KHNuocNgoai("Anh","KH03","Frenkie","KH Nuoc Ngoai",null,15,2));
        dskh.add(new KHNuocNgoai("Argentina","KH04","Messi","KH Nuoc Ngoai",null,30,5));
    }
    public boolean themVaoDS(KhachHang kh){
        return dskh.add(kh);
    }

    public ArrayList<KhachHang> layDSKH() {
        return dskh;
    }

    public boolean xoaTheoMaKH(String maKH){
        for(KhachHang kh : dskh){
            if(kh.getMaKH().equalsIgnoreCase(maKH.trim()))
            {
                dskh.remove(kh);
                return true;
            }
        }
        return false;
    }
    
    public KhachHang timTheoMaKH(String maKH){
        for(KhachHang kh : dskh){
            if(kh.getMaKH().equalsIgnoreCase(maKH.trim()))
            {
                return kh;
            }
        }
        return null;
    }
    
    public int tinhTongSLTheoLoaiKH(String LoaiKH){
        int tongSL = 0;
        if(LoaiKH.equalsIgnoreCase("KH Viet Nam"))
        {
            for(KhachHang kh : dskh)
            {
                if(kh instanceof KHVietNam)
                {
                    KHVietNam khvn = (KHVietNam) kh;
                    tongSL += khvn.soLuong;
                }
            }
        }
        if(LoaiKH.equalsIgnoreCase("KH Nuoc Ngoai"))
        {
            for(KhachHang kh : dskh)
            {
                if(kh instanceof KHNuocNgoai)
                {
                    KHNuocNgoai khnn = (KHNuocNgoai) kh;
                    tongSL += khnn.soLuong;
                }
            }
        }
        return tongSL;
    }
    
    public double tinhTongTTTheoLoaiKH(String LoaiKH)
    {
        double tongTT = 0;
        if(LoaiKH.equalsIgnoreCase("KH Viet Nam"))
        {
            for(KhachHang kh : dskh)
            {
                if(kh instanceof KHVietNam)
                {
                    KHVietNam khvn = (KHVietNam) kh;
                    tongTT +=khvn.tinhThanhTien();
                }
            }
        }
        if(LoaiKH.equalsIgnoreCase("KH Nuoc Ngoai"))
        {
            for(KhachHang kh : dskh)
            {
                if(kh instanceof KHNuocNgoai)
                {
                    KHNuocNgoai khnn = (KHNuocNgoai) kh;
                    tongTT += khnn.tinhThanhTien();
                }
            }
        }
        return tongTT;
    }
    
    public ArrayList<KhachHang> layDSKHVN(){
        ArrayList<KhachHang> dsMoi = new ArrayList<>();
        for(KhachHang kh : dskh)
        {
            if(kh.getLoaiKH().equalsIgnoreCase("KH Viet Nam".trim()))
            {
                dsMoi.add(kh);
            }
        }
        return dsMoi;
    }
    
    public ArrayList<KhachHang> layDSKHNN(){
        ArrayList<KhachHang> dsMoi = new ArrayList<>();
        for(KhachHang kh : dskh)
        {
            if(kh.getLoaiKH().equalsIgnoreCase("KH Nuoc Ngoai".trim()))
            {
                dsMoi.add(kh);
            }
        }
        return dsMoi;
    }
    public List<KhachHang> inDSKH(){
        List<KhachHang> list = new ArrayList<>();
        for(KhachHang kh : dskh){
            list.add(kh);
        }
        return list;
    }
    
    public void create(){
        KhachHang tamKH = new KhachHang ();
    }
    
    public boolean createKHNN(KHNuocNgoai tamKH)
    {
        if(tamKH !=null){
            dskh.add(tamKH);
            return true;
        }
        return false;
    }
    
    public boolean createKHVN(KHVietNam tamKH)
    {
        if(tamKH !=null){
            dskh.add(tamKH);
            return true;
        }
        return false;
    }
    
    public void display(){
        for(KhachHang myKH : dskh){
            System.out.println(""+myKH.toString());
            System.out.println(""+myKH.tinhThanhTien());
        }
    }
}
