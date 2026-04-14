import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class DeleteBook extends JFrame {
    JComboBox<BookItem> bookDropdown;
    JTextArea info;

    DeleteBook() {
        setTitle("Delete Book");
        setSize(560, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel root = LibraryUI.createContentPanel();
        root.setLayout(new BorderLayout(0, 16));
        setContentPane(root);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(LibraryUI.createTitle("Delete Book"));
        header.add(Box.createVerticalStrut(4));
        header.add(LibraryUI.createSubtitle("Select an existing book from the dropdown to remove it safely."));
        root.add(header, BorderLayout.NORTH);

        JPanel card = LibraryUI.createCardPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        root.add(card, BorderLayout.CENTER);

        JLabel label = new JLabel("Existing Books");
        label.setFont(LibraryUI.LABEL_FONT);
        label.setForeground(LibraryUI.TEXT);
        card.add(label);
        card.add(Box.createVerticalStrut(8));

        bookDropdown = LibraryUI.createBookDropdown();
        card.add(bookDropdown);
        card.add(Box.createVerticalStrut(16));

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        buttonRow.setOpaque(false);
        JButton deleteButton = LibraryUI.createPrimaryButton("Delete Book");
        JButton refresh = LibraryUI.createSecondaryButton("Refresh List");
        buttonRow.add(deleteButton);
        buttonRow.add(Box.createHorizontalStrut(10));
        buttonRow.add(refresh);
        card.add(buttonRow);
        card.add(Box.createVerticalStrut(16));

        info = LibraryUI.createInfoArea(6, 34);
        info.setText("Choose a book from the list and delete it without typing errors.");
        card.add(LibraryUI.wrap(info));

        deleteButton.addActionListener(e -> deleteBook());
        refresh.addActionListener(e -> refreshBooks());

        refreshBooks();
        setVisible(true);
    }

    private void deleteBook() {
        BookItem selectedBook = (BookItem) bookDropdown.getSelectedItem();
        if (selectedBook == null) {
            JOptionPane.showMessageDialog(this, "No book found to delete.");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Delete \"" + selectedBook.getName() + "\" by " + selectedBook.getAuthor() + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        Connection con = DBConnection.getConnection();
        if (con == null) {
            return;
        }

        try (PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?")) {
            ps.setInt(1, selectedBook.getId());
            int rows = ps.executeUpdate();

            if (rows > 0) {
                info.setText("Book deleted successfully.\n\n"
                    + "ID: " + selectedBook.getId()
                    + "\nName: " + selectedBook.getName()
                    + "\nAuthor: " + selectedBook.getAuthor());
                JOptionPane.showMessageDialog(this, "Book deleted successfully.");
                refreshBooks();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Unable to delete book.\n" + ex.getMessage());
        }
    }

    private void refreshBooks() {
        BookRepository.loadBooksInto(bookDropdown, false, false);
        if (bookDropdown.getItemCount() == 0) {
            info.setText("No books are available in the library yet.");
        }
    }
}
