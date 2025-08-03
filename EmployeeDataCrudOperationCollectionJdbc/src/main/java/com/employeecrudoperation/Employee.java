  package com.employeecrudoperation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;


import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;

public class Employee {

	
	private int empno;
	private String ename;
	private int esalary;
	
	
	Employee(int empno, String ename, int esalary){
		this.empno=empno;
		this.ename=ename;
		this.esalary=esalary;
	}
	
	public int getEmpno() {
		return empno;
	}
	
	public int getEsalary() {
		return esalary;
	}

	public String getEname() {
		return ename;
	}

	
	@Override
	public String toString() {
		return "Employee [empno=" + empno + ", ename=" + ename + ", esalary=" + esalary + "]";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	List<Employee> c= new ArrayList<Employee>();	
     Scanner s = new Scanner(System.in);
     Scanner s1 = new Scanner(System.in);

		int ch=0;
		do {
			System.out.println("1.  INSERT");
			System.out.println("2.  DISPLAY");
			System.out.println("3.  SEARCH");
			System.out.println("4.  DELETE");
			System.out.println("5.  UPDATE");
			System.out.print("Ente Your Choice :- ");
			ch=s.nextInt();
		
		switch (ch) {
		case 1 :
			System.out.print("Enter Empno : ");
			int eno=s.nextInt();
			System.out.print("Enter EmpName : ");
			String empname=s1.nextLine();
			System.out.print("Enter EmpSalary : ");
			int empsalary=s.nextInt();
			
			c.add(new Employee(eno,empname,empsalary));
			break;
		case 2 :
			//System.out.println(c);
			System.out.println("-----------------------------------------------");
			Iterator<Employee> i= c.iterator();
			while(i.hasNext()) {
				Employee e =i.next();
				System.out.println(e);
				}
			
			System.out.println("-----------------------------------------------");
			break;
			
		case 3:
			boolean found =false;
			System.out.println("Enter Empno to search : ");
			eno=s.nextInt();
			System.out.println("-----------------------------------------------");
			 i= c.iterator();
			while(i.hasNext()) {
				Employee e =i.next();
				if(e.getEmpno()==eno) {
					System.out.println(e);
                    found=true;
				}
			}
			
			
			if(!found) {
				System.out.println("Record not found ");
			}
			System.out.println("-----------------------------------------------");
			break;
		
		case 4:
			 found =false;
			System.out.println("Enter Empno to delete : ");
			eno=s.nextInt();
			System.out.println("-----------------------------------------------");
			 i= c.iterator();
			while(i.hasNext()) {
				Employee e =i.next();
				if(e.getEmpno()==eno) {
					i.remove();
                    found=true;
				}
			}
			
			
			if(!found) {
				System.out.println("Record not found ");
			}
			else {
				System.out.println("Record deleted Successfully ..........!");
			}
			System.out.println("-----------------------------------------------");
			break;	
			
		case 5:
			 found =false;
			System.out.println("Enter Empno to update : ");
			eno=s.nextInt();
			
			 ListIterator<Employee>li=c.listIterator();
			while(li.hasNext()) {
				Employee e =li.next();
				if(e.getEmpno()==eno) {
					System.out.print("enter new name : ");
					empname=s1.nextLine();
					System.out.print("enter new salary: ");
					empsalary=s.nextInt();
					try {
						li.set(new Employee(eno,empname,empsalary) );
					} catch (Exception e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

                   found=true;
				}
			}
			
			
			if(!found) {
				System.out.println("Record not found ");
			}
			else {
				System.out.println("Record is updated  Successfully ..........!");
			}
			
			break;	
	
		}
		
	}while(ch != 0);
		
		
	}

}
