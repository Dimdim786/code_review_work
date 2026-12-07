public class Calculator {

    public int add(int a, int b){
        return a + b;
    }

    public int dif(int a, int b){
        return a - b;
    }

    public int div(int a, int b){
        if (b == 0) {
            throw new ArithmeticException("Division is not allowed");
        }

        return a / b;
    }

    public int times(int a, int b){
       return a * b;
    }

    public int solver(){
        int sum = add(1, 4);
        int dif = dif(sum, 8);
        int div = div(dif, sum);

        return times(div, dif);
    }
}
