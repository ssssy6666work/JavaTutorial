package com.renkai.javatraining;

public class 價差計算機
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
   int 飲料價差 = 新價格 - 舊價格;

   double 飲料漲幅 = 飲料價差 / (double)舊價格;
   double 飲料漲幅百分比 = 飲料漲幅 * 100;
   System.out.print("飲料價差= "+飲料價差);
   System.out.print("元 飲料漲幅百分比= "+飲料漲幅百分比);
   System.out.println("%");


   System.out.print("請輸入舊薪資 =>");
   int 舊薪資 = sc.nextInt();

   System.out.print("請輸入新薪資 =>");
   int 新薪資 = sc.nextInt();
   int 薪資價差 = 新薪資 - 舊薪資;
   double 薪資漲幅 = 薪資價差 / (double)舊薪資;
   double 薪資漲幅百分比 = 薪資漲幅 * 100;
   System.out.print("薪資價差= " + 薪資價差);
   System.out.println("元 薪資漲幅百分比= " + 薪資漲幅百分比+"%");
   if (薪資漲幅百分比 >= 飲料漲幅百分比) {
       System.out.println("可以買");
   }
   else {
       System.out.println("沒錢，不可以");
   }












    }
}
