package Advanced_Two.Javascript;
import java.util.*;

class Employee{
    int empID;
    String empName;
    String deptName;

    public Employee(int empID, String empName, String deptName)
    {
        this.empID = empID;
        this.empName = empName;
        this.deptName = deptName;
    }
}
public class ReversingLinkedList {
    public static void main(String[] args)
    {
        LinkedList<Employee> linkedli = new LinkedList<Employee>();
        Employee emp1 = new Employee(123, "Cherry", "Fashionist");
        Employee emp2 = new Employee(124, "muppala", "Development");
        Employee emp3 = new Employee(125, "Bullet", "Police");

        linkedli.add(emp1);
        linkedli.add(emp2);
        linkedli.add(emp3);

        System.out.println("Elements before reversing: ");
        printElements(linkedli);

        Collections.reverse(linkedli);

        System.out.println("\n Elements after reversing: ");
        printElements(linkedli);
    }
    public static void printElements(LinkedList<Employee> llist)
    {
        for(int i=0; i<llist.size(); i++)
        {
            System.out.println("\n EmpID: " + llist.get(i).empID + "\n Emp Name: " + llist.get(i).empName + "\n Department Name: " + llist.get(i).deptName);
        }
    }
}
