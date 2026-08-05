package com.renkai.javatraining;

import java.io.*;
public class A5_6
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.print("輸入組數:");
		String n = br.readLine();
		int n1=Integer.parseInt(n);
		String min,max;
		int min1,max1;
		for(int i=1;i<=n1;i++)
		{
			System.out.print("輸入min:");
			min = br.readLine();
			min1=Integer.parseInt(min);
			System.out.print("輸入max:");
			max = br.readLine();
			max1=Integer.parseInt(max);
			System.out.println("第"+i+"組"+"="+(int)(Math.random()*(max1-min1)+min1));
		}
	}
}
