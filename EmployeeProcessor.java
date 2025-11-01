package employeedataanalyzer;

import java.util.Optional;

public class EmployeeProcessor extends Thread{
    private final EmployeeManager employeeManager;
    private final int employeeId;

    public EmployeeProcessor(EmployeeManager employeeManager, int employeeId) {
        this.employeeManager = employeeManager;
        this.employeeId = employeeId;
    }

    private void handleEmployeeNotFound(int employeeId) {
        throw new EmployeeNotFoundException("Employee with ID " + employeeId + " not found.");
    }

    @Override
    public void run(){
        try{
            Optional<Employee> employee=employeeManager.getEmployeeById(employeeId);
            employee.ifPresentOrElse(
                    emp-> System.out.println("Processing employee: " + emp),
                    () -> handleEmployeeNotFound(employeeId)
            );
        }catch (Exception e){
            System.out.println("Error processing employee data"+e.getMessage());
        }
    }
}
