package employeeWage;

public class EmployeeWage {

	public static void main(String[] args) {
		
		System.out.println("Welcome to Employee Wage Computation Program");
		
		int WAGE_PER_HOUR = 20;
        int FULL_DAY_HOURS = 8;

        int isPresent = (int) (Math.random() * 2);

        if (isPresent == 1) {
            int dailyWage = WAGE_PER_HOUR * FULL_DAY_HOURS;
            System.out.println("Employee is Present");
            System.out.println("Daily Wage = " + dailyWage);
        } else {
            System.out.println("Employee is Absent");
            System.out.println("Daily Wage = 0");
        }
	}
}
