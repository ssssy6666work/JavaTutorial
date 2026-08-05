package com.renkai.javatraining;

public class A6_3
{
	public static void main(String A[]){
		int C[][]={{111,222,333,444},{555,666},{777,888,999}};
		int C1[][]=addN(C,100);
		printTwo(C,"C");
		extreme(C,"C");
		printTwo(C1,"C1");
		extreme(C1,"C1");
	}
	public static int[][] addN(int A[][],int N){  //A陣列隨機加法
		int B[][] = new int[A.length][];
        for (int i = 0; i < A.length; i++) {
            B[i] = new int[A[i].length];
            for (int j = 0; j < A[i].length; j++) {
                B[i][j] = A[i][j] + (int) (Math.random() * N + 1);
            }
        }
		return B;
	}
	public static void printTwo(int A[][],String name){  //印出二維陣列
		for(int i=0;i<A.length;i++){
			for(int j=0;j<A[i].length;j++){
				System.out.print(name+"["+i+"]["+j+"]="+A[i][j]+"  ");
			}

		}
		System.out.println();
	}
	public static void extreme(int A[][],String name){   //印出A陣列的最大最小值
		int max = A[0][0], min = A[0][0];
		for(int i=0;i<A.length;i++){
			for(int j=0;j<A[i].length;j++){
				if(max<A[i][j])
					max=A[i][j];
				if(min>A[i][j])
					min=A[i][j];
			}
		}
		System.out.println(name+"的max="+max+"  "+name+"的min="+min);
	}
}
