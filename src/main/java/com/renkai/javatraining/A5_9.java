package com.renkai.javatraining;

import java.io.*;
public class A5_9
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		int pc1,pc2,pc,n,i=1;
		do{                                    //do while迴圈
			pc1 =(int)(Math.random()*100+1);
			pc2 =(int)(Math.random()*100+1);
			pc=(pc1+pc2);
			System.out.print("第"+i+"題:"+pc1+"+"+pc2+"=");
			n = Integer.parseInt(br.readLine());
			if(n==pc)
				System.out.println("答對!");
			if(n!=pc)
				System.out.println("答錯答錯!");
			i=i+1;
		}while(n!=pc);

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
