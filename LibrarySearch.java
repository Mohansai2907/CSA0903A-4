import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LibrarySearch extends JFrame {
    private final JTextField searchField = new JTextField(20);
    private final JComboBox<String> category =
        new JComboBox<>(new String[]{"All", "Books", "Journals", "Authors"});
    private final JTextArea results = new JTextArea();
    private final JLabel status = new JLabel("Ready");

    public LibrarySearch() {
        super("Campus Library Search");
        setLayout(new BorderLayout(8, 8));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search:"));
        top.add(searchField);
        top.add(category);
        JButton search = new JButton("Search");
        top.add(search);
        add(top, BorderLayout.NORTH);

        results.setEditable(false);
        add(new JScrollPane(results), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.add(new JButton("Prev"));
        bottom.add(new JButton("Next"));
        bottom.add(new JButton("Reserve"));
        add(bottom, BorderLayout.SOUTH);

        search.addActionListener(e -> {
            String word = searchField.getText().trim();
            if (word.isEmpty()) {
                status.setText("Enter a search word.");
                return;
            }
            results.setText("Search: " + word + "\nCategory: " +
                            category.getSelectedItem() +
                            "\nNo database connected. Demo result.");
            status.setText("Search completed.");
        });

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(this.getContentPane().getComponent(0), BorderLayout.NORTH);
        // Status is placed in a separate bottom strip.
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.add(status);
        // Rebuild the frame content to keep results expandable.
        removeAll();
        setLayout(new BorderLayout(8, 8));
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(results), BorderLayout.CENTER);
        JPanel south = new JPanel(new BorderLayout());
        south.add(bottom, BorderLayout.NORTH);
        south.add(statusPanel, BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibrarySearch().setVisible(true));
    }
}
