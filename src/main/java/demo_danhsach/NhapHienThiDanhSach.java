package demo_danhsach;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class NhapHienThiDanhSach {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();

        names.add("Cường");
        names.add("Ngọc");
        names.add("Lan");
        names.add("Oanh");
        names.add("Tiến");
        names.add("Đức");
        names.add("Ngọc");
        names.add("Cường");

        System.out.println("Danh sách tên: ");
        System.out.println("Vòng lặp cổ điểm: ");
        for(int i=0;i<names.size();i++){
            System.out.println(names.get(i));
        }

        System.out.println("Vòng lặp for-each: ");
        for(String name : names){
            System.out.println(name);
        }

        System.out.println("\nSử dụng iterator");
        Iterator<String> it = names.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        System.out.println("Sử dụng ListIterator: ");
        ListIterator<String> lit = names.listIterator();
        while(lit.hasNext()){
            System.out.println(lit.next());
        }
    }
}
