package simple;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class Filtering {



    static void main() {

        Database database = new Database();
        List<String> symbols = new ArrayList<>(List.of("1apple", "msft2", "45nvidea", "39tesla"));

        // Filter the list to only include strings that start with a digit
        List<String> filteredSymbols = symbols.stream()
                .filter((s)-> !s.isEmpty() && Character.isDigit(s.charAt(0))).toList();

        filteredSymbols.forEach(System.out::println);




        // Example 2:

        //Given list of Employees:
        List< Database.Employee> emp = database.employees;

        //Find all employees whose salary is greater than 50,000 using Stream API.
        List<Database.Employee> highIncome = database.employees.stream()
                .filter((e -> e.salary() > 50000L))
                .toList();

        highIncome.forEach(System.out::println);


    }
    










}
