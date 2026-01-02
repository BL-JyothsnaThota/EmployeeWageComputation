package employeeWage;

public class EmployeeWageOOPS {

    // 🔹 Class Variables (Static)
    static final int WAGE_PER_HOUR = 20;
    static final int MAX_WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    // 🔹 Class Method to Compute Employee Wage
    public static void computeEmployeeWage() {

        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

        while (totalEmpHrs < MAX_WORKING_HOURS &&
               totalWorkingDays < MAX_WORKING_DAYS) {

            totalWorkingDays++;

            int empCheck = (int) (Math.random() * 3);
            int empHrs = 0;

            switch (empCheck) {
                case 1:
                    empHrs = 4;   // Part-time
                    break;
                case 2:
                    empHrs = 8;   // Full-time
                    break;
                default:
                    empHrs = 0;   // Absent
            }

            totalEmpHrs += empHrs;

            System.out.println("Day " + totalWorkingDays +
                               " Hours Worked = " + empHrs);
        }

        int totalWage = totalEmpHrs * WAGE_PER_HOUR;

        System.out.println("Total Working Days = " + totalWorkingDays);
        System.out.println("Total Working Hours = " + totalEmpHrs);
        System.out.println("Total Wage = " + totalWage);
    }

    // 🔹 Main Method
    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");
        computeEmployeeWage(); // Calling class method
    }
}

