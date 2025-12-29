package employeeWage;

public class EmployeeWage {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Employee Wage Computation Program");
		
		int WAGE_PER_HOUR = 20;
        int empHrs = 0;

        int empCheck = (int) (Math.random() * 3);

        switch (empCheck) {
            case 1:
                empHrs = 4;
                System.out.println("Employee is Part Time");
                break;

            case 2:
                empHrs = 8;
                System.out.println("Employee is Full Time");
                break;

            default:
                empHrs = 0;
                System.out.println("Employee is Absent");
        }

        int dailyWage = empHrs * WAGE_PER_HOUR;
        System.out.println("Daily Wage = " + dailyWage);
	}
}
