package Password_Generator;
import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        Random rand= new Random();
        String upper= "QWERTYUIOPLKJHGFDSAZXCVBNM";
        String lower= "qwertyuioplkjhgfdsazxcvbnm";
        String num= "1234567890";
        String chars="!@#$%^&*()_-<>?";
        String all= upper+lower+num+chars;
        System.out.println("Enter password length:");
        int len=sc.nextInt();
        StringBuilder pw=new StringBuilder();
        for (int i=0;i<len;i++){
            int index= rand.nextInt(all.length());
            pw.append(all.charAt(index));

        }
    System.out.println("Generated Password is:"+pw);


        sc.close();
    }

}
