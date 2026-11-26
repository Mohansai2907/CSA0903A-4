import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

class FeeService {
    public String pay(String regNo, String amountText) {
        if (regNo.trim().isEmpty() || amountText.trim().isEmpty())
            return "Enter register number and amount.";
        try {
            double amount = Double.parseDouble(amountText);
            if (amount <= 0) return "Amount must be greater than zero.";

            // Demo payment. Replace this section with JDBC payment logic if required.
            return "Payment successful: Rs. " + amount;
        } catch (NumberFormatException ex) {
            return "Enter a valid amount.";
        }
    }
}

public class FeeWindow extends Frame {
    private final TextField regNo = new TextField(15);
    private final TextField amount = new TextField(15);
    private final Label status = new Label("Enter fee details.");
    private final FeeService service = new FeeService();

    public FeeWindow() {
        super("Student Fee Payment");
        setLayout(new GridLayout(4, 2, 8, 8));
        add(new Label("Register Number:")); add(regNo);
        add(new Label("Amount:")); add(amount);

        Button pay = new Button("Pay");
        Button clear = new Button("Clear");
        Button receipt = new Button("Receipt");
        add(pay); add(clear); add(receipt); add(status);

        pay.addActionListener(e ->
            status.setText(service.pay(regNo.getText(), amount.getText())));
        clear.addActionListener(e -> {
            regNo.setText(""); amount.setText(""); status.setText("Cleared.");
        });
        receipt.addActionListener(e ->
            JOptionPane.showMessageDialog(this, status.getText(), "Receipt",
                                          JOptionPane.INFORMATION_MESSAGE));

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setSize(430, 180);
        setVisible(true);
    }

    public static void main(String[] args) {
        new FeeWindow();
    }
}
