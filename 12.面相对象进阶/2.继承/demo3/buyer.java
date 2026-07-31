public class buyer extends adminStaff {
    buyer() {
    }

    buyer(int id, String name) {
        super(id, name);
    }

    void work() {
        System.out.println("买家在工作");
    }
}
