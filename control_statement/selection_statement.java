package com.control_statement;
/*if statement
 * if-else statement
 * if-else-if statement
 */
public class selection_statement 
{
	void meth1(int i)
	{
		System.out.println(".......meth1().......");
		if((i-60)<=10)
		{
			System.out.println("if block executed.");
			System.out.println("int and char both are compatable datatype");
			if(i%2==0)
				System.out.println(i+" is even");
			else
				System.out.println(i+" is odd");
			System.out.println("java is awesome.");
		}
	}
	void meth2(int i)
	{
		System.out.println("\n.......meth2().......");
		if(i<=5)
//			int x=100;//C.E. because we cann't write any declarative code in this line.
			System.out.println("if block is executed.");
		System.out.println("hello world");
		System.out.println("meth2() execution is completed :"+i);
	}
	void meth3(int i)
	{
		System.out.println("\n.......meth3().......");
		if(!(new selection_statement().meth4()<=5 && !(new selection_statement().meth5())))
		{
			System.out.println("if block executed");	
		}	
		System.out.println("meth3() execution completed :"+i);
	}
	int meth4()
	{
		System.out.println("meth4() called");
		return 5;
	}
	boolean meth5()
	{
		System.out.println("meth5() called");
		return 5<='A';
	}
	@SuppressWarnings("unused")
	void meth6(int i)
	{
		System.out.println("\n.......meth6().......");
		if(false)
		{
			System.out.println("if block is executed");//dead code
		}
		else
		{
			System.out.println("else block is executed");		
		}
		System.out.println("meth6() execution is complited:"+i);
	}
	int meth7(int i)
	{
		System.out.println("\n.......meth7().......");
		if(i<=5)
			return 100;
		return 200;
//		System.out.println();//C.E.

	}
	void meth8(int i)
	{
		System.out.println("\n.......meth8().......");
		if(i>0)
			System.out.println(i+" is positive");
//		System.out.println();//C.E.
		else if(i<0)
			System.out.println(i+"is negative");
//		System.out.println();//C.E.
		else
			System.out.println(i+"is equal to zero");
		System.out.println("hii");//No C.E. because this line is not depending on if-else-if condition.
		System.out.println("meth8() is execution completed :"+i);
	}
	public static void main(String[] args) {
		selection_statement obj=new selection_statement();
		obj.meth1('A');
		obj.meth2(50);
		obj.meth3(100);
		obj.meth6(5);
		System.out.println("meth7() is returning ==>"+obj.meth7(5));
		obj.meth8(0);
		
	}
	
}
