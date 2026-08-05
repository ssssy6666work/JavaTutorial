package com.renkai.javatraining;

public class 衣服{
	private String logo;
	private String color="黑色";
	private String size="L";
	void 抗皺(boolean B){
		System.out.println("抗皺功能:"+B);
	}
	void 快乾(String B){
		System.out.println("快乾功能:"+B);
	}
	void showField(String name){
		System.out.println(name+".logo:"+this.logo+"  color:"+this.color+"  size:"+this.size);
	}
	void setField(String m,String n,String o,String name){
		this.logo=m;
		this.color=n;
		this.size=o;
		showField(name);
	}
}
