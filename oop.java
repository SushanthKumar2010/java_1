import java.util.Scanner;
class oop {
    int dob, month, year;
    String name;

    void input()
    {
        System.out.println("\nEnter your DOB: ");
        int dob = sc.nextInt();
        System.out.println("Enter the month you were born: ");
        int month = sc.nextInt();
        System.out.println("Enter the year you were born: ");
        int year = sc.nextInt();
        System.out.println("Enter your Name: ");
        String name = sc.nextLine();
    }

    void display()
    {
        System.out.println("\nDOB: "+dob);
        System.out.println("month: "+month);
        System.out.println("year: "+year);
        System.out.println("Name: "+name);
    }

    public static void main(String[] args) {
        {
            oop S1 = new oop(System.in);
            S1.input();
            S1.display();
        }
    }
}
