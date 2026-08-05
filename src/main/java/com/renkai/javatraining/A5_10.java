package com.renkai.javatraining;

import java.io.*;
public class A5_10
{
	public static void main(String A[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);

		int pc1,pc2,pc,pc4=1,pc3=1,n,i=1;
		do{                                    //do while迴圈
			pc1 =(int)(Math.random()*100+1);
			pc2 =(int)(Math.random()*100+1);
			pc=(pc1+pc2);
			System.out.print("加法題:"+pc1+"+"+pc2+"=");
			n = Integer.parseInt(br.readLine());
			if(n==pc)
			{
				System.out.println("答對!下一題");
				do{
					pc1 =(int)(Math.random()*100+1);
					pc2 =(int)(Math.random()*100+1);
					pc3=(pc1-pc2);
					System.out.print("減法題:"+pc1+"-"+pc2+"=");
					n = Integer.parseInt(br.readLine());
					if(n==pc3)
					{
						System.out.println("答對!下一題");
						do{
							pc1 =(int)(Math.random()*100+1);
							pc2 =(int)(Math.random()*100+1);
							pc4=(pc1*pc2);
							System.out.print("乘法題:"+pc1+"*"+pc2+"=");
							n = Integer.parseInt(br.readLine());
							if(n==pc4)
								System.out.print("過關");
							if(n!=pc4)
								System.out.print("答錯答錯!上一題減法");
						}while(n==pc4);
					}
					if(n!=pc3)
						System.out.println("答錯答錯!上一題加法");
				}while(n!=pc4);
			}
			if(n!=pc)
				System.out.println("答錯答錯!");
		}while(n!=pc||n!=pc3);


	}
}
