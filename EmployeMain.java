public class EmployeMain {

    public static void main(String[] args) {

        Employe e = new Employe();

        // Calling first method
        e.display("nick");

        // Calling second overloaded method
        e.display("nick", 30000.00);
    }
}