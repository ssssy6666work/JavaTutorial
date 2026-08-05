package com.renkai.javatraining;

import java.io.*;
public class A5_5
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.print("姓名:");
		String name = br.readLine();
		System.out.print("國文:");
		String s1 = br.readLine();
		System.out.print("英文:");
		String s2 = br.readLine();
		System.out.print("數學:");
		String s3 = br.readLine();
		/*System.out.println("姓名:" + name);
		System.out.println("國文:" + s1);
		System.out.println("英文:" + s2);
		System.out.println("數學:" + s3);*/
		int n1 = Integer.parseInt(s1);
		int n2 = Integer.parseInt(s2);
		int n3 = Integer.parseInt(s3);
		int sum = n1 + n2 + n3;
		double avg = sum / 3.0;
		System.out.println("總分:" + sum);
		System.out.println("平均:" + avg);
		System.out.println((avg>60)?"結果:及格":"結果:不及格");  //60分及格
		int avg1=(int)(avg/10);   // 80.5/10=8.05  int=8->B
		switch(avg1)
		{
			case 10:
				System.out.println("A");
				break;
			case 9:
				System.out.println("A");
				break;
			case 8:
				System.out.println("B");
				break;
			case 7:
				System.out.println("C");
				break;
			case 6:
				System.out.println("D");
				break;
			default:
				if (avg>100)
					System.out.println("數值大於100");
				else if(avg<0)
						System.out.println("數值小於0");
					else
						System.out.println("E");
		}

		/*if(avg<=100&&avg>=90)
			System.out.println("評級:A");
		if(avg<90&&avg>=80)
			System.out.println("評級:B");
		if(avg<80&&avg>=70)
			System.out.println("評級:C");
		if(avg<70&&avg>=60)
			System.out.println("評級:D");
		if(avg<60)
			System.out.println("評級:E");*/

		/*if(avg<=100&&avg>=90)
			System.out.println("評級:A");
		else if(avg>=80)
				System.out.println("評級:B");
			 else if(avg>=70)
				System.out.println("評級:C");
				else if(avg>=60)
					System.out.println("評級:D");
					else
						System.out.println("評級:E");*/

		//System.out.println((avg<=100&&avg>=90)?"評級:A":(avg>=80)?"評級:B":(avg>=70)?"評級:C":(avg>=60)?"評級:D":"評級:E");

		}
}
