package com.renkai.javatraining;

public class BMI計算
{
    public static void main(String[] args)
	{
      java.util.Scanner sc = new java.util.Scanner(System.in);
      System.out.print("輸入你的身高(m) =>");
      double h = sc.nextDouble();
      System.out.print("輸入你的體重(kg) =>");
      double w = sc.nextDouble();
      double h1 = h * h;
      double bmi = w / h1;
      System.out.print("BMI = " + bmi);
      if (bmi < 18.5) {
          System.out.println("體重過輕");
      }
      else if (bmi >= 18.5 && bmi < 24) {
          System.out.println("體重適中");
      }
      else if (bmi >= 24) {
          System.out.println("體重過重");
      }












    }
}
