package employeeWage;

public class EmployeeWage {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Employee Wage Computation Program");
		
		int WAGE_PER_HOUR = 20;
        int TOTAL_WORKING_DAYS = 20;
        int totalWage = 0;

        for (int day = 1; day <= TOTAL_WORKING_DAYS; day++) {

            int empCheck = (int) (Math.random() * 3);
            int empHrs = 0;

            switch (empCheck) {
                case 1:
                    empHrs = 4;
                    break;
                case 2:
                    empHrs = 8;
                    break;
                default:
                    empHrs = 0;
            }

            int dailyWage = empHrs * WAGE_PER_HOUR;
            totalWage += dailyWage;

            System.out.println("Day " + day + " Wage = " + dailyWage);
        }

        System.out.println("Total Monthly Wage = " + totalWage);
	}
}
