package com.renkai.javatraining;

public class A7{
	public static void main(String args[]){
		衣服 gap=new 衣服();
		gap.showField("gap");
		gap.抗皺(true);
		gap.快乾("沒有");
		gap.setField("GAP","紅色","XL","gap");
		System.out.println("-------------");
		房子 帝寶=new 房子();
		人類 小明=new 人類();
		人類 小美=new 人類();
		帝寶.showField("帝寶");
		帝寶.健身房位置("大廳東側");
		System.out.println("-------------");
		小明.showField("小明");
		小美.showField("小美");
		System.out.print("小明近視-->\n");
		小明.setField(4,2,1,1,"小明");
		小美.吃("小美");
		小明.睡("小明");
	}

}
