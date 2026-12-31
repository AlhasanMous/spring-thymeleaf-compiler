class ControlFlowTest {
    public void execute() {
        int x = 10;

        if (x > 5) {
            x++;
        } else {
            x--;
        }

        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                continue;
            }
        }
        String[] names = {"Ali", "Ahmad", "Omar"};
        for (String name : names) {
            print(name);
        }

        while (x > 0) {
            x--;
        }

        do {
            x++;
            if (x > 10) {
                break;
            }
        } while (x < 20);
    }
}