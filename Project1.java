class Employee {
    int empNo;
    String empName;
    String joinDate;
    char designationCode;
    String department;
    int basic;
    int hra;
    int it;

    public Employee(int empNo, String empName, String joinDate, char designationCode, 
                    String department, int basic, int hra, int it) {
        this.empNo = empNo;
        this.empName = empName;
        this.joinDate = joinDate;
        this.designationCode = designationCode;
        this.department = department;
        this.basic = basic;
        this.hra = hra;
        this.it = it;
    }
}
//ANIRUDH M R URK23CS1274
public class Project1 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide an employee ID as a command line argument.");
            System.out.println("Usage: java Project1 <Employee_ID>");
            return;
        }

        int searchId;
        try {
            searchId = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Employee ID must be a number.");
            return;
        }

        Employee[] employees = new Employee[] {
            new Employee(1001, "Ashish", "01/04/2009", 'e', "R&D", 20000, 8000, 3000),
            new Employee(1002, "Sushma", "23/08/2012", 'c', "PM", 30000, 12000, 9000),
            new Employee(1003, "Rahul", "12/11/2008", 'k', "Acct", 10000, 8000, 1000),
            new Employee(1004, "Chahat", "29/01/2013", 'r', "Front Desk", 12000, 6000, 2000),
            new Employee(1005, "Ranjan", "16/07/2005", 'm', "Engg", 50000, 20000, 20000),
            new Employee(1006, "Suman", "1/1/2000", 'e', "Manufacturing", 23000, 9000, 4400),
            new Employee(1007, "Tanmay", "12/06/2006", 'c', "PM", 29000, 12000, 10000)
        };

        boolean isEmployeeFound = false;

        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            
            if (emp.empNo == searchId) {
                isEmployeeFound = true;
                String designation = "";
                int da = 0;

                switch (emp.designationCode) {
                    case 'e':
                        designation = "Engineer";
                        da = 20000;
                        break;
                    case 'c':
                        designation = "Consultant";
                        da = 32000;
                        break;
                    case 'k':
                        designation = "Clerk";
                        da = 12000;
                        break;
                    case 'r':
                        designation = "Receptionist";
                        da = 15000;
                        break;
                    case 'm':
                        designation = "Manager";
                        da = 40000;
                        break;
                    default:
                        designation = "Unknown";
                        da = 0;
                        break;
                }

                int salary = emp.basic + emp.hra + da - emp.it;

                System.out.println("Emp No.   Emp Name   Department      Designation     Salary");
                System.out.println(emp.empNo + "      " + emp.empName + "      " + 
                                   emp.department + "            " + designation + "           " + salary);
                
                break; 
            }
        }

        if (!isEmployeeFound) {
            System.out.println("There is no employee with empid : " + searchId);
        }
    }
}
//ANIRUDH M R URK23CS1274