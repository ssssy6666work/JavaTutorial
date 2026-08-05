package com.renkai.javatraining;

import java.io.*;
public class A5
{
	public static void main(String A[])throws IOException
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("輸入初始值");
		int start=Integer.parseInt(br.readLine());
		System.out.print("輸入終止值");
		int stop=Integer.parseInt(br.readLine());
		int sum=0,i;

		for(i=start;i<=stop;i++)
		{
			System.out.print(i+" ");
			sum=sum+i;
		}
		System.out.println("結束時i="+i+" sum="+sum);
					}
}
