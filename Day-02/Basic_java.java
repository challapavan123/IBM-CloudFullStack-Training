/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		int a = 5, b = 2; 
		System.out.println(a * b + a % b);
		
	  	int x=10;
		x+=5;
		x--;
		System.out.println(x);
		
		boolean result = (7 > 3) && (10 == 5 + 4); 
		System.out.println(result);
		
    	Scanner sc = new Scanner(System.in); 
		System.out.print("Enter your name: ");
		String name = sc.nextLine();
		System.out.print("Enter your age: ");
		int age = sc.nextInt();
		System.out.print("Enter your GPA: "); 
		double gpa = sc.nextDouble(); 
		System.out.println("Welcome, " + name + "!");
		System.out.println("Age: " + age + ", GPA: " + gpa);
		sc.close();

        int day=sc.nextInt();
        switch (day) {
        case 1: System.out.println("Monday"); break;
        case 2: System.out.println("Tuesday"); break;
        case 3: System.out.println("Wednesday"); break;
        case 4: System.out.println("Thursday"); break; 
        default: System.out.println("Weekend"); 
            
        }
        
        // Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++ ){
            int num=arr[i];
            if(num<min){
                min=num;
            }
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++ ){
            int m=arr[i];
            if(m>max){
                max=m;
            }
        }
        System.out.println("Sum :"+sum);
        System.out.println("Min Value :"+min);
        System.out.println("Max Value :"+max);
        System.out.println("Average :"+ sum/n);
    }
}
	}
}