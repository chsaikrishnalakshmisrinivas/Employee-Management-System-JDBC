package employee_management;
import java.util.Scanner;
public class MainApp {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		EmployeeDAo ed=new EmployeeDAo();
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("\n1.Add \n2.View \n3.Search \n4.Update \n5.Delete \n6.exit");
			int choice =sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:
				System.out.println("Id: ");
				int id=sc.nextInt();
				sc.nextLine();
				System.out.println("Name: ");
				String name=sc.next();
				sc.nextLine();
				System.out.println("Salary: ");
				Double salary=sc.nextDouble();
				sc.nextLine();
				System.out.println("Depertment ");
				String dept=sc.next();
				sc.nextLine();
				ed.addEmployee(new Employee(id,name,salary,dept));
				break;
			case 2:
				ed.viewEmployees();
				break;
			case 3:
				System.out.println("Enter id to search");
				int sid=sc.nextInt();
				ed.searchEmployee(sid);
				break;
			case 4:
				System.out.println("Id: ");
				int uid=sc.nextInt();
				sc.nextLine();
				System.out.println("Name: ");
				String uname=sc.next();
				sc.nextLine();
				System.out.println("Salary: ");
				Double usalary=sc.nextDouble();
				sc.nextLine();
				System.out.println("Depertment ");
				String udept=sc.next();
				sc.nextLine();
				ed.updateEmployee(new Employee(uid,uname,usalary,udept));
				break;
			case 5:
				System.out.println("enter Id to delete");
				ed.deleteEmployee(sc.nextInt());
				break;
			case 6:
				System.out.println("Exit completed");
				System.exit(0);
			}
			
		}
	}

}
