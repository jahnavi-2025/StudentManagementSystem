package smsprj.sms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class Studentregistration {

	static private HashMap<Integer, Student> sms=new HashMap<Integer, Student>();
	static Scanner sc=new Scanner(System.in);
	void addStudent() 

	{
		System.out.println("Enter Studend Details");

		System.out.println("Enter Student ID: ");

		int id=sc.nextInt();

		System.out.println("Enter Student Name: ");

		String name=sc.next();

		System.out.println("Enter Student USN: ");

		String usn=sc.next();

		System.out.println("Enter Student Sem: ");

		int sem=sc.nextInt();

		System.out.println("Enter Student Email: ");

		String email=sc.next();

		System.out.println("Enter Student Contact: ");

		long contact=sc.nextLong();

		System.out.println("Enter Department Details: ");

		System.out.println("Enter Department ID");

		int deId=sc.nextInt();

		System.out.println("Enter Department Name: ");

		String depName=sc.next();

		

		Dept dpt=new Dept(id, depName);

		Student std=new Student(id, name, usn, sem, email, deId, dpt);

		if(!sms.containsKey(id))

			sms.put(id, std);

		else

			System.out.println("Student Already Registered");

	}

	

	void removeStudent(int stdId) 

	{

		

		if(sms.containsKey(stdId))

		{

			sms.remove(stdId);

		}

		else

			System.out.println("No Student By That ID");

	}

	

	Student searchStd(int stdId) {

		return sms.get(stdId);

	}

	

	void printStd() {

		System.out.println(sms);

	}

	List<Student> searchBranch(String deptName){

		List<Student> l=new ArrayList<>();

		for(Student st:sms.values())

		{
			if(st.getStdDept().getDeptName().equalsIgnoreCase(deptName))

			{
				l.add(st);

				}
			}
		return l;

	}
public static void main(String[] args) {

		Studentregistration s=new Studentregistration();
		Scanner in =new Scanner(System.in);
		while(true)

		{

			System.out.println("\n1 Add Student");

			System.out.println("2 Remove Student By ID");

			System.out.println("3 Search Student By ID");

			System.out.println("4 Print Student");

			System.out.println("5 Search students by Branch");

			System.out.println("6 Exit");

			System.out.println("Enter your choice: ");

			int ch=sc.nextInt();

			switch(ch)

			{

			case 1:

			{

				s.addStudent();

				break;

			}

			case 2:

			{

				System.out.println("Enter the student ID: ");

				int id=sc.nextInt();

				s.removeStudent(id);

				break;

			}

			case 3:

				System.out.println("Enter the student ID to be search: ");

				int id=sc.nextInt();

				Student std=s.searchStd(id);

				if(std!=null)

				{

					System.out.println(std);

				}

				else

				{

					System.out.println("No student found");

				}

				break;

			case 4:

			{

				s.printStd();

				break;

			}

			case 5:

			{

				System.out.println("Enter the Branch: ");

				String deptName=sc.next();

				List<Student> stnd=s.searchBranch(deptName);

				

				if(stnd!=null)

				{

					for(Student std1:stnd) {

						System.out.println(std1);

					}

					

				}

				else

				{

					System.out.println("No Branch found");

				}

				break;

			}

			case 6:

			{

				System.out.println("Do you want to Exit Yes?: ");

				System.exit(0);;

				break;

			}

			}

		}

		

	}



}

