/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BUS;

import java.util.List;
import model.DocGiaModel;

/**
 *
 * @author PC
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        DocGiaBUS bus = new DocGiaBUS();
        List<DocGiaModel> list = bus.getAllDocGia();
        System.out.println("Hello world!");
        System.out.println("Số lượng độc giả: " + list.size());
        for (DocGiaModel dg : list) {
            System.out.println(dg.getMaDocGia() + " - " + dg.getHoTen());
        }

    }
}
