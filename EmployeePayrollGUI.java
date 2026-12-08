import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class EmployeePayrollGUI extends Application {

    private String employeeType = "";

    private Label lblField1;
    private Label lblField2;

    private TextField tfId;
    private TextField tfName;
    private TextField tfField1;
    private TextField tfField2;

    private Label lblResult;

    @Override
    public void start(Stage stage) {

        Label title = new Label("Employee Payroll System");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label typeLabel = new Label("Choose Employee Type:");

        Button btnHourly = new Button("Hourly");
        Button btnSalaried = new Button("Salaried");
        Button btnCommission = new Button("Commission");

        HBox typeBox = new HBox(10, btnHourly, btnSalaried, btnCommission);
        typeBox.setAlignment(Pos.CENTER);

        tfId = new TextField();
        tfId.setPromptText("Employee ID");

        tfName = new TextField();
        tfName.setPromptText("Employee Name");

        lblField1 = new Label("Choose employee type first");
        tfField1 = new TextField();

        lblField2 = new Label("");
        tfField2 = new TextField();

        Button btnCalculate = new Button("Calculate Pay");

        lblResult = new Label("");


        // Hourly button
        btnHourly.setOnAction(e -> {

        employeeType = "Hourly";

        lblField1.setText("Hours Worked:");
        tfField1.setPromptText("Enter hours worked");

        lblField2.setText("Hourly Rate:");
        tfField2.setPromptText("Enter hourly rate");

        lblField2.setVisible(true);
        lblField2.setManaged(true);

        tfField2.setVisible(true);
        tfField2.setManaged(true);

        tfField1.clear();
        tfField2.clear();
        lblResult.setText("");
        });


        // Salaried button
        btnSalaried.setOnAction(e -> {

        employeeType = "Salaried";

        lblField1.setText("Annual Salary:");
        tfField1.setPromptText("Enter annual salary");

        lblField2.setVisible(false);
        lblField2.setManaged(false);

        tfField2.setVisible(false);
        tfField2.setManaged(false);

        tfField1.clear();
        tfField2.clear();
        lblResult.setText("");
        });


        // Commission button
        btnCommission.setOnAction(e -> {

        employeeType = "Commission";

        lblField1.setText("Sales:");
        tfField1.setPromptText("Enter sales");

        lblField2.setText("Commission Rate:");
        tfField2.setPromptText("Enter commission rate");

        lblField2.setVisible(true);
        lblField2.setManaged(true);

        tfField2.setVisible(true);
        tfField2.setManaged(true);

        tfField1.clear();
        tfField2.clear();
        lblResult.setText("");
        });


        // Calculate button
        btnCalculate.setOnAction(e -> {
    try {
        int id = Integer.parseInt(tfId.getText());
        String name = tfName.getText();

        if (employeeType.equals("Hourly")) {
            double hours = Double.parseDouble(tfField1.getText());
            double rate = Double.parseDouble(tfField2.getText());

            HourlyEmployee employee = new HourlyEmployee(id, name, hours, rate);

            lblResult.setText("Hourly Employee\n" +
                    "Employee ID: " + employee.getEmployeeId() + "\n" +
                    "Name: " + employee.getName() + "\n" +
                    "Hours Worked: " + employee.getHoursWorked() + "\n" +
                    "Hourly Rate: $" + employee.getHourlyRate() + "\n" +
                    "Total Pay: $" + String.format("%.2f", employee.calculatePay()));
        }

        else if (employeeType.equals("Salaried")) {
            double salary = Double.parseDouble(tfField1.getText());

            SalariedEmployee employee = new SalariedEmployee(id, name, salary);

            lblResult.setText("Salaried Employee\n" +
                    "Employee ID: " + employee.getEmployeeId() + "\n" +
                    "Name: " + employee.getName() + "\n" +
                    "Annual Salary: $" + employee.getAnnualSalary() + "\n" +
                    "Monthly Pay: $" + String.format("%.2f", employee.calculatePay()));
        }

        else if (employeeType.equals("Commission")) {
            double sales = Double.parseDouble(tfField1.getText());
            double commissionRate = Double.parseDouble(tfField2.getText());

            CommissionEmployee employee = new CommissionEmployee(id, name, sales, commissionRate);

            lblResult.setText("Commission Employee\n" +
                    "Employee ID: " + employee.getEmployeeId() + "\n" +
                    "Name: " + employee.getName() + "\n" +
                    "Sales: $" + employee.getSales() + "\n" +
                    "Commission Rate: " + employee.getCommissionRate() + "%\n" +
                    "Total Pay: $" + String.format("%.2f", employee.calculatePay()));
        }

        else {
            lblResult.setText("Please choose an employee type.");
        }
    }

    catch (NumberFormatException ex) {
        lblResult.setText("Please enter valid numbers.");
    }
});

        VBox root = new VBox(10, title, typeLabel, typeBox, new Label("Employee ID:"), tfId, new Label("Employee Name:"), tfName, lblField1, tfField1, lblField2, tfField2, btnCalculate, lblResult);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 450, 600);

        stage.setTitle("Employee Payroll System");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}