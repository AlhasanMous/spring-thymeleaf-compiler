class Box<T extends Number> {
    private T value;

    public Box(T value) {
        this.value = value;
    }
}

class CollectionTest {
    private List<String> names = new ArrayList<>();
    private List<? extends Number> numbers;
    private int[] values = {1, 2, 3};
    private String[] items = new String[5];

    public void test() {
        int first = values[0];
        values[1] = 10;
    }
}