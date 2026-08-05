package com.renkai.javatraining;

public class A5_1
{
    public static void main(String[] args)
	{
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("請輸入上班時間(時):");
        int start = sc.nextInt();
		int stop;
		while (start < 0)
        {
            System.out.print("上班時間不可小於 0，請重新輸入(時):");
            start = sc.nextInt();
        }
		do
        {
			System.out.print("請輸入下班時間(時):");
			stop = sc.nextInt();
		}while(stop<0 || start>=stop);

		System.out.print("請輸入時薪(元):");
        int sal = sc.nextInt();
        int time = stop-start;
        int sum=0;
        for(int i=start;i<stop;i++)
        {
        sum=sum+sal;
        System.out.println(i+"時"+" 今日累計工資:"+sum);
        start=start+1;
        }
        System.out.print("今日累計工資:" + sum+" 工時:"+time);







    }
}
