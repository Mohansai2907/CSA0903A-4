import java.awt.*;
import java.awt.event.*;

public class ConverterInnerClass extends Frame {
    TextField amount = new TextField(10);
    Choice target = new Choice();
    Label result = new Label("Result");

    public ConverterInnerClass() {
        super("Converter - Inner Class");
        setLayout(new FlowLayout());
        target.add("USD"); target.add("EUR");
        Button convert = new Button("Convert");
        add(new Label("INR:")); add(amount); add(target); add(convert); add(result);
        ConvertHandler handler = new ConvertHandler();
        convert.addActionListener(handler);
        amount.addActionListener(handler);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setSize(350, 150);
        setVisible(true);
    }

    private class ConvertHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) { convertAmount(); }
    }

    private void convertAmount() {
        try {
            double value = Double.parseDouble(amount.getText());
            double rate = target.getSelectedItem().equals("USD") ? 0.012 : 0.011;
            String answer = String.format("%.2f %s", value * rate, target.getSelectedItem());
            result.setText(answer);
            javax.swing.JOptionPane.showMessageDialog(this, answer);
        } catch (NumberFormatException ex) {
            result.setText("Invalid amount");
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid amount");
        }
    }

    public static void main(String[] args) { new ConverterInnerClass(); }
}
