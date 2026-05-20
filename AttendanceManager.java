import java.util.ArrayList;

public class AttendanceManager implements quanLy<Student> {
    private ArrayList<Student> studentList;

    public AttendanceManager() {
        this.studentList = new ArrayList<>();
    }

    @Override
    public void add(Student item) {
        studentList.add(item);
        System.out.println("Sinh viên đã được thêm thành công.");
    }

    @Override
    public void update(int id, Student item) {
        for (Student s : studentList) {
            if (s.getId() == id) {
                s.setName(item.getName());
                System.out.println("Sinh viên đã được sửa thành công.");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên có ID này.");
    }

    @Override
    public void delete(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                studentList.remove(i);
                System.out.println("Đã xóa thành công sinh viên !");
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên có ID này.");
    }

    @Override
    public void display() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sách điểm danh trống.");
            return;
        }

        int count = 1;
        for (Student s : studentList) {
            System.out.println(count + ". " + s);
            count++;
        }
    }

    public boolean isEmpty() {
        return studentList.isEmpty();
    }
}