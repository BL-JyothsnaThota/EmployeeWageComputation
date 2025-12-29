package employeeWage;

public class EmployeeWage {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Employee Wage Computation Program");
		
		int WAGE_PER_HOUR = 20;
        int FULL_TIME_HOURS = 8;
        int PART_TIME_HOURS = 4;

        int empCheck = (int) (Math.random() * 3);
        int empHrs = 0;

        if (empCheck == 1) {
            empHrs = PART_TIME_HOURS;
            System.out.println("Employee is Part Time");
        } else if (empCheck == 2) {
            empHrs = FULL_TIME_HOURS;
            System.out.println("Employee is Full Time");
        } else {
            empHrs = 0;
            System.out.println("Employee is Absent");
        }

        int dailyWage = empHrs * WAGE_PER_HOUR;
        System.out.println("Daily Wage = " + dailyWage);
	}
}
