package rco.business;

import rco.entity.Course;
import java.util.*;
import java.util.stream.Collectors;

public class CourseBusiness {
    private static CourseBusiness instance;
    private List<Course> list = new ArrayList<>();

    private CourseBusiness() {}

    public static CourseBusiness getInstance() {
        if (instance == null) instance = new CourseBusiness();
        return instance;
    }

    public void displayAll() {
        list.forEach(c -> c.displayData());
    }

    public void addCourse(Scanner sc) {
        Course c = new Course();
        c.inputData(sc);

        boolean exists = list.stream()
                .anyMatch(x -> x.getCourseId().equals(c.getCourseId()));

        if (exists) {
            System.out.println("Ma bi trung!");
            return;
        }
        list.add(c);
    }

    public void updateCourse(String id, Scanner sc) {
        Optional<Course> opt = list.stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst();

        if (!opt.isPresent()) {
            System.out.println("Ma khong ton tai");
            return;
        }

        Course c = opt.get();

        System.out.print("Nhap ten moi (bo qua neu rong): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) c.setCourseName(name);

        try {
            System.out.print("Tin chi moi: ");
            String tmp = sc.nextLine();
            if (!tmp.isEmpty()) c.setCredit(Integer.parseInt(tmp));
        } catch (Exception e) {}

        try {
            System.out.print("Hoc phi moi: ");
            String tmp = sc.nextLine();
            if (!tmp.isEmpty()) c.setTuitionFee(Double.parseDouble(tmp));
        } catch (Exception e) {}

        System.out.print("Giang vien moi: ");
        String ins = sc.nextLine();
        if (!ins.isEmpty()) c.setInstructor(ins);

        System.out.print("Trang thai (true/false): ");
        String st = sc.nextLine();
        if (!st.isEmpty()) c.setStatus(Boolean.parseBoolean(st));
    }

    public void deleteCourse(String id) {
        boolean removed = list.removeIf(c -> c.getCourseId().equals(id));
        if (!removed) System.out.println("Ma khong ton tai");
    }

    public void searchByInstructor(String key) {
        list.stream()
                .filter(c -> c.getInstructor().toLowerCase().contains(key.toLowerCase()))
                .forEach(c -> c.displayData());
    }

    public void sortByFeeDesc() {
        list.sort((a, b) -> Double.compare(b.getTuitionFee(), a.getTuitionFee()));
    }

    public void filterActiveCourses() {
        list.stream()
                .filter(Course::isStatus)
                .forEach(c -> c.displayData());
    }
}