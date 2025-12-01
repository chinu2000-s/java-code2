package com.control_statement;
//switch-case statement
public class selection_statement2 
{
	void meth1(String name,int age,char gender)
	{
		System.out.println("implementing switch case statement\n");
		final int i=40;
		byte b=20;
		switch(b+45)
		{
//			System.out.print("hello");//C.E.
			case 10:
				System.out.println("case 10 executed.");
//				i=i+10;//C.E. because final variable compile time constant.
				break;
			case 20:
				System.out.println("case 20 executed");
				break;
			case 'A':
				System.out.println("case 65 executed");
				System.out.println("int and char both are compatable datatype");
				switch(gender) 
				{
				case 'F','f':
					if(age>=26)
					{
						System.out.println(name+"you can start searching for your soul partner.");
					}
					else
					{
						System.out.println(name+"you need to wait for another"+(26-age)+"years");
						System.out.println("so you focus on your career.");
					}
				case 'M','m':
					if(age>=30)
					{
						System.out.println(name+"you can start searching for your soul partner.");
					}
					else
					{
						System.out.println(name+"you need to wait for another"+(30-age)+"years");
						System.out.println("so you focus on your career.");
					}
				break;
				default:
					System.out.println("Invalid input");
				}
				break;
			case i:
				System.out.println("case 40 is executed");
				break;
			case 50+450:
				System.out.println("case 500 executed");
				break;
			default:
				System.out.println("Invalid input!!");			
		}
		System.out.println("\ncompiler came out from switch case");
		
	}
	public static void main(String[] args) {
		System.out.println("start");
		selection_statement2 obj=new selection_statement2();
		obj.meth1("Rani", 22, 'f');
		System.out.println("end");
	}
}
