//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {200000, 500000, 100000, 250000, 300000};
        float[] outputArray1 = {0, 0, 0, 0};
        int sum = 0;
        int max = 0;
        int min = 2_000_000;

        for (int element : inputArray1) {
            sum = sum + element;
            outputArray1[0] = sum;
            if (element > max) {
                max = element;
                outputArray1[1] = max;
            }
            if (element <= min) {
                min = element;
                outputArray1[2] = min;
            }
            float average = (float) sum / inputArray1.length;
            outputArray1[3] = average;
        }
        System.out.println("inputArray1");
        for (int i = 0; i < inputArray1.length; i++) {
            System.out.print(inputArray1[i]);
            if (i < inputArray1.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println("outputArray1");
        for (int i = 0; i < outputArray1.length; i++) {
            System.out.print(outputArray1[i]);
            if (i < outputArray1.length - 1) {
                System.out.print(" , ");
            }
        }


        int[] inputArray2 = {20000, 50000, 10000, 25000, 30000};
        float[] outputArray2 = new float[5];
        int a = 0;
        for (int payment : inputArray2) {
            float tax = (float) (payment * 13) / 100;
            outputArray2[a] = tax;
            a++;

        }
        System.out.println();
        System.out.println("inputArray2");
        for (int i = 0; i < inputArray2.length; i++) {
            System.out.print(inputArray2[i]);
            if (i < inputArray2.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println("outputArray2");
        for (int i = 0; i < outputArray2.length; i++) {
            System.out.print(outputArray2[i]);
            if (i < outputArray2.length - 1) {
                System.out.print(" , ");
            }
        }
        int[] inputArray3 = {10000, 3000, 5000, 8000, 7000};
        boolean[] outputArray3 = new boolean[5];
        int b = 0;
        for (int bonus : inputArray3) {
            outputArray3[b] = bonus > 5000;
            b++;
        }
        System.out.println();
        System.out.println("inputArray3");
        for (int i = 0; i < inputArray3.length; i++) {
            System.out.print(inputArray3[i]);
            if (i < inputArray3.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println("outputArray3");
        for (int i = 0; i < outputArray3.length; i++) {
            System.out.print(outputArray3[i]);
            if (i < outputArray3.length - 1) {
                System.out.print(" , ");
            }
        }
        int[] inputArray4 = {1, 2, -4, 9, 10};
        boolean[] outputArray4 = new boolean[1];
        for (int ballance : inputArray4) {
            if (ballance < 0) {
                outputArray4[0] = false;
                break;
            } else {
                outputArray4[0] = true;
            }
        }
        System.out.println();
        System.out.println("inputArray4");
        for (int i = 0; i < inputArray4.length; i++) {
            System.out.print(inputArray4[i]);
            if (i < inputArray4.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println("outputArray4");

        System.out.print(outputArray4[0]);


        int[] inputArray5 = {10,-20, 1, -2, 5};
        int[] outputArray5 = new int[1];
        int c = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                c++;
                outputArray5[0] = c;
            }
        }
        System.out.println();
        System.out.println("inputArray5");
        for (int i = 0; i < inputArray5.length; i++) {
            System.out.print(inputArray5[i]);
            if (i < inputArray5.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.println();
        System.out.println("outputArray5");
        System.out.print(outputArray5[0]);

    }
}
