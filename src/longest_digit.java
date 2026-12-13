import java.util.Scanner;
public class longest_digit{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        int largest_number=n%10;
        while(n>0){
           int r=n%10;
            if(r>largest_number){
                largest_number=r;
            }
            n=n/10;
        }
        System.out.println("Largest number is:"+largest_number);
        sc.close();
    }
}