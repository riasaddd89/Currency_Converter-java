import java.util.Scanner;

public class kuch_bhi {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("naam likh apna : ^_^ ");
            String str = sc.nextLine();
            System.out.println("tera naam " + str + " he na ");

            System.out.print(" 'yes' likho: ");
            String choice = sc.nextLine();

            // ✅ Use 'choice' instead of undefined 'from'
            if (choice.equalsIgnoreCase("yes &&")) {

//                        System.out.println("Program exit ho gaya!");
                System.out.println("tu bca kar rah he ");
                break;
            }
        }
    }
}
