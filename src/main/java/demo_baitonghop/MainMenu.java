package demo_baitonghop;

import java.util.Scanner;

public class MainMenu {
    private static PatientManager patientManager = new PatientManager();

    public static void main(String[] args) {
        displayMenu();
    }

    private static void displayMenu() {
        while (true) {
            System.out.println("-------------  MENU  ---------------");
            System.out.println("1. Thêm bệnh nhân (Create)");
            System.out.println("2. Xóa bệnh nhân (Delete)");
            System.out.println("3. Cập nhật thông tin bệnh nhân (Update)");
            System.out.println("4. Tìm kiếm bệnh nhân (Search)");
            System.out.println("5. Hiển thị danh sách bệnh nhân (Display)");
            System.out.println("6. Kết thúc chương trình");
            handleMenuSelection();
        }
    }

    private static void handleMenuSelection() {
        int choose;
        Scanner sc = new Scanner(System.in);
        System.out.println("Hãy chọn chức năng: ");
        choose = Integer.parseInt(sc.nextLine());
        switch (choose) {
            case 1:
                Patient patient = new Patient();
                System.out.println("Nhập mã bệnh nhân: ");
                patient.setId(Integer.parseInt(sc.nextLine()));
                System.out.println("Nhập tên bệnh nhân: ");
                patient.setFullName(sc.nextLine());
                System.out.println("Nhập giới tính: ");
                patient.setGender(sc.nextLine());
                System.out.println("Nhập tuổi: ");
                patient.setAge(Integer.parseInt(sc.nextLine()));
                System.out.println("Nhập bệnh lý: ");
                patient.setPathology(sc.nextLine());

                if(patientManager.addPatient(patient)){
                    System.out.println("Đã thêm bệnh nhân "+patient.getFullName()+" vào danh sách!");
                }else{
                    System.out.println("Không thêm được bệnh nhân "+patient.getFullName()+" vào danh sách!");
                }
                break;
            case 2:
                System.out.println("Nhập vào mã bệnh nhân cần xoá: ");
                int idDelete = Integer.parseInt(sc.nextLine());
                if(patientManager.getPatientById(idDelete)==null){
                    System.out.println("Mã bệnh nhân không tồn tại");
                    return;
                }
                if(patientManager.removePatient(idDelete)){
                    System.out.println("Đã xoá thông tin bệnh nhân có mã: "+idDelete);
                }else{
                    System.out.println("Không xoá được thông tin bệnh nhân có mã: "+idDelete);
                }
                break;
            case 3:
                System.out.println("Nhập mã bệnh nhân cần cập nhật: ");
                int idUpdate = Integer.parseInt(sc.nextLine());
                if(patientManager.getPatientById(idUpdate)==null){
                    System.out.println("Mã bệnh nhân không tồn tại");
                }

                System.out.println("Nhập tên bệnh nhân cập nhật: ");
                Patient pUpdate = new Patient();
                pUpdate.setId(idUpdate);
                pUpdate.setFullName(sc.nextLine());
                System.out.println("Nhập tuổi bệnh nhân cập nhật: ");
                pUpdate.setAge(Integer.parseInt(sc.nextLine()));
                System.out.println("Nhập bệnh lý bệnh nhân cập nhật: ");
                pUpdate.setPathology(sc.nextLine());

                if(patientManager.updatePatient(idUpdate,pUpdate)){
                    System.out.println("Đã cập nhật thông tin bệnh nhân có mã: "+idUpdate);
                }else{
                    System.out.println("Không cập nhật được thông tin cho bệnh nhân có mã: "+idUpdate);
                }
                break;
            case 4:
                System.out.println("Nhập tên bệnh nhân cần tìm kiếm: ");
                String name = sc.nextLine();
                patientManager.searchPatientByName(name);
                break;
            case 5:
                patientManager.displayPatients();
                break;
            case 6:
                System.exit(0);
        }
    }
}
