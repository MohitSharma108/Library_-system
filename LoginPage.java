import javax.swing.*;
import java.awt.*;

public class LoginPage extends JFrame {
    JTextField user;
    JPasswordField pass;

    LoginPage() {
        setTitle("Library Login");
        setSize(920, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel root = LibraryUI.createContentPanel();
        root.setLayout(new GridLayout(1, 2, 18, 0));
        setContentPane(root);

        JPanel hero = LibraryUI.createGradientPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(BorderFactory.createEmptyBorder(34, 34, 34, 34));

        JLabel heroIcon = LibraryUI.createIconBadge("login");
        heroIcon.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel heroTitle = LibraryUI.createHeroTitle("Library Nexus");
        heroTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel heroSubtitle = LibraryUI.createHeroSubtitle(
            "<html>Manage books with cleaner workflows, quicker actions, and a more polished desktop experience.</html>"
        );
        heroSubtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel statCard = LibraryUI.createCardPanel();
        statCard.setOpaque(false);
        statCard.setMaximumSize(new Dimension(320, 110));
        statCard.setLayout(new BoxLayout(statCard, BoxLayout.Y_AXIS));
        JLabel statTitle = new JLabel("Admin Access");
        statTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        statTitle.setForeground(Color.WHITE);
        JLabel statText = new JLabel("<html>Use your credentials to open the dashboard and control search, issue, return, and live book views.</html>");
        statText.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statText.setForeground(new Color(232, 239, 255));
        statCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(255, 255, 255, 60), 1, true),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        statCard.setBackground(new Color(255, 255, 255, 18));
        statCard.add(statTitle);
        statCard.add(Box.createVerticalStrut(8));
        statCard.add(statText);

        hero.add(heroIcon);
        hero.add(Box.createVerticalStrut(26));
        hero.add(heroTitle);
        hero.add(Box.createVerticalStrut(10));
        hero.add(heroSubtitle);
        hero.add(Box.createVerticalStrut(30));
        hero.add(statCard);

        JPanel loginCard = LibraryUI.createCardPanel();
        loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
        loginCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(LibraryUI.BORDER, 1, true),
            BorderFactory.createEmptyBorder(28, 28, 28, 28)
        ));

        JLabel title = LibraryUI.createTitle("Welcome Back");
        JLabel subtitle = LibraryUI.createSubtitle("Sign in to continue to the library dashboard.");
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(LibraryUI.LABEL_FONT);
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(LibraryUI.LABEL_FONT);

        user = LibraryUI.createTextField(24);
        pass = LibraryUI.createPasswordField(24);

        JButton login = LibraryUI.createPrimaryButton("Login", "login");
        login.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel hint = LibraryUI.createSubtitle("Current demo login: admin / 1234");

        loginCard.add(title);
        loginCard.add(Box.createVerticalStrut(6));
        loginCard.add(subtitle);
        loginCard.add(Box.createVerticalStrut(24));
        loginCard.add(usernameLabel);
        loginCard.add(Box.createVerticalStrut(8));
        loginCard.add(user);
        loginCard.add(Box.createVerticalStrut(16));
        loginCard.add(passwordLabel);
        loginCard.add(Box.createVerticalStrut(8));
        loginCard.add(pass);
        loginCard.add(Box.createVerticalStrut(20));
        loginCard.add(login);
        loginCard.add(Box.createVerticalStrut(16));
        loginCard.add(hint);

        JPanel rightWrap = new JPanel(new GridBagLayout());
        rightWrap.setOpaque(false);
        rightWrap.add(loginCard);

        root.add(hero);
        root.add(rightWrap);

        login.addActionListener(e -> {
            if (user.getText().equals("admin") && String.valueOf(pass.getPassword()).equals("1234")) {
                new Dashboard();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });

        LibraryUI.revealComponents(heroIcon, heroTitle, heroSubtitle, statCard, title, subtitle, usernameLabel, user, passwordLabel, pass, login, hint);
        setVisible(true);
    }
}
