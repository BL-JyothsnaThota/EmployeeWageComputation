package employeeWage;


	public class EmployeeWageOOPS {

	    // 🔹 Class Method with Parameters
	    public static void computeEmployeeWage(String companyName,
	                                           int wagePerHour,
	                                           int maxWorkingDays,
	                                           int maxWorkingHours) {

	        int totalEmpHrs = 0;
	        int totalWorkingDays = 0;

	        System.out.println("\nCompany : " + companyName);

	        while (totalEmpHrs < maxWorkingHours &&
	               totalWorkingDays < maxWorkingDays) {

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

	            // Ensure total hours do not exceed max limit
	            if (totalEmpHrs + empHrs > maxWorkingHours) {
	                empHrs = maxWorkingHours - totalEmpHrs;
	            }

	            totalEmpHrs += empHrs;

	            System.out.println("Day " + totalWorkingDays +
	                               " Hours Worked = " + empHrs);
	        }

	        int totalWage = totalEmpHrs * wagePerHour;

	        System.out.println("Total Working Days : " + totalWorkingDays);
	        System.out.println("Total Working Hours: " + totalEmpHrs);
	        System.out.println("Total Wage         : " + totalWage);
	    }

	    // 🔹 Main Method
	    public static void main(String[] args) {

	        System.out.println("Welcome to Employee Wage Computation Program");

	        // 🔹 Company 1
	        computeEmployeeWage("TCS", 20, 20, 100);

	        // 🔹 Company 2
	        computeEmployeeWage("Infosys", 25, 22, 120);

	        // 🔹 Company 3
	        computeEmployeeWage("Wipro", 30, 24, 110);
	    }
	

}

