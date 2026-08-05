package com.renkai.javatraining;

public class A4
{
	public static void main(String A[])
	{
		int j=0;
		for(int i=10;i>=1;i--)
		{
			for(j=1;j<=10;j++)
			{
				if(j<i)
				{
					System.out.print(" ");
				}
				else
				{
					System.out.print(j);
				}
			}
			System.out.println(" i="+i);
		}
	}
}
