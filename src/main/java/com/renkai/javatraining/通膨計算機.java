package com.renkai.javatraining;

import java.util.Scanner;
public class 通膨計算機
{
    public static void main(String[] args)
	{
     java.util.Scanner sc = new java.util.Scanner(System.in);
     System.out.print("請輸入飲料名稱 =>");
     String 名稱 = sc.nextLine();
     System.out.print("請輸入舊價格 =>");
     int 舊價格 = sc.nextInt();
     System.out.print("請輸入新價格 =>");
     int 新價格 = sc.nextInt();
     int 價差 = 新價格 - 舊價格;
     double 漲幅百分比 = 價差 / (double)舊價格 * 100;
     System.out.print("價差 = " + 價差);
     System.out.print("元 漲幅百分比 = " + 漲幅百分比);
     System.out.println("%");














    }
}
