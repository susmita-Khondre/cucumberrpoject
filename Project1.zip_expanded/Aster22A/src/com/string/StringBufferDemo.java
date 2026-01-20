package com.string;

public class StringBufferDemo {
public static void main(String[] args) {

	StringBuffer sb= new StringBuffer("Susmita");//StringBuffers using new keyword saved in heap memory
	
	StringBuffer t=sb.append(" Pravin Khondre");// String Buffers are mutable we can change its original form
	System.out.println(sb);
	System.out.println(t);
	
}
}
