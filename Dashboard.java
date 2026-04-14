import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    Dashboard() {
        setTitle("Dashboard");
        setSize(980, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = LibraryUI.createContentPanel();
        root.setLayout(new BorderLayout(0, 20));
        setContentPane(root);

        JPanel hero = LibraryUI.createGradientPanel();
        hero.setLayout(new BorderLayout(18, 0));
        hero.setBorder(BorderFactory.createEmptyBorder(26, 28, 26, 28));

        JPanel heroText = new JPanel();
        heroText.setOpaque(false);
        heroText.setLayout(new BoxLayout(heroText, BoxLayout.Y_AXIS));
        JLabel badge = LibraryUI.createIconBadge("view");
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel title = LibraryUI.createHeroTitle("Library Dashboard");
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel subtitle = LibraryUI.createHeroSubtitle(
            "<html>Fast book operations, partial search, live table refresh, and safer dropdown-based actions.</html>"
        );
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        heroText.add(badge);
        heroText.add(Box.createVerticalStrut(18));
        heroText.add(title);
        heroText.add(Box.createVerticalStrut(10));
        heroText.add(subtitle);

        JPanel miniStats = new JPanel(new GridLayout(1, 2, 10, 0));
        miniStats.setOpaque(false);
        miniStats.add(createMiniStat("Live Updates", "Book table refreshes automatically."));
        miniStats.add(createMiniStat("Safer Actions", "Issue, return, and delete use dropdowns."));

        hero.add(heroText, BorderLayout.CENTER);
        hero.add(miniStats, BorderLayout.SOUTH);
        root.add(hero, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 3, 16, 16));
        grid.setOpaque(false);
        root.add(grid, BorderLayout.CENTER);

        JButton add = LibraryUI.createActionCard("Add Book", "Create a new book record and block duplicates.", "add");
        JButton delete = LibraryUI.createActionCard("Delete Book", "Remove an existing book using a safe dropdown.", "delete");
        JButton search = LibraryUI.createActionCard("Search Books", "Find books with partial title matching.", "search");
        JButton issue = LibraryUI.createActionCard("Issue Book", "Select an available book and issue it quickly.", "issue");
        JButton ret = LibraryUI.createActionCard("Return Book", "Select an issued book and mark it available.", "return");
        JButton view = LibraryUI.createActionCard("View Books", "Open the live table with automatic refresh.", "view");

        grid.add(add);
        grid.add(delete);
        grid.add(search);
        grid.add(issue);
        grid.add(ret);
        grid.add(view);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        JLabel footerText = LibraryUI.createSubtitle("Everything is one click away from here.");
        JButton logout = LibraryUI.createSecondaryButton("Logout");
        logout.setIcon(UIManager.getIcon("InternalFrame.closeIcon"));
        footer.add(footerText, BorderLayout.WEST);
        footer.add(logout, BorderLayout.EAST);
        root.add(footer, BorderLayout.SOUTH);

        add.addActionListener(e -> new AddBook());
        delete.addActionListener(e -> new DeleteBook());
        search.addActionListener(e -> new SearchBook());
        issue.addActionListener(e -> new IssueBook());
        ret.addActionListener(e -> new ReturnBook());
        view.addActionListener(e -> new ViewBooks());
        logout.addActionListener(e -> {
            new LoginPage();
            dispose();
        });

        LibraryUI.revealComponents(badge, title, subtitle, add, delete, search, issue, ret, view, footerText, logout);
        setVisible(true);
    }

    private JPanel createMiniStat(String title, String text) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
            BorderFactory.createEmptyBorder(12, 14, 12, 14)
        ));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(Color.WHITE);

        JLabel textLabel = new JLabel("<html><body style='width:180px'>" + text + "</body></html>");
        textLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        textLabel.setForeground(new Color(232, 239, 255));

        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(4));
        panel.add(textLabel);
        return panel;
    }
}
