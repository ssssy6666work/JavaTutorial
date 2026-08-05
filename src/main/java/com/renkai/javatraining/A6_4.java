package com.renkai.javatraining;

import java.io.*;
public class A6_4{
	private static final BufferedReader READER = new BufferedReader(new InputStreamReader(System.in));
	public static void main(String args[])throws IOException{
		int A[]=goods();
		int B[][]=pers(A.length);
		price(A);
		quantity(B);
		result(B,A);
	}
	public static int[] goods()throws IOException{  //輸入商品數量與價格
		System.out.print("1.請輸入商品數量: ");
		int N=Integer.parseInt(READER.readLine());
		int A[]=new int[N];
		for(int i=0;i<A.length;i++){
			System.out.print("請輸入第"+(i+1)+"個商品價格: ");
			A[i]=Integer.parseInt(READER.readLine());
		}
		return A;
	}
	public static int[][] pers(int N)throws IOException{  //輸入業務員
		System.out.print("2.請輸入業務員數量: ");
		int M=Integer.parseInt(READER.readLine());
		int B[][]=new int[M][N];
		for(int i=0;i<B.length;i++){
			System.out.println("-----第"+(i+1)+"個業務員銷售量-----");
			for(int j=0;j<B[i].length;j++){
				System.out.print("請輸入第"+(j+1)+"個商品銷售量: ");
				B[i][j]=Integer.parseInt(READER.readLine());
			}
		}
		return B;
	}
	public static int[] price(int A[]){   //輸出商品價格
		System.out.print("商品價格:    ");
		for(int i=0;i<A.length;i++){
			System.out.print(A[i]+"  ");
		}
		System.out.println();
		return A;
	}
	public static int[][] quantity(int A[][]){   //輸出業務員賣出數量

		for(int i=0;i<A.length;i++){
			System.out.print("業務員"+(i+1)+"數量:  ");
			for(int j=0;j<A[i].length;j++){
				System.out.print(+A[i][j]+"  ");
			}
			System.out.println();
		}
		System.out.println();
		return A;
	}
	public static void result(int A[][],int B[]){   //輸出結果
		int sum[]=new int[A.length];
		int max=0,maxIndex=0;
		for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                sum[i] += A[i][j] * B[j];
            }
            if (max < sum[i]) {
                max = sum[i];
                maxIndex = i + 1;
            }
            System.out.println("業務員" + (i + 1) + "總業績: " + sum[i]
                    + "  達成比率: " + (sum[i] / 10000.0 * 100) + "%");
        }
		System.out.println("最佳業務員:"+maxIndex+" 總業績:"+max);
	}
}
