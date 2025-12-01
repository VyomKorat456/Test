import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

//Filter and sort a list of employees (age > 30) by salary using Streams.
public class P14 {
    public static void main(String[] args) {

        List<Employee> emp  = Arrays.asList( new Employee("blakie",15,100000),
        new Employee("Vyom",50,100000),
        new Employee("pu",18,450000));
        List<Employee> employees = emp.stream().filter(e->e.getAge()>30).toList();
        System.out.println(employees);
    }
}
