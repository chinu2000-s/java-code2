package com.control_statement;
//while  , do-while
public class Iteration_statement1 
{
	void meth1(int i)
	{
		System.out.println(".........meth1()........");
		while(i<=5)
		{
			System.out.println("i value:"+i);
			i++;
		}
		System.out.println("meth1() execution completed.");
	}
	void meth2(int i) 
	{
		System.out.println("\n.........meth2()........");
		while(i<=10)
		{
			System.out.println("i value is:"+i++);
//			System.out.println("i value is:"+ ++i);
			i++;
		}
		System.out.println("meth2() execution completed.");
	}
	void meth3(int i) 
	{
		System.out.println("\n.........meth3()........");
		while(i<=10)
		{
//			System.out.println("i value is:"+(++i + i++));
			System.out.println("i value is:"+ ++i+" "+i++);
//			System.out.println("i value:"+ i++ +" "+i++);
			i++;
		}
		System.out.println("meth3() execution completed.");
	}
	void meth4(int i) 
	{
		System.out.println("\n.........meth4()........");
		while(i<=10)
		{
			System.out.println("i value is:"+ ++i);
			i=i++ + i++;
		}
		System.out.println("meth4() execution completed.");
	}
	void meth5(int i) 
	{
		System.out.println("\n.........meth2()........");
		while(i<=Iteration_statement1.meth6())//7<=5
		{
			System.out.println("i value is:"+ ++i);
			i++;
		}
		System.out.println("meth5() execution completed.");
	}
	static int meth6()
	{
		System.out.println(".................");
		int num=5;
		return num--;
	}
	void meth7(int i,int j) 
	{
		System.out.println("\n.........meth7()........");
		while(j>=1)
		{
//			System.out.println(i++ +" "+j++);//generate infinite loop.
			System.out.println(i++ +" "+j--);
		}
		System.out.println("meth7() execution completed.");
	}
	void meth8(int i)
	{
		System.out.println("\n.........meth8()........");
		while(i>=5)
//			int x=50;//C.E. we should not write any declarative code.
			System.out.println("i value:"+i);
//			i--;
			System.out.println("meth8() execution completed.");
	}
	void meth9(int i)
	{
		System.out.println("\n.........meth9()........");
		while(true)
		{
			System.out.println("i value :"+i);
			i++;
			break;
//			System.out.println("meth9() execution completed");//C.E. because of unreachable code
		}	
	}
	void meth10(int i)
	{
		System.out.println("\n.........meth10()........");
		do
		{
			System.out.println("i value :"+i);
			i++;
		}
		while(i<=5);
		System.out.println("meth10() execution completed");
		
	}
	
	public static void main(String[] args) {
		Iteration_statement1 obj=new Iteration_statement1();
//		obj.meth1(1);
//		obj.meth2(1);
//		obj.meth3(1);
//		obj.meth4(1);
//		obj.meth5(1);
//		obj.meth7(1, 5);
//		obj.meth8(1);
		obj.meth9(1);
		obj.meth10(100);
	}
}
