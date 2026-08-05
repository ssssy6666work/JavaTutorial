package com.renkai.javatraining;

//import java.io.*;
public class A5_2
{
    public static void main(String[] args)throws java.io.IOException
	{
        java.io.BufferedReader br = new java.io.BufferedReader(new java.io.InputStreamReader(System.in));
        System.out.print("請輸入上班時間(時):");
        int start = Integer.parseInt(br.readLine());
		while(start <0)
		{
			System.out.print("請輸入上班時間(時):");
			start=Integer.parseInt(br.readLine());    //忘
		}
		int stop;
		do
        {
			System.out.print("請輸入下班時間(時):");
			stop = Integer.parseInt(br.readLine());
		}while(stop<0 || start>=stop);

		System.out.print("請輸入時薪(元):");
        int sal = Integer.parseInt(br.readLine());
        int time = stop-start;
        int sum=0;
        for(int i=start;i<stop;i++)
        {
        sum=sum+sal;
        System.out.println(i+"時"+" 累計工資:"+sum);
        start=start+1;
        }
        System.out.print("今日累計工資:" + sum+" 工時:"+time);







    }
}
