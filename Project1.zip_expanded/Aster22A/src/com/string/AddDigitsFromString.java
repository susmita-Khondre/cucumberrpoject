package com.string;

import java.util.Iterator;

public class AddDigitsFromString {
public static void main(String[] args) {
	

	String a="H15llo Te15t15 15hastra";
String num="";
int sum=0;

for (int i = 0; i <a.length(); i++) {
	
	if(Character.isDigit(a.charAt(i)) ){
		num=num+a.charAt(i);
		
	}else if(!num.equals("")){
		sum=sum+Integer.parseInt(num);
		num="";
	}
	
	
}
System.out.println(sum);
  
}
}