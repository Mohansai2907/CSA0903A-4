import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class EventRegistrationApp extends JFrame {
    // Change these details to match your MySQL setup.
    private static final String URL = "jdbc:mysql://localhost:3306/campus_events";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    private final JTextField studentId = new JTextField(10);
    private final JTextField studentName = new JTextField(15);
    private final JComboBox<String> event =
        new JComboBox<>(new String[]{"Cultural Fest", "Sports Day", "Tech Fest"});
    private final DefaultTableModel model =
        new DefaultTableModel(new String[]{"ID", "Student", "Event"}, 0);
    private final JTable table = new JTable(model);
    private final JComboBox<String> filter =
        new JComboBox<>(new String[]{"All", "Cultural Fest", "Sports Day", "Tech Fest"});

    public EventRegistrationApp() {
        super("Campus Event Registration");
        setLayout(new BorderLayout(8, 8));

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("File");
        JMenuItem refresh = new JMenuItem("Refresh");
        JMenuItem exit = new JMenuItem("Exit");
        refresh.addActionListener(e -> loadRegistrations());
        exit.addActionListener(e -> dispose());
        menu.add(refresh); menu.add(exit); menuBar.add(menu);
        setJMenuBar(menuBar);

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("Student ID:")); form.add(studentId);
        form.add(new JLabel("Name:")); form.add(studentName);
        form.add(new JLabel("Event:")); form.add(event);
        JButton register = new JButton("Register");
        form.add(register);
        add(form, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout());
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton filterButton = new JButton("Filter");
        filterPanel.add(new JLabel("Event:"));
        filterPanel.add(filter);
        filterPanel.add(filterButton);
        center.add(filterPanel, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        register.addActionListener(e -> registerStudent());
        filterButton.addActionListener(e -> loadRegistrations());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 450);
        setLocationRelativeTo(null);
        loadRegistrations();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private void registerStudent() {
        String id = studentId.getText().trim();
        String name = studentName.getText().trim();
        String selectedEvent = (String) event.getSelectedItem();

        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter student ID and name.");
            return;
        }

        SwingWorker<Boolean, Void> worker = new SwingWorker<>() {
            protected Boolean doInBackground() throws Exception {
                String sql = "INSERT INTO registrations(student_id, student_name, event_name) VALUES(?,?,?)";
                try (Connection c = connect();
                     PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setString(1, id);
                    ps.setString(2, name);
                    ps.setString(3, selectedEvent);
                    ps.executeUpdate();
                    return true;
                }
            }

            protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(EventRegistrationApp.this, "Registration successful.");
                    loadRegistrations();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(EventRegistrationApp.this,
                        "Registration failed. Student may already be registered for this event.\n" +
                        ex.getMessage());
                }
            }
        };
        worker.execute();
    }

    private void loadRegistrations() {
        SwingWorker<Vector<Vector<Object>>, Void> worker = new SwingWorker<>() {
            protected Vector<Vector<Object>> doInBackground() throws Exception {
                Vector<Vector<Object>> rows = new Vector<>();
                String selected = (String) filter.getSelectedItem();
                String sql = "SELECT student_id, student_name, event_name FROM registrations";
                if (selected != null && !selected.equals("All"))
                    sql += " WHERE event_name=?";
                sql += " ORDER BY student_id";

                try (Connection c = connect();
                     PreparedStatement ps = c.prepareStatement(sql)) {
                    if (selected != null && !selected.equals("All"))
                        ps.setString(1, selected);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            Vector<Object> row = new Vector<>();
                            row.add(rs.getString(1));
                            row.add(rs.getString(2));
                            row.add(rs.getString(3));
                            rows.add(row);
                        }
                    }
                }
                return rows;
            }

            protected void done() {
                try {
                    model.setRowCount(0);
                    for (Vector<Object> row : get()) model.addRow(row);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(EventRegistrationApp.this,
                        "Could not load data. Check database settings and table.\n" + ex.getMessage());
                }
            }
        };
        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EventRegistrationApp().setVisible(true));
    }
}
