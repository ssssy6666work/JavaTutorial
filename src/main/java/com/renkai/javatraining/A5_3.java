package com.renkai.javatraining;

import java.io.*;
public class A5_3
{
    public static void main(String[] args)throws IOException
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.print("輸入初始值");
		int start=Integer.parseInt(br.readLine());
		System.out.print("輸入終止值");
		int stop=Integer.parseInt(br.readLine());
		int sum=0,i;
		int num=0;
		for(i=start;i<=stop;i++)
		{
			while(i%2==0|i%3==0)
			{
				System.out.print(i+" ");
				sum=sum+i;
				num=num+1;
				i=i+1;
			}
		}
		System.out.print("\n總個數:"+num+"\n總和:"+sum);
    }
}
