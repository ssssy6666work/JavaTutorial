package com.renkai.javatraining;

public class A6_2
{
	public static void main(String args[])
	{
		for(int i=1;i<=10;i++) //十顆星星
		{
			System.out.print("*");
		}
		System.out.println();
		int C[]={10,14,17,20,32};
		star();  //十顆星星
		starN(18);  //十八顆星星
		starM(6,5.5);  //十一顆星星
		System.out.println(starM(6,5.5));  //十一顆星星
		System.out.println(starD(6,5.5));  //十一顆星星
		int D[]=randomadd(C);
		for(int i=0;i<D.length;i++)
		{
			System.out.print("A["+i+"]="+D[i]+"  ");
		}
		System.out.println();
		System.out.println("max="+max(C));
		System.out.println(add(C,5)[0]);
		int E[]=add(C,5);
		for(int i=0;i<add(C,5).length;i++)
		{
			System.out.print("B["+i+"]="+add(C,5)[i]+"  ");
		}
	}
	public static int[] add(int A[],int N)  //方法:加
	{
		int B[]=new int[A.length];
		for(int i=0;i<A.length;i++)
		{
			B[i]=A[i]+N;
		}
		return B;
	}
	public static int[] randomadd(int B[])  //方法:隨機加
	{
		int A[]=new int[B.length];
		for(int i=0;i<B.length;i++){
			A[i]=B[i]+(int)(Math.random()*100+1);
			System.out.print("B["+i+"]="+B[i]+"  ");
		}
		System.out.println();
		return A;
	}
	public static int max(int A[])  //方法:最大值
	{
		int max=A[0];
		for(int i=0;i<A.length;i++)
		{
			if(max<A[i])
				max=A[i];
		}
		return max;
	}
	public static void star()  //方法:星星
	{
		for(int i=1;i<=10;i++)
		{
			System.out.print("*");
		}
		System.out.println();
	}
	public static void starN(int N)  //方法:星星
	{
		for(int i=1;i<=N;i++)
		{
			System.out.print("*");
		}
		System.out.println();
	}
	public static int starM(int N,double D)  //方法:星星
	{
		for(int i=1;i<=N+D;i++)
		{
			System.out.print("*");
		}
		System.out.println();
		return N;
	}
	public static double starD(int N,double D)  //方法:星星
	{
		for(int i=1;i<=N+D;i++)
		{
			System.out.print("*");
		}
		System.out.println();
		return N+D;
	}

}
