package Java;

public class Java6 {
    public static void main(String[] args) {



        int [] number = {10,20,30,40};

        int max = number[0];

        for(int a = 1; a< number.length;  a++) {
            if(number[a] >max) {
                max = number[a];
            }
        }

        System.out.println(max);
    }
}
