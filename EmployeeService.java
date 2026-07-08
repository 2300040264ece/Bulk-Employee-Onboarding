package Klu;

import java.util.*;

public class EmployeeService {

    public static void processEmployees(String fileName) {

        List<String> lines = FileUtil.readFile(fileName);

        List<EmployeeDetails> employees = new ArrayList<>();

        Set<Integer> ids = new HashSet<>();

        int success = 0;
        int failed = 0;

        for (String line : lines) {

            try {

                String[] data = line.split(",");

                if (data.length != 4) {
                    throw new Exception("Invalid record");
                }

                int id = Integer.parseInt(data[0].trim());
                String name = data[1].trim();
                String dept = data[2].trim();
                double salary = Double.parseDouble(data[3].trim());

                if (name.isEmpty() || dept.isEmpty()) {
                    throw new Exception("Empty field");
                }

                if (ids.contains(id)) {
                    throw new Exception("Duplicate ID");
                }

                ids.add(id);

                EmployeeDetails emp = new EmployeeDetails(id, name, dept, salary);

                employees.add(emp);

                success++;

                System.out.println("Success : " + emp);

            } catch (Exception e) {

                failed++;

                System.out.println("Failed : " + line);
            }
        }

        System.out.println();
        System.out.println("Total Success : " + success);
        System.out.println("Total Failed : " + failed);
    }
}