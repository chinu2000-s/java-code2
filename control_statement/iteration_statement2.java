package com.control_statement;

import java.util.Iterator;

//for ,for each loop
public class iteration_statement2 
{
	void meth1()
	{
		System.out.println(".........meth1()..........");
		for(int i=1;i<=5;i++)
		{
			System.out.println("i value :"+i);
		}
		System.out.println("meth1() execution is completed");
	}
	void meth2()
	{
		System.out.println(".........meth2()..........");
		for(int i =1;i<=10;i++)
			System.out.println("i value:"+i++);
		System.out.println("meth2() execution is completed");
	}
	void meth3()
	{
		System.out.println(".........meth3()..........");
		for(int i=1;i<=5;i++)
		{
			for(int j=5;j>=1;i++,--j)
			{
				System.out.println("i value:"+i);
				System.out.println("j value:"+j);
				System.out.println("................");
			}
		}
		System.out.println("meth3() execution is completed");

	}
	void meth4()
	{
		System.out.println(".........meth4()..........");
		for(int i=1;i<=5;i++)
		{
			for(int j=5;j>=1;i++,--j)
			{
				if(j==3)
				{
					i=j;
					System.out.println("==>"+(i+++ ++j));
				}
				System.out.println("i value:"+i);
				System.out.println("j value:"+j);
				System.out.println("................");
				break;
			}
		}
		System.out.println("meth4() execution is completed");

	}
	public static void main(String[] args) 
	{
		iteration_statement2 obj=new iteration_statement2();
//		obj.meth1();
//		obj.meth2();
//		obj.meth3();
		obj.meth4();
	}
}
