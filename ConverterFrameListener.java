import java.awt.*;
import java.awt.event.*;

public class ConverterFrameListener extends Frame implements ActionListener {
    TextField amount = new TextField(10);
    Choice target = new Choice();
    Label result = new Label("Result");
    Button convert = new Button("Convert");

    public ConverterFrameListener() {
        super("Converter - Frame Listener");
        setLayout(new FlowLayout());
        target.add("USD"); target.add("EUR");
        add(new Label("INR:")); add(amount); add(target); add(convert); add(result);
        convert.addActionListener(this);
        amount.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });
        setSize(350, 150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) { convertAmount(); }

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

    public static void main(String[] args) { new ConverterFrameListener(); }
}
