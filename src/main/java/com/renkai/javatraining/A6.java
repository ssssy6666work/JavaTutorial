package com.renkai.javatraining;

public class A6
{
	public static void main(String args[])
	{

		int A[]=new int[5];
		A[0]=20;
		A[1]=30;
		A[2]=30;
		A[3]=10;
		A[4]=40;
		for(int i=0;i<A.length;i++){
		System.out.print("A["+i+"]="+A[i]+"\t\t");
		}
		System.out.println();
		int B[][] ={{100,200,50,150,50},{50,150,200,100,150},{100,100,150,50,200}};
		for(int i=0;i<B.length;i++){
			for(int j=0;j<B[i].length;j++){
				System.out.print("B["+i+"]["+j+"]="+B[i][j]+"\t");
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
			System.out.println("sum"+(i+1)+"="+sum[i]);
		}
		System.out.println("max="+max);
		System.out.println("業務員"+maxIndex);
	}
}
