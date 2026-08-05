package com.renkai.javatraining;

import java.io.*;
public class A6_1
{
	public static void main(String args[])throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.print("請輸入商品數量");
		int n=Integer.parseInt(br.readLine());
		int A[]=new int[n];
		for(int i=0;i<n;i++){
			System.out.print("請輸入第"+(i+1)+"個商品價格:");
			A[i]=Integer.parseInt(br.readLine());
		}

		System.out.print("請輸入銷售員人數");
		int n1=Integer.parseInt(br.readLine());
		int B[][]=new int[n1][n];
		for(int i=0;i<n1;i++){
			for(int j=0;j<n;j++){
				System.out.print("請輸入第"+(i+1)+"位業務員第"+(j+1)+"項商品賣出數量");
				B[i][j]=Integer.parseInt(br.readLine());
			}
		}
		System.out.print("商品價格:\t");
		for(int i=0;i<A.length;i++){
		System.out.print(A[i]+"\t");
		}
		System.out.println();
		for(int i=0;i<B.length;i++){
			System.out.print("業務員"+(i+1)+"\t\t");
			for(int j=0;j<B[i].length;j++){
				System.out.print(B[i][j]+"\t");
			}
			System.out.println();
		}
		int max=0,maxIndex=0;
		int sum[]=new int[B.length];
		for(int i=0;i<B.length;i++){
			for(int j=0;j<B[i].length;j++){
				sum[i]=sum[i]+(A[j]*B[i][j]);
			}
			if(max<sum[i]){
				max=sum[i];
				maxIndex=i+1;
			}
			System.out.println("第"+(i+1)+"位業務員總業績:"+sum[i]);
		}
		System.out.println("最佳業績:"+max);
		System.out.println("MVP業務員:第"+maxIndex+"位業務員");
	}
}
