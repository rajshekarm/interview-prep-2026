package simple;

import java.util.List;

public class Database {

    record Employee(long id, String department, long salary){};
    List<Employee> employees;


    public Database()
    {
        employees = List.of(
                new Employee(1, "IT", 75000),
                new Employee(2, "HR", 45000),
                new Employee(3, "Finance", 60000),
                new Employee(4, "IT", 85000),
                new Employee(5, "HR", 50000),
                new Employee(6, "Finance", 70000),
                new Employee(7, "IT", 90000),
                new Employee(8, "Sales", 55000),
                new Employee(9, "Sales", 65000),
                new Employee(10, "IT", 95000)
        );
    }


}
