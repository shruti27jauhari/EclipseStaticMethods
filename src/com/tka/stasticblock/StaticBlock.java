package com.tka.stasticblock;

public class StaticBlock {
//static block run even before the contructor
	StaticBlock(){
		System.out.println("contructor");
	}
	{
		System.out.println("block 1");
	}
	{
		System.out.println("block 2");
	}
	static{
		System.out.println("static block ");
	}
	
}
