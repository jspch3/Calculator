package Task1;

import java.util.Scanner;

class Calculation{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        
        do {
            System.out.println("Enter 1st number: ");
            int a=sc.nextInt();
            System.out.println("Enter 2nd number:");
            int b=sc.nextInt();
            char op=sc.next().charAt(0);
            switch(op){
                case '+':{
                    add(a, b);
                    break;
                }
                case '-':{
                    sub(a, b);
                    break;
                }
                case '*':{
                    mul(a, b);
                    break;
                }
                case '/':{
                    div(a, b);
                    break;
                }
                default:{
                    System.out.println("Invalid operator...");
                }
            }
            System.out.println("Enter 0 to exit");
            n=sc.nextInt();
            
        } while (n!=0);
    }
    public static void add(int a,int b){
        System.out.println(a+b);
    }
    public static void sub(int a,int b){
        System.out.println(a-b);
    }
    public static void mul(int a,int b){
        System.out.println(a*b);
    }
    public static void div(int a,int b){
        if(b==0){
            System.out.println(0);
            return;
        }
        System.out.println(a/b);
    }
}