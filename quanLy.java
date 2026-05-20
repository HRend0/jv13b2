public interface quanLy<T> {
    void add(T item);
    void update(int id, T item); // Dùng ID số nguyên chung cho tất cả
    void delete(int id);
    void display();
}