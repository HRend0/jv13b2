import java.util.Scanner;

public class Mainn {
    private static AttendanceManager manager = new AttendanceManager();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n************** MENU QUẢN LÝ ĐIỂM DANH **************");
            System.out.println("1. Thêm sinh viên");
            System.out.println("2. Sửa sinh viên");
            System.out.println("3. Xóa sinh viên");
            System.out.println("4. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudentMenu();
                    break;
                case "2":
                    updateStudentMenu();
                    break;
                case "3":
                    deleteStudentMenu();
                    break;
                case "4":
                    manager.display();
                    break;
                case "5":
                    System.out.println("Đã thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng nhập lại!");
            }
        }
    }

    private static void addStudentMenu() {
        System.out.println("Nhập id sinh viên : ");
        String dummyId = sc.nextLine();
        System.out.println("Nhập tên sinh viên:");
        String name = sc.nextLine();

        Student newStudent = new Student(name);
        manager.add(newStudent);
    }

    private static void updateStudentMenu() {
        if (manager.isEmpty()) {
            System.out.println("Danh sách trống, không thể sửa!");
            return;
        }

        manager.display();

        System.out.println("Nhập id sinh viên cần sửa:");
        int id = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Nhập tên mới sinh viên:");
        String newName = sc.nextLine();

        Student updatedStudent = new Student(newName);
        manager.update(id, updatedStudent);
    }

    private static void deleteStudentMenu() {
        if (manager.isEmpty()) {
            System.out.println("Danh sách trống, không thể xóa!");
            return;
        }

        manager.display();

        System.out.println("Nhập id sinh viên cần xóa:");
        int id = Integer.parseInt(sc.nextLine().trim());
        manager.delete(id);
    }
}