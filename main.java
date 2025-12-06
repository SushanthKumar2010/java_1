import java.util.Scanner;
class java
{
    public static void main (String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter your name:");
        String n = sc.nextLine();
        System.out.println("\nHello! \n"+n+" here!");
    }
}