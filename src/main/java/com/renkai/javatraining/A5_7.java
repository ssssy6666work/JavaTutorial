package com.renkai.javatraining;

import java.io.*;
public class A5_7
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		int pc =(int)(Math.random()*10+1);
		if(pc>=5)
		System.out.println("提示:數字大於等於5");
		if(pc<=5)
		System.out.println("提示:數字小於等於5");
		int n;

		/*
		do{                                    //do while迴圈
			System.out.print("輸入一個數:");
			n = Integer.parseInt(br.readLine());
			if(n==pc)
				System.out.println("答對!");
			if(n!=pc)
				System.out.println("答錯答錯!");
		}while(n!=pc);
		*/

		/*
		System.out.print("輸入一個數:");       //while迴圈
		n = Integer.parseInt(br.readLine());
		while(n!=pc){
			System.out.println("答錯答錯!");
			System.out.print("輸入一個數:");
			n = Integer.parseInt(br.readLine());
		}
		System.out.println("答對!");
		*/

		/*
		System.out.print("輸入一個數:");       //for迴圈
		n = Integer.parseInt(br.readLine());
		for(int i=1;i<10000;i++){
			if(n!=pc)
				System.out.println("答錯答錯!");
			if(n==pc){
				System.out.println("答對!");
				break;
			}
			System.out.print("輸入一個數:");
			n = Integer.parseInt(br.readLine());
		}
		*/

	}
}
