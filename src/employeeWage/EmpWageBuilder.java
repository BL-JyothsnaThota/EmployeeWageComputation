package employeeWage;

// 🔹 EmpWageBuilder Class
public class EmpWageBuilder {

    // 🔹 Instance Variables (Company Specific)
    private String companyName;
    private int wagePerHour;
    private int maxWorkingDays;
    private int maxWorkingHours;

    private int totalWage;   // Stored Total Wage

    // 🔹 Constructor
    public EmpWageBuilder(String companyName,
                          int wagePerHour,
                          int maxWorkingDays,
                          int maxWorkingHours) {

        this.companyName = companyName;
        this.wagePerHour = wagePerHour;
        this.maxWorkingDays = maxWorkingDays;
        this.maxWorkingHours = maxWorkingHours;
    }

    // 🔹 Instance Method to Compute Wage
    public void computeEmployeeWage() {

        int totalEmpHrs = 0;
        int totalWorkingDays = 0;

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

            if (totalEmpHrs + empHrs > maxWorkingHours) {
                empHrs = maxWorkingHours - totalEmpHrs;
            }

            totalEmpHrs += empHrs;
        }

        // 🔹 Save Total Wage in Instance Variable
        totalWage = totalEmpHrs * wagePerHour;
    }

    // 🔹 Getter Method
    public int getTotalWage() {
        return totalWage;
    }

    public String getCompanyName() {
        return companyName;
    }
}

