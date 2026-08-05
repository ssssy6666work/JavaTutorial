package com.renkai.javatraining;

public class 成績計算
{
    public static void main(String[] args)
	{
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print(" 輸入姓名 =>");
        String 姓名 = sc.nextLine();
        System.out.print(" 輸入國文成績 =>");
        int 國文 = sc.nextInt();
        System.out.print(" 輸入英文成績 =>");
        int 英文 = sc.nextInt();
        System.out.print(" 輸入數學成績 =>");
        int 數學 = sc.nextInt();
        double sum = 國文 + 英文 + 數學;
        System.out.print("sum = " + sum);














    }
}
