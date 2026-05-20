public class Student {
    private static int idCounter = 1;
    private int id;
    private String name;

    public Student(String name) {
        this.id = idCounter++;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "ID : " + id + " , Tên sinh viên: " + name;
    }
}