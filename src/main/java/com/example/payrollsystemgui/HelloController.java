package com.example.payrollsystemgui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;

// Add these missing imports
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class HelloController {
    @FXML private TextField tfEmployerName;
    @FXML private TextField tfEmpRef;
    @FXML private TextField tfEmpName;
    @FXML private TextField tfEmpAddress;
    @FXML private TextField tfPostCode;
    @FXML private TextField tfICW;             // Inner City Weighting
    @FXML private TextField tfBasicSalary;
    @FXML private TextField tfOvertime;
    @FXML private TextField tfGrossPay;
    @FXML private TextField tfPensionablePay;
    @FXML private TextField tfNetPay;

    // RIGHT SECTION (Pay + Deductions)
    @FXML private TextField tfPayDate;
    @FXML private ComboBox<String> cbTaxPeriod;
    @FXML private ComboBox<String> cbTaxCode;
    @FXML private ComboBox<String> cbNICode;
    @FXML private TextField tfNINumber;
    @FXML private TextField tfTax;
    @FXML private TextField tfPension;
    @FXML private TextField tfStudentLoan;
    @FXML private TextField tfNIPayment;
    @FXML private TextField tfTaxablePay;
    @FXML private TextField tfDeductions;

    // PAYSLIP AREA + BUTTONS
    @FXML private TextArea taPayslip;
    @FXML private Button btnNetWages;
    @FXML private Button btnPaySlip;
    @FXML private Button btnReset;
    @FXML private Button btnExit;
    @FXML private Button btnSave;

    @FXML
    private void initialize() {
        cbTaxPeriod.getItems().addAll(
                "1", "2", "3", "4", "5", "6",
                "7", "8", "9", "10", "11", "12"
        );

        cbTaxPeriod.setPromptText("Select Period");

        cbTaxCode.getItems().addAll(
                "1257L", "BR", "D0", "D1", "NT"
        );
        cbTaxCode.setPromptText("Select Tax Code");

        cbNICode.getItems().addAll(
                "A", "B", "C", "H", "J", "M", "Z"
        );
        cbNICode.setPromptText("Select NI Code");
    }

    @FXML
    private void handleNetWages() {
        // This method calculates Gross Pay, Deductions, and Net Pay based on input fields.

        double basicSalary   = parseDoubleSafe(tfBasicSalary.getText());
        double overtime      = parseDoubleSafe(tfOvertime.getText());
        double icw           = parseDoubleSafe(tfICW.getText());// Inner City Weighting
        double tax           = parseDoubleSafe(tfTax.getText());
        double pension       = parseDoubleSafe(tfPension.getText());
        double studentLoan   = parseDoubleSafe(tfStudentLoan.getText());
        double niPayment     = parseDoubleSafe(tfNIPayment.getText());

        // Gross = basic + overtime + inner city weighting
        double grossPay = basicSalary + overtime + icw;

        // Deductions = tax + pension + student loan + national insurance
        double totalDeductions = tax + pension + studentLoan + niPayment;

        // Net Pay = Gross Pay - Total Deductions
        double netPay = grossPay - totalDeductions;

        tfGrossPay.setText(String.format("%.2f", grossPay));
        tfDeductions.setText(String.format("%.2f", totalDeductions));
        tfNetPay.setText(String.format("%.2f", netPay));
        tfTaxablePay.setText(String.format("%.2f", grossPay)); // optional placeholder
        tfPensionablePay.setText(String.format("%.2f", grossPay)); // optional placeholder
    }
    @FXML
    private void handleExit(){
        Platform.exit();
    }
    @FXML
    private void handleReset(){
        // Clear left section text fields
        tfEmployerName.setText("");
        tfEmpRef.setText("");
        tfEmpName.setText("");
        tfEmpAddress.setText("");
        tfPostCode.setText("");
        tfICW.setText("");
        tfBasicSalary.setText("");
        tfOvertime.setText("");
        tfGrossPay.setText("");
        tfPensionablePay.setText("");
        tfNetPay.setText("");

        // Clear right section text fields
        tfPayDate.setText("");
        tfNINumber.setText("");
        tfTax.setText("");
        tfPension.setText("");
        tfStudentLoan.setText("");
        tfNIPayment.setText("");
        tfTaxablePay.setText("");
        tfDeductions.setText("");

        // Clear combo boxes
        cbTaxPeriod.setValue(null);
        cbTaxCode.setValue(null);
        cbNICode.setValue(null);

        // Clear payslip text area
        taPayslip.setText("");
    }
    @FXML
    private void handlePayslip(){
        // Retrieve all input values
        String employerName = tfEmployerName.getText();
        String empRef = tfEmpRef.getText();
        String empName = tfEmpName.getText();
        String empAddress = tfEmpAddress.getText();
        String postCode = tfPostCode.getText();
        String payDate = tfPayDate.getText();
        String taxPeriod = cbTaxPeriod.getValue();
        String taxCode = cbTaxCode.getValue();
        String niCode = cbNICode.getValue();
        String niNumber = tfNINumber.getText();

        double basicSalary = parseDoubleSafe(tfBasicSalary.getText());
        double overtime = parseDoubleSafe(tfOvertime.getText());
        double icw = parseDoubleSafe(tfICW.getText());
        double grossPay = parseDoubleSafe(tfGrossPay.getText());
        double pensionablePay = parseDoubleSafe(tfPensionablePay.getText());
        double taxablePay = parseDoubleSafe(tfTaxablePay.getText());
        double tax = parseDoubleSafe(tfTax.getText());
        double pension = parseDoubleSafe(tfPension.getText());
        double studentLoan = parseDoubleSafe(tfStudentLoan.getText());
        double niPayment = parseDoubleSafe(tfNIPayment.getText());
        double deductions = parseDoubleSafe(tfDeductions.getText());
        double netPay = parseDoubleSafe(tfNetPay.getText());

        // Build Payslip text
        StringBuilder Payslip = new StringBuilder();
        Payslip.append("═══════════════════════════════════════════════════════════════\n");
        Payslip.append("                         Payslip                               \n");
        Payslip.append("═══════════════════════════════════════════════════════════════\n\n");

        Payslip.append("EMPLOYER DETAILS:\n");
        Payslip.append("  Employer Name: ").append(employerName).append("\n");
        Payslip.append("  Employee Ref:  ").append(empRef).append("\n\n");

        Payslip.append("EMPLOYEE DETAILS:\n");
        Payslip.append("  Name:          ").append(empName).append("\n");
        Payslip.append("  Address:       ").append(empAddress).append("\n");
        Payslip.append("  Post Code:     ").append(postCode).append("\n");
        Payslip.append("  NI Number:     ").append(niNumber).append("\n");
        Payslip.append("  NI Code:       ").append(niCode != null ? niCode : "N/A").append("\n\n");

        Payslip.append("PAY PERIOD:\n");
        Payslip.append("  Pay Date:      ").append(payDate).append("\n");
        Payslip.append("  Tax Period:    ").append(taxPeriod != null ? taxPeriod : "N/A").append("\n");
        Payslip.append("  Tax Code:      ").append(taxCode != null ? taxCode : "N/A").append("\n\n");

        Payslip.append("───────────────────────────────────────────────────────────────\n");
        Payslip.append("PAYMENT BREAKDOWN:\n");
        Payslip.append("───────────────────────────────────────────────────────────────\n");
        Payslip.append(String.format("  Basic Salary:           £%,10.2f\n", basicSalary));
        Payslip.append(String.format("  Overtime:               £%,10.2f\n", overtime));
        Payslip.append(String.format("  Inner City Weighting:   £%,10.2f\n", icw));
        Payslip.append("                          ─────────────\n");
        Payslip.append(String.format("  Gross Pay:              £%,10.2f\n\n", grossPay));

        Payslip.append("───────────────────────────────────────────────────────────────\n");
        Payslip.append("DEDUCTIONS:\n");
        Payslip.append("───────────────────────────────────────────────────────────────\n");
        Payslip.append(String.format("  Tax:                    £%,10.2f\n", tax));
        Payslip.append(String.format("  Pension:                £%,10.2f\n", pension));
        Payslip.append(String.format("  Student Loan:           £%,10.2f\n", studentLoan));
        Payslip.append(String.format("  National Insurance:     £%,10.2f\n", niPayment));
        Payslip.append("                          ─────────────\n");
        Payslip.append(String.format("  Total Deductions:       £%,10.2f\n\n", deductions));

        Payslip.append("═══════════════════════════════════════════════════════════════\n");
        Payslip.append(String.format("  Taxable Pay:            £%,10.2f\n", taxablePay));
        Payslip.append(String.format("  Pensionable Pay:        £%,10.2f\n", pensionablePay));
        Payslip.append(String.format("  NET PAY:                £%,10.2f\n", netPay));
        Payslip.append("═══════════════════════════════════════════════════════════════\n");

        // Display in text area
        taPayslip.setText(Payslip.toString());
    }

    @FXML
    private void handleSaveToDatabase() {
        System.out.println("Save button clicked...");

        if (tfEmpName.getText().isEmpty()) {
            taPayslip.setText("PLEASE ENTER A NAME FIRST");
            return;
        }

        String sql = """
            INSERT INTO payroll_records (
                employee_ref, employer_name, employee_name, employee_address, post_code,
                inner_city_weighting, basic_salary, overtime, gross_pay, pensionable_pay, net_pay,
                pay_date, tax_period, tax_code, ni_code, ni_number,
                tax_amount, pension_deduction, student_loan, ni_payment, taxable_pay, total_deductions
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = databaseconnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // --- Employee Information ---
            pstmt.setString(1, tfEmpRef.getText());
            pstmt.setString(2, tfEmployerName.getText());
            pstmt.setString(3, tfEmpName.getText());
            pstmt.setString(4, tfEmpAddress.getText());
            pstmt.setString(5, tfPostCode.getText());

            // --- Pay Details ---
            pstmt.setDouble(6, parseDoubleSafe(tfICW.getText()));
            pstmt.setDouble(7, parseDoubleSafe(tfBasicSalary.getText()));
            pstmt.setDouble(8, parseDoubleSafe(tfOvertime.getText()));
            pstmt.setDouble(9, parseDoubleSafe(tfGrossPay.getText()));
            pstmt.setDouble(10, parseDoubleSafe(tfPensionablePay.getText()));
            pstmt.setDouble(11, parseDoubleSafe(tfNetPay.getText().replace("£", "").replace(",", "")));

            // --- Tax and Deductions (Combo Boxes & Fields) ---
            pstmt.setString(12, tfPayDate.getText());
            pstmt.setString(13, cbTaxPeriod.getValue());
            pstmt.setString(14, cbTaxCode.getValue());
            pstmt.setString(15, cbNICode.getValue());
            pstmt.setString(16, tfNINumber.getText());
            
            pstmt.setDouble(17, parseDoubleSafe(tfTax.getText()));
            pstmt.setDouble(18, parseDoubleSafe(tfPension.getText()));
            pstmt.setDouble(19, parseDoubleSafe(tfStudentLoan.getText()));
            pstmt.setDouble(20, parseDoubleSafe(tfNIPayment.getText()));
            pstmt.setDouble(21, parseDoubleSafe(tfTaxablePay.getText()));
            pstmt.setDouble(22, parseDoubleSafe(tfDeductions.getText()));

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                taPayslip.setText("SUCCESS! Full payroll record saved to MySQL.");
                System.out.println("Full record inserted for Ref: " + tfEmpRef.getText());
            }

        } catch (SQLException e) {
            System.err.println("DATABASE ERROR: " + e.getMessage());
            e.printStackTrace();
            taPayslip.setText("DATABASE ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("SYSTEM ERROR: " + e.getMessage());
            taPayslip.setText("SYSTEM ERROR: " + e.getMessage());
        }
    }

    private double parseDoubleSafe(String text) {
        try {
            return Double.parseDouble(text.trim());
        } catch (Exception e) {
            return 0.0;
        }
    }
}
