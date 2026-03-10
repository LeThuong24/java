/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package QLBENHNHAN_GUI;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class DSBENHNHAN {
    Hashtable<String, BENHNHAN> Danhsach;
    BufferedReader br;

    public Hashtable<String, BENHNHAN> getDanhsach() {
        return Danhsach;
    }

    public void setDanhsach(Hashtable<String, BENHNHAN> Danhsach) {
        this.Danhsach = Danhsach;
    }

    public DSBENHNHAN() {
        Danhsach = new Hashtable<String, BENHNHAN>();
    }
    
    public void GhiFile() throws IOException {
        FileWriter fw = null;
        
        try {
            fw = new FileWriter("D:/JAVAOOP/Doancanhan/QLbenhnhangui/DSBENHNHAN.txt");
            String str = "";
            for(BENHNHAN vbn: this.Danhsach.values()) {
                str += vbn.toString();
            } 
            fw.write(str);
            fw.close(); 
        } catch (IOException e) {
        }
    }
    
    public void DocFile() {
        try {
            Danhsach.clear();
            Scanner scr = new Scanner(new FileReader("D:/JAVAOOP/Doancanhan/QLbenhnhangui/DSBENHNHAN.txt"));
            String mabn = null, hoten = null, mabh = null;
            Date nnv = null;
            boolean phongtyc = false;
            char lbn = ' ';
            boolean flag = false;
            
            while (scr.hasNextLine()) {
                String thongtin = scr.nextLine();
                
                if(thongtin.equals("@") && flag==true) {
                    BENHNHAN benhnhan = null;
                    if(lbn == 'y')
                        benhnhan = new BENHNHANBAOHIEMYTE(lbn, mabn, hoten, nnv, mabh, phongtyc);
                    else
                        benhnhan = new BENHNHANBAOHIEMXAHOI(lbn, mabn, hoten, nnv, mabh, phongtyc);
                    Danhsach.put(benhnhan.getMABN(), benhnhan);
                    flag=false;
                }
                
                if (thongtin.equals("@") && flag == false) {
                    flag = true;
                }
                else {
                    int vitri = thongtin.indexOf(":");
                    String thuoctinh = thongtin.substring(0, vitri);
                    String value = thongtin.substring(vitri + 2, thongtin.length());      

                    switch(thuoctinh) {
                        case "Mabenhnhan":
                        {
                            mabn = value;
                            break;
                        }
                        case "Hoten":
                        {
                            hoten = value;
                            break;
                        }
                        case "Ngaynhapvien":
                        {
                            SimpleDateFormat d=new SimpleDateFormat("dd/MM/yyyy");
                            nnv = d.parse(value);  
                            break;
                        }
                        case "Phongtheoyeucau":
                        {
                            phongtyc = Boolean.parseBoolean(value);
                            break;
                        }
                        case "Loaibaohiem":
                        {
                            lbn = value.charAt(0);
                            break;
                        }
                        case "Mabaohiem":
                        {
                            mabh = value;
                            break;
                        }
                    }  
                }
            }
            BENHNHAN benhnhan=null;
            if(lbn == 'y')
                benhnhan = new BENHNHANBAOHIEMYTE(lbn, mabn, hoten, nnv, mabh, phongtyc);
            else
                benhnhan = new BENHNHANBAOHIEMXAHOI(lbn, mabn, hoten, nnv, mabh, phongtyc);
            Danhsach.put(benhnhan.getMABN(), benhnhan);
            
            scr.close();                           
        } catch (Exception e) {
        }       
    }
    
    public void NhapGUI(BENHNHAN benhnhan) {
        Danhsach.put(benhnhan.getMABN(), benhnhan);
    }
    
    public void SuaGUI(BENHNHAN benhnhan) {
        Danhsach.replace(benhnhan.getMABN(), benhnhan);
    }
    
    public BENHNHAN Tim(String mabn) {
        for (BENHNHAN bn : this.Danhsach.values()) {
            if (bn.getMABN().equalsIgnoreCase(mabn.trim())) {
                return bn;
            }
        }
        return null;
    }
    
    
    public void Xoa(String mabn) {
        this.Danhsach.remove(mabn);
    }
    
    public void TongtienTL() {
        double TongYT = 0, TongXH = 0, Tong = 0;
        
        for (BENHNHAN vbn: this.Danhsach.values()) {
            if (vbn instanceof BENHNHANBAOHIEMYTE)
                TongYT += vbn.TinhhoadonVP();
            else 
                TongXH += vbn.TinhhoadonVP();
        }
        
        Tong = TongYT + TongXH;
    }
}
