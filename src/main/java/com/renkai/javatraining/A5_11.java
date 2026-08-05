package com.renkai.javatraining;

import java.io.*;
public class A5_11
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		int pc1,pc2,pc=1,n,i=1,level=1;
		do{                                    //do while迴圈
			pc1 =(int)(Math.random()*10+1);
			pc2 =(int)(Math.random()*10+1);

			switch(level)
			{
				case 1:
				pc=(pc1+pc2);
				System.out.print("第"+i+"題:"+pc1+"+"+pc2+"=");
				n = Integer.parseInt(br.readLine());
				if(n==pc){
					System.out.println("答對!");
					level=level+1;}
				if(n!=pc)
					System.out.println("答錯答錯!");
				break;
				case 2:
				pc=(pc1-pc2);
				System.out.print("第"+i+"題:"+pc1+"-"+pc2+"=");
				n = Integer.parseInt(br.readLine());
				if(n==pc){
					System.out.println("答對!");
					level=level+1;}
				if(n!=pc){
					System.out.println("答錯答錯!");
					level--;}
				break;
				case 3:
				pc=(pc1*pc2);
				System.out.print("第"+i+"題:"+pc1+"*"+pc2+"=");
				n = Integer.parseInt(br.readLine());
				if(n==pc){
					System.out.println("答對!");
					level=level+1;}
				if(n!=pc){
					System.out.println("答錯答錯!");
					level--;}
				break;
				case 4:
				pc=(pc1/pc2);
				System.out.print("第"+i+"題:"+pc1+"/"+pc2+"=");
				n = Integer.parseInt(br.readLine());
				if(n==pc){
					System.out.println("答對!");
					level=level+1;}
				if(n!=pc){
					System.out.println("答錯答錯!");
					level--;}
				break;
			}

			i=i+1;
		}while(level<5);
	}
}
