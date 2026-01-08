package employeeWage;

public class EmployeeWage {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // 🔹 Create Company Objects
        EmpWageBuilder tcs = new EmpWageBuilder("TCS", 20, 20, 100);
        EmpWageBuilder infosys = new EmpWageBuilder("Infosys", 25, 22, 120);
        EmpWageBuilder wipro = new EmpWageBuilder("Wipro", 30, 24, 110);

        // 🔹 Compute Wages
        tcs.computeEmployeeWage();
        infosys.computeEmployeeWage();
        wipro.computeEmployeeWage();

        // 🔹 Display Stored Total Wages
        System.out.println("Total Wage for " + tcs.getCompanyName()
                           + " : " + tcs.getTotalWage());

        System.out.println("Total Wage for " + infosys.getCompanyName()
                           + " : " + infosys.getTotalWage());

        System.out.println("Total Wage for " + wipro.getCompanyName()
                           + " : " + wipro.getTotalWage());
    }
}
