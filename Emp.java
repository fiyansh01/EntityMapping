package EntityMapping;
import jakarta.persistence.*;

@Entity
@Table(name = "Employee")
public class Emp extends Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String email;
    private double salary;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Dept department;

    public Emp(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public Dept getDepartment() {
        return department;
    }

    public void setDepartment(Dept department) {
        this.department = department;
    }

    public Emp(String name, String email, double salary, Dept department){
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.department = department;
    }

}
