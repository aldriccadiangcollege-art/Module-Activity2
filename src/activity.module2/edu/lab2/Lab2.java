
class RecordBox<T> {
    private T item;
    public void set(T item) { this.item = item; }
    public T get() { return item; }
}

public class Lab2 {

    public static void main(String[] args) {
        // Testing RecordBox
        RecordBox<String> box = new RecordBox<>();
        box.set("Resident Records");
        System.out.println("Box contains: " + box.get());
    }
}