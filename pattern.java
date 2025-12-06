import java.util.Scanner;
class pattern {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n1. Hey Java!");
        System.out.println("2. HELLO WORLD");
        System.out.println("Enter your choice:");
        
        int n = sc.nextInt();

        switch(n)
        {
            case 1 : System.out.println("Hey Java");break;

            case 2 : System.out.println("HELLO WORLD");break;

            default : System.out.println("Invalid choice");
        }
    }
}
