class OperatorTest {
    public void execute() {
        int a = 10;
        int b = 5;

        int sum = a + b * 2;
        boolean x = a > b && b != 0;
        boolean y = a == 10 || b == 20;

        a += 5;
        a <<= 1;

        int z = a > b ? a : b;

        a++;
        --b;

        int c = (int) 10.5;

        boolean result = "hello" instanceof String;
    }
}