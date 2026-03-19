package rco.presentation;

import rco.business.CourseBusiness;
import java.util.Scanner;

public class CourseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseBusiness cb = CourseBusiness.getInstance();

        while (true) {
            try {
                System.out.println("-----Quan Ly Khoa Hoc------");
                System.out.println("1. Hien thi danh sach toan bo khoa hoc");
                System.out.println("2. Them moi khoa hoc");
                System.out.println("3. Cap nhat thong tin khoa hoc theo ma");
                System.out.println("4. Xoa khoa hoc theo ma");
                System.out.println("5. Tim kiem khoa hoc theo ten giang vien");
                System.out.println("6. Loc khoa hoc dang mo");
                System.out.println("7. Sap xep khoa hoc theo hoc phi giam dan");
                System.out.println("8. Thoat");
                System.out.print("Lua chon cua ban: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        cb.displayAll();
                        break;

                    case 2:
                        do {
                            cb.addCourse(sc);
                            System.out.print("Tiep tuc (Y/N): ");
                        } while (sc.nextLine().equalsIgnoreCase("Y"));
                        break;

                    case 3:
                        System.out.print("Nhap ma khoa hoc can cap nhat: ");
                        cb.updateCourse(sc.nextLine(), sc);
                        break;

                    case 4:
                        System.out.print("Nhap ma khoa hoc can xoa: ");
                        cb.deleteCourse(sc.nextLine());
                        break;

                    case 5:
                        System.out.print("Nhap ten giang vien can tim: ");
                        cb.searchByInstructor(sc.nextLine());
                        break;

                    case 6:
                        System.out.println("Danh sach khoa hoc dang mo:");
                        cb.filterActiveCourses();
                        break;

                    case 7:
                        cb.sortByFeeDesc();
                        System.out.println("Da sap xep xong!");
                        break;

                    case 8:
                        System.out.println("Thoat chuong trinh!");
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (Exception e) {
                System.out.println("Loi! Vui long nhap lai!");
            }
        }
    }
}