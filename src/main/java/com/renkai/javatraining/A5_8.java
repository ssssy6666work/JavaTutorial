package com.renkai.javatraining;

import java.io.*;
public class A5_8
{
	public static void main(String A[]) throws IOException
	{
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		System.out.print("輸入算術運算子:");
		String oper=br.readLine();
		System.out.print("輸入n1:");
		double n1=Integer.parseInt(br.readLine());
		System.out.print("輸入n2:");
		double n2=Integer.parseInt(br.readLine());
		switch(oper)
		{
			case "+":
				System.out.println(n1+"+"+n2+"="+(n1+n2));
				break;
			case "-":
				System.out.println(n1+"-"+n2+"="+(n1-n2));
				break;
			case "*":
				System.out.println(n1+"*"+n2+"="+(n1*n2));
				break;
			case "/":
				System.out.println(n1+"/"+n2+"="+(n1/n2));
				break;
			default:
				System.out.println("無");
		}
	}
}
