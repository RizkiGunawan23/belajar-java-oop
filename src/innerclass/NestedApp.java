package innerclass;

public class NestedApp {
    public static void main(String[] args) {
        Company company = new Company();
        company.setName("Programmer Zaman Now");
        System.out.println(company.getName());

        Company.Employee employee = company.new Employee();
        employee.setName("Rizki Gunawan");
        System.out.println(employee.getName());
        System.out.println(employee.getCompanyName());
    }
}