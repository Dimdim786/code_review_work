public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int dif(int a, int b) {
        return a - b;
    }

    public int div(int a, int b) {
        return a / b;
    }

    public int times(int a, int b) {
        return a * b;
    }

    public int solver() {
        return add(div(dif(20, 8), 3), times(5, 2));
        return dif(times(add(10, 6), 3), div(8, 2));
    }
}