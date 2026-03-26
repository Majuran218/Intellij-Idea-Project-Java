package Java;

public class Java7 {

    public static void main(String[] args) {

        String originalstr = "hello";
        String reversestr = "";


        for(int a=0; a<originalstr.length(); a++){
            reversestr = originalstr.charAt(a) + reversestr;
        }

        System.out.println("reverse string"+ reversestr);
    }
}
