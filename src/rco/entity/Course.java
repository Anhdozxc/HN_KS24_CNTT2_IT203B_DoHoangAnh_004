package rco.entity;

import java.util.Scanner;

public class Course {
    private String courseId;
    private String courseName;
    private int credit;
    private double tuitionFee;
    private String instructor;
    private boolean status;

    public Course() {
    }

    public Course(String courseId, String courseName, int credit, double tuitionFee, String instructor, boolean status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credit = credit;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.status = status;
    }

    // getter setter
    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    public int getCredit() { return credit; }
    public double getTuitionFee() { return tuitionFee; }
    public String getInstructor() { return instructor; }
    public boolean isStatus() { return status; }

    public void setCourseName(String courseName) { this.courseName = courseName; }
    public void setCredit(int credit) { this.credit = credit; }
    public void setTuitionFee(double tuitionFee) { this.tuitionFee = tuitionFee; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public void setStatus(boolean status) { this.status = status; }

    // nhập dữ liệu
    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhap ma khoa hoc (COxxx): ");
            courseId = sc.nextLine();
            if (courseId.matches("CO\\d{3}")) break;
            System.out.println("Sai dinh dang!");
        }

        while (true) {
            System.out.print("Nhap ten khoa hoc: ");
            courseName = sc.nextLine();
            if (courseName.length() >= 5) break;
            System.out.println("Ten >= 5 ky tu!");
        }

        while (true) {
            try {
                System.out.print("Nhap tin chi: ");
                credit = Integer.parseInt(sc.nextLine());
                if (credit > 0 && credit < 10) break;
            } catch (Exception e) {}
            System.out.println("Tin chi 1-9!");
        }

        while (true) {
            try {
                System.out.print("Nhap hoc phi: ");
                tuitionFee = Double.parseDouble(sc.nextLine());
                if (tuitionFee > 0) break;
            } catch (Exception e) {}
            System.out.println("Hoc phi > 0!");
        }

        while (true) {
            System.out.print("Nhap giang vien: ");
            instructor = sc.nextLine();
            if (!instructor.isEmpty()) break;
        }

        System.out.print("Trang thai (true/false): ");
        status = Boolean.parseBoolean(sc.nextLine());
    }

    public void displayData() {
        System.out.printf("%-6s %-15s %-5d %-10.0f %-15s %-5s\n",
                courseId, courseName, credit, tuitionFee, instructor, status ? "Mo" : "Dong");
    }
}