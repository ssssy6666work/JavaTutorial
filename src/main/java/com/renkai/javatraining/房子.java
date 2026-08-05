package com.renkai.javatraining;

public class 房子{
	private int 邊長=100;
	private int 高=30;
	private int 樓層=10;
	void 健身房位置(String place){
		System.out.println("健身房位在"+place);
	}
	void showField(String name){
		System.out.println(name+".邊長:"+this.邊長+"  高:"+this.高+"  樓層:"+this.樓層);
	}
	void setField(int m,int n,int o,String name){
		邊長=m;
		高=n;
		樓層=o;
		showField(name);

	}
}
