// Internship Dashboard Interface with Collaboration
// Uses Java interfaces for clean architecture and dashboard integration

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

// ==================== INTERFACES FOR COLLABORATION ====================

interface DashboardObserver {
    void onDataChanged();
    void updateStatistics(int students, int companies, int internships, int placement);
}

interface DataProvider {
    ArrayList<Student> getStudents();
    ArrayList<Company> getCompanies();
    ArrayList<Internship> getInternships();
    void notifyObservers();
}

interface StudentManager {
    void addStudent(Student student);
    void updateStudent(int index, Student student);
    void deleteStudent(int index);
    Student getStudent(int index);
}

interface CompanyManager {
    void addCompany(Company company);
    void updateCompany(int index, Company company);
    void deleteCompany(int index);
    Company getCompany(int index);
}

interface InternshipManager {
    void assignInternship(Internship internship);
    void deleteInternship(int index);
    Internship getInternship(int index);
}

// ==================== MAIN APPLICATION ====================

public class InternshipDashboardInterface extends JFrame implements DataProvider, StudentManager, CompanyManager, InternshipManager {
    
    // Data structures
    private final ArrayList<Student> students;
    private final ArrayList<Company> companies;
    private final ArrayList<Internship> internships;
    private final ArrayList<DashboardObserver> observers;
    
    // UI Components
    private StudentPanel studentPanel;
    private CompanyPanel companyPanel;
    private InternshipPanel internshipPanel;
    
    // Session management
    private String currentUser = null;
    private String currentUserType = null; // "STUDENT" or "ADMIN"
    
    // Admin credentials
    private static final String ADMIN_USERNAME = "927624bad012";
    private static final String ADMIN_PASSWORD = "927624bad012";
    
    public InternshipDashboardInterface() {
        students = new ArrayList<>();
        companies = new ArrayList<>();
        internships = new ArrayList<>();
        observers = new ArrayList<>();
        
        setTitle("Internship Management Portal");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Load sample data
        loadSampleData();
        
        // Show login page first
        showLoginPage();
    }
    
    private void showLoginPage() {
        getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        
        // Top section with logo and title
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.setBorder(BorderFactory.createEmptyBorder(40, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 0, 10, 0);
        
        // Logo placeholder (two small rectangles side by side)
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        logoPanel.setBackground(Color.WHITE);
        
        JPanel logo1 = new JPanel();
        logo1.setPreferredSize(new Dimension(40, 40));
        logo1.setBorder(BorderFactory.createLineBorder(new Color(41, 98, 255), 2));
        logo1.setBackground(Color.WHITE);
        
        JPanel logo2 = new JPanel();
        logo2.setPreferredSize(new Dimension(40, 40));
        logo2.setBorder(BorderFactory.createLineBorder(new Color(41, 98, 255), 2));
        logo2.setBackground(Color.WHITE);
        
        logoPanel.add(logo1);
        logoPanel.add(logo2);
        topPanel.add(logoPanel, gbc);
        
        // Main title
        gbc.gridy++;
        JLabel titleLabel = new JLabel("INTERNSHIP PORTAL", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setForeground(new Color(41, 98, 255));
        topPanel.add(titleLabel, gbc);
        
        // Subtitle
        gbc.gridy++;
        JLabel subtitleLabel = new JLabel("EMPOWERING EDUCATION", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        subtitleLabel.setForeground(new Color(41, 98, 255));
        topPanel.add(subtitleLabel, gbc);
        
        // Center panel with tabbed pane
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 40, 20));
        
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 16));
        tabbedPane.setPreferredSize(new Dimension(600, 350));
        tabbedPane.setBackground(Color.WHITE);
        
        // Student Login Tab
        JPanel studentLoginPanel = createStudentLoginPanel();
        tabbedPane.addTab("👤 Student", studentLoginPanel);
        
        // Admin Login Tab
        JPanel adminLoginPanel = createAdminLoginPanel();
        tabbedPane.addTab("👤 Admin", adminLoginPanel);
        
        // Style the tabs
        tabbedPane.setForeground(new Color(100, 100, 100));
        
        centerPanel.add(tabbedPane);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        revalidate();
        repaint();
    }
    
    private JPanel createStudentLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        // Student ID field with icon
        JPanel idPanel = new JPanel(new BorderLayout(10, 0));
        idPanel.setBackground(Color.WHITE);
        
        JLabel idIcon = new JLabel("👤");
        idIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        idIcon.setPreferredSize(new Dimension(60, 50));
        idIcon.setHorizontalAlignment(SwingConstants.CENTER);
        idIcon.setBackground(new Color(41, 98, 255));
        idIcon.setOpaque(true);
        idIcon.setForeground(Color.WHITE);
        
        JTextField studentUserField = new JTextField();
        studentUserField.setFont(new Font("Arial", Font.PLAIN, 16));
        studentUserField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        studentUserField.setPreferredSize(new Dimension(400, 50));
        
        // Set placeholder
        studentUserField.setForeground(Color.GRAY);
        studentUserField.setText("Student ID");
        studentUserField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (studentUserField.getText().equals("Student ID")) {
                    studentUserField.setText("");
                    studentUserField.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (studentUserField.getText().isEmpty()) {
                    studentUserField.setForeground(Color.GRAY);
                    studentUserField.setText("Student ID");
                }
            }
        });
        
        idPanel.add(idIcon, BorderLayout.WEST);
        idPanel.add(studentUserField, BorderLayout.CENTER);
        panel.add(idPanel, gbc);
        
        // Password field with icon
        gbc.gridy++;
        JPanel passPanel = new JPanel(new BorderLayout(10, 0));
        passPanel.setBackground(Color.WHITE);
        
        JLabel passIcon = new JLabel("🔒");
        passIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        passIcon.setPreferredSize(new Dimension(60, 50));
        passIcon.setHorizontalAlignment(SwingConstants.CENTER);
        passIcon.setBackground(new Color(41, 98, 255));
        passIcon.setOpaque(true);
        passIcon.setForeground(Color.WHITE);
        
        JPasswordField studentPassField = new JPasswordField();
        studentPassField.setFont(new Font("Arial", Font.PLAIN, 16));
        studentPassField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        studentPassField.setPreferredSize(new Dimension(400, 50));
        studentPassField.setEchoChar((char) 0);
        studentPassField.setForeground(Color.GRAY);
        studentPassField.setText("Password");
        
        studentPassField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(studentPassField.getPassword()).equals("Password")) {
                    studentPassField.setText("");
                    studentPassField.setEchoChar('•');
                    studentPassField.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (studentPassField.getPassword().length == 0) {
                    studentPassField.setEchoChar((char) 0);
                    studentPassField.setForeground(Color.GRAY);
                    studentPassField.setText("Password");
                }
            }
        });
        
        passPanel.add(passIcon, BorderLayout.WEST);
        passPanel.add(studentPassField, BorderLayout.CENTER);
        panel.add(passPanel, gbc);
        
        // Login button
        gbc.gridy++;
        gbc.insets = new Insets(25, 0, 15, 0);
        JButton loginBtn = new JButton("🔲 Login as Student");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.setBackground(new Color(41, 98, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setPreferredSize(new Dimension(470, 50));
        loginBtn.addActionListener(e -> {
            String username = studentUserField.getText().trim();
            if (!username.isEmpty() && !username.equals("Student ID")) {
                currentUser = username;
                currentUserType = "STUDENT";
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(this, "Please enter Student ID!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(loginBtn, gbc);
        
        return panel;
    }
    
    private JPanel createAdminLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.gridx = 0;
        gbc.gridy = 0;
        
        // Admin ID field with icon
        JPanel idPanel = new JPanel(new BorderLayout(10, 0));
        idPanel.setBackground(Color.WHITE);
        
        JLabel idIcon = new JLabel("👤");
        idIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        idIcon.setPreferredSize(new Dimension(60, 50));
        idIcon.setHorizontalAlignment(SwingConstants.CENTER);
        idIcon.setBackground(new Color(41, 98, 255));
        idIcon.setOpaque(true);
        idIcon.setForeground(Color.WHITE);
        
        JTextField adminUserField = new JTextField();
        adminUserField.setFont(new Font("Arial", Font.PLAIN, 16));
        adminUserField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        adminUserField.setPreferredSize(new Dimension(400, 50));
        
        // Set placeholder
        adminUserField.setForeground(Color.GRAY);
        adminUserField.setText("Student ID");
        adminUserField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (adminUserField.getText().equals("Student ID")) {
                    adminUserField.setText("");
                    adminUserField.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (adminUserField.getText().isEmpty()) {
                    adminUserField.setForeground(Color.GRAY);
                    adminUserField.setText("Student ID");
                }
            }
        });
        
        idPanel.add(idIcon, BorderLayout.WEST);
        idPanel.add(adminUserField, BorderLayout.CENTER);
        panel.add(idPanel, gbc);
        
        // Password field with icon
        gbc.gridy++;
        JPanel passPanel = new JPanel(new BorderLayout(10, 0));
        passPanel.setBackground(Color.WHITE);
        
        JLabel passIcon = new JLabel("🔒");
        passIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        passIcon.setPreferredSize(new Dimension(60, 50));
        passIcon.setHorizontalAlignment(SwingConstants.CENTER);
        passIcon.setBackground(new Color(41, 98, 255));
        passIcon.setOpaque(true);
        passIcon.setForeground(Color.WHITE);
        
        JPasswordField adminPassField = new JPasswordField();
        adminPassField.setFont(new Font("Arial", Font.PLAIN, 16));
        adminPassField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        adminPassField.setPreferredSize(new Dimension(400, 50));
        adminPassField.setEchoChar((char) 0);
        adminPassField.setForeground(Color.GRAY);
        adminPassField.setText("Password");
        
        adminPassField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(adminPassField.getPassword()).equals("Password")) {
                    adminPassField.setText("");
                    adminPassField.setEchoChar('•');
                    adminPassField.setForeground(Color.BLACK);
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (adminPassField.getPassword().length == 0) {
                    adminPassField.setEchoChar((char) 0);
                    adminPassField.setForeground(Color.GRAY);
                    adminPassField.setText("Password");
                }
            }
        });
        
        passPanel.add(passIcon, BorderLayout.WEST);
        passPanel.add(adminPassField, BorderLayout.CENTER);
        panel.add(passPanel, gbc);
        
        // Login button
        gbc.gridy++;
        gbc.insets = new Insets(25, 0, 15, 0);
        JButton loginBtn = new JButton("🔲 Login as Student");
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.setBackground(new Color(41, 98, 255));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFocusPainted(false);
        loginBtn.setBorderPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.setPreferredSize(new Dimension(470, 50));
        loginBtn.addActionListener(e -> {
            String username = adminUserField.getText().trim();
            String password = String.valueOf(adminPassField.getPassword());
            
            if (!username.equals("Student ID") && !password.equals("Password") &&
                username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)) {
                currentUser = "ADMIN";
                currentUserType = "ADMIN";
                showMainMenu();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid admin credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                adminPassField.setEchoChar((char) 0);
                adminPassField.setForeground(Color.GRAY);
                adminPassField.setText("Password");
            }
        });
        panel.add(loginBtn, gbc);
        
        return panel;
    }
    
    private void showMainMenu() {
        getContentPane().removeAll();
        
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        mainPanel.setBackground(new Color(240, 248, 255));
        
        // Title
        JLabel titleLabel = new JLabel("--- Internship Management Portal ---", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(25, 25, 112));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 30, 0));
        
        // Menu Panel
        JPanel menuPanel = new JPanel(new GridLayout(5, 1, 15, 15));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(40, 150, 40, 150));
        menuPanel.setBackground(new Color(240, 248, 255));
        
        JButton btn1 = createMainMenuButton("1. Register Student", new Color(52, 152, 219));
        JButton btn2 = createMainMenuButton("2. List Internships", new Color(46, 204, 113));
        JButton btn3 = createMainMenuButton("3. Apply for Internship", new Color(155, 89, 182));
        JButton btn4 = createMainMenuButton("4. View Applications", new Color(241, 196, 15));
        JButton btn5 = createMainMenuButton("5. Exit", new Color(231, 76, 60));
        
        btn1.addActionListener(e -> showRegisterStudent());
        btn2.addActionListener(e -> showListInternships());
        btn3.addActionListener(e -> showApplyForInternship());
        btn4.addActionListener(e -> showViewApplications());
        btn5.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "Are you sure you want to exit?", "Confirm Exit", 
                JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        
        menuPanel.add(btn1);
        menuPanel.add(btn2);
        menuPanel.add(btn3);
        menuPanel.add(btn4);
        menuPanel.add(btn5);
        
        // Footer
        JLabel footerLabel = new JLabel("Choose an option:", SwingConstants.CENTER);
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        footerLabel.setForeground(new Color(100, 100, 100));
        
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(menuPanel, BorderLayout.CENTER);
        mainPanel.add(footerLabel, BorderLayout.SOUTH);
        
        add(mainPanel);
        revalidate();
        repaint();
        
        // Add logout header if user is logged in
        if (currentUser != null) {
            mainPanel.add(createLogoutHeader(), BorderLayout.NORTH);
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));
        }
    }
    
    private JPanel createLogoutHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(240, 248, 255));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setBackground(new Color(240, 248, 255));
        
        String displayName = currentUserType != null && currentUserType.equals("ADMIN") ? "ADMIN" : "ARUL KUMARAN T";
        JLabel userLabel = new JLabel(displayName + " ▼");
        userLabel.setFont(new Font("Arial", Font.BOLD, 16));
        userLabel.setForeground(new Color(52, 152, 219));
        userLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        userLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                logout();
            }
        });
        
        rightPanel.add(userLabel);
        headerPanel.add(rightPanel, BorderLayout.EAST);
        
        return headerPanel;
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            currentUser = null;
            currentUserType = null;
            showLoginPage();
        }
    }
    
    private JButton createMainMenuButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 20));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
        
        return btn;
    }
    
    private void showRegisterStudent() {
        getContentPane().removeAll();
        
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        
        // Add logout header
        panel.add(createLogoutHeader(), BorderLayout.NORTH);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // Initialize student panel if needed
        if (studentPanel == null) {
            studentPanel = new StudentPanel(this);
        }
        
        // Add back button
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton backBtn = new JButton("⬅ Back to Main Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.addActionListener(e -> showMainMenu());
        topPanel.add(backBtn, BorderLayout.WEST);
        
        JLabel title = new JLabel("Register Student", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(52, 152, 219));
        topPanel.add(title, BorderLayout.CENTER);
        
        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(studentPanel, BorderLayout.CENTER);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        add(panel);
        revalidate();
        repaint();
    }
    
    private void showListInternships() {
        getContentPane().removeAll();
        
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        
        // Add logout header
        panel.add(createLogoutHeader(), BorderLayout.NORTH);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // Top panel with back button
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton backBtn = new JButton("⬅ Back to Main Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.addActionListener(e -> showMainMenu());
        topPanel.add(backBtn, BorderLayout.WEST);
        
        JLabel title = new JLabel("Available Internships", SwingConstants.CENTER); 
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(46, 204, 113));
        topPanel.add(title, BorderLayout.CENTER);
        
        // Create internship list table
        String[] columns = {"#", "Company", "Position", "Duration", "Stipend"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Add all internships
        for (int i = 0; i < internships.size(); i++) {
            Internship internship = internships.get(i);
            model.addRow(new Object[]{
                i + 1,
                internship.getCompanyName(),
                internship.getPosition(),
                internship.getDuration() + " months",
                internship.getStipend()
            });
        }
        
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(46, 204, 113));
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Info panel
        JPanel infoPanel = new JPanel();
        JLabel infoLabel = new JLabel("Total Internships Available: " + internships.size());
        infoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        infoPanel.add(infoLabel);
        
        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(infoPanel, BorderLayout.SOUTH);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        add(panel);
        revalidate();
        repaint();
    }
    
    private void showApplyForInternship() {
        getContentPane().removeAll();
        
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        
        // Add logout header
        panel.add(createLogoutHeader(), BorderLayout.NORTH);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // Initialize internship panel if needed
        if (internshipPanel == null) {
            internshipPanel = new InternshipPanel(this);
        }
        
        // Add back button
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton backBtn = new JButton("⬅ Back to Main Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.addActionListener(e -> showMainMenu());
        topPanel.add(backBtn, BorderLayout.WEST);
        
        JLabel title = new JLabel("Apply for Internship", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(155, 89, 182));
        topPanel.add(title, BorderLayout.CENTER);
        
        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(internshipPanel, BorderLayout.CENTER);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        add(panel);
        revalidate();
        repaint();
    }
    
    private void showViewApplications() {
        getContentPane().removeAll();
        
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        
        // Add logout header
        panel.add(createLogoutHeader(), BorderLayout.NORTH);
        
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        
        // Top panel with back button
        JPanel topPanel = new JPanel(new BorderLayout());
        JButton backBtn = new JButton("⬅ Back to Main Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.addActionListener(e -> showMainMenu());
        topPanel.add(backBtn, BorderLayout.WEST);
        
        JLabel title = new JLabel("Student Applications", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(241, 196, 15));
        topPanel.add(title, BorderLayout.CENTER);
        
        // Create applications table
        String[] columns = {"#", "Student Name", "Company", "Position", "Duration", "Stipend", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        // Add all applications
        for (int i = 0; i < internships.size(); i++) {
            Internship internship = internships.get(i);
            model.addRow(new Object[]{
                i + 1,
                internship.getStudentName(),
                internship.getCompanyName(),
                internship.getPosition(),
                internship.getDuration() + " months",
                internship.getStipend(),
                "✓ Approved"
            });
        }
        
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(30);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(241, 196, 15));
        table.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Info and stats panel
        JPanel bottomPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JLabel infoLabel = new JLabel("Total Applications: " + internships.size());
        infoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 5));
        statsPanel.add(createMiniStatCard("Students Placed", String.valueOf(internships.size()), new Color(46, 204, 113)));
        statsPanel.add(createMiniStatCard("Companies Hiring", String.valueOf(companies.size()), new Color(52, 152, 219)));
        int placementRate = !students.isEmpty() ? (internships.size() * 100 / students.size()) : 0;
        statsPanel.add(createMiniStatCard("Placement Rate", placementRate + "%", new Color(155, 89, 182)));
        
        bottomPanel.add(infoLabel);
        bottomPanel.add(statsPanel);
        
        contentPanel.add(topPanel, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        panel.add(contentPanel, BorderLayout.CENTER);
        
        add(panel);
        revalidate();
        repaint();
    }
    
    private JPanel createMiniStatCard(String label, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout(5, 5));
        card.setBackground(color);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        
        JLabel lblText = new JLabel(label, SwingConstants.CENTER);
        lblText.setFont(new Font("Arial", Font.BOLD, 12));
        lblText.setForeground(Color.WHITE);
        
        JLabel lblValue = new JLabel(value, SwingConstants.CENTER);
        lblValue.setFont(new Font("Arial", Font.BOLD, 24));
        lblValue.setForeground(Color.WHITE);
        
        card.add(lblText, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        
        return card;
    }
    
    // ==================== DATA PROVIDER IMPLEMENTATION ====================
    
    @Override
    public ArrayList<Student> getStudents() {
        return students;
    }
    
    @Override
    public ArrayList<Company> getCompanies() {
        return companies;
    }
    
    @Override
    public ArrayList<Internship> getInternships() {
        return internships;
    }
    
    @Override
    public void notifyObservers() {
        int placementRate = !students.isEmpty() ? (internships.size() * 100 / students.size()) : 0;
        for (DashboardObserver observer : observers) {
            observer.updateStatistics(students.size(), companies.size(), internships.size(), placementRate);
        }
    }
    
    public void registerObserver(DashboardObserver observer) {
        observers.add(observer);
    }
    
    // ==================== STUDENT MANAGER IMPLEMENTATION ====================
    
    @Override
    public void addStudent(Student student) {
        students.add(student);
        notifyObservers();
    }
    
    @Override
    public void updateStudent(int index, Student student) {
        if (index >= 0 && index < students.size()) {
            students.set(index, student);
            notifyObservers();
        }
    }
    
    @Override
    public void deleteStudent(int index) {
        if (index >= 0 && index < students.size()) {
            students.remove(index);
            notifyObservers();
        }
    }
    
    @Override
    public Student getStudent(int index) {
        return (index >= 0 && index < students.size()) ? students.get(index) : null;
    }
    
    // ==================== COMPANY MANAGER IMPLEMENTATION ====================
    
    @Override
    public void addCompany(Company company) {
        companies.add(company);
        notifyObservers();
    }
    
    @Override
    public void updateCompany(int index, Company company) {
        if (index >= 0 && index < companies.size()) {
            companies.set(index, company);
            notifyObservers();
        }
    }
    
    @Override
    public void deleteCompany(int index) {
        if (index >= 0 && index < companies.size()) {
            companies.remove(index);
            notifyObservers();
        }
    }
    
    @Override
    public Company getCompany(int index) {
        return (index >= 0 && index < companies.size()) ? companies.get(index) : null;
    }
    
    // ==================== INTERNSHIP MANAGER IMPLEMENTATION ====================
    
    @Override
    public void assignInternship(Internship internship) {
        internships.add(internship);
        notifyObservers();
    }
    
    @Override
    public void deleteInternship(int index) {
        if (index >= 0 && index < internships.size()) {
            internships.remove(index);
            notifyObservers();
        }
    }
    
    @Override
    public Internship getInternship(int index) {
        return (index >= 0 && index < internships.size()) ? internships.get(index) : null;
    }
    
    // ==================== LOAD SAMPLE DATA ====================
    
    private void loadSampleData() {
        // Sample students
        addStudent(new Student("S001", "Rajesh Kumar", "rajesh.kumar@email.com", "9876543210", "Computer Science"));
        addStudent(new Student("S002", "Priya Sharma", "priya.sharma@email.com", "9876543211", "Information Technology"));
        addStudent(new Student("S003", "Amit Patel", "amit.patel@email.com", "9876543212", "Electronics"));
        addStudent(new Student("S004", "Sneha Reddy", "sneha.reddy@email.com", "9876543213", "Computer Applications"));
        
        // Sample companies
        addCompany(new Company("C001", "Infosys Limited", "Bangalore", "hr@infosys.com", "1800-123-4567"));
        addCompany(new Company("C002", "TCS", "Mumbai", "careers@tcs.com", "1800-234-5678"));
        addCompany(new Company("C003", "Wipro Technologies", "Hyderabad", "jobs@wipro.com", "1800-345-6789"));
        addCompany(new Company("C004", "Tech Mahindra", "Pune", "recruit@techmahindra.com", "1800-456-7890"));
        
        // Sample internships
        assignInternship(new Internship("Rajesh Kumar", "Infosys Limited", "Java Developer", "6", "₹15,000"));
        assignInternship(new Internship("Priya Sharma", "TCS", "Data Analyst", "3", "₹12,000"));
        assignInternship(new Internship("Amit Patel", "Wipro Technologies", "Web Developer", "4", "₹10,000"));
    }
    
    // ==================== MAIN METHOD ====================
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            InternshipDashboardInterface app = new InternshipDashboardInterface();
            app.setVisible(true);
        });
    }
}

// ==================== DASHBOARD PANEL ====================

class DashboardPanel extends JPanel implements DashboardObserver {
    private JLabel studentCountLabel, companyCountLabel, internshipCountLabel, placementRateLabel;
    private JPanel statsPanel;
    private JTextArea activityLog;
    
    public DashboardPanel() {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Header
        JLabel header = new JLabel("📊 Dashboard Overview", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setForeground(new Color(41, 128, 185));
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Statistics Panel
        statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        
        // Create stat cards
        JPanel studentCard = createStatCard("👨‍🎓 Total Students", "0", new Color(52, 152, 219));
        JPanel companyCard = createStatCard("🏢 Total Companies", "0", new Color(46, 204, 113));
        JPanel internshipCard = createStatCard("💼 Active Internships", "0", new Color(155, 89, 182));
        JPanel placementCard = createStatCard("📈 Placement Rate", "0%", new Color(241, 196, 15));
        
        studentCountLabel = (JLabel) ((JPanel) studentCard.getComponent(1)).getComponent(0);
        companyCountLabel = (JLabel) ((JPanel) companyCard.getComponent(1)).getComponent(0);
        internshipCountLabel = (JLabel) ((JPanel) internshipCard.getComponent(1)).getComponent(0);
        placementRateLabel = (JLabel) ((JPanel) placementCard.getComponent(1)).getComponent(0);
        
        statsPanel.add(studentCard);
        statsPanel.add(companyCard);
        statsPanel.add(internshipCard);
        statsPanel.add(placementCard);
        
        // Activity Log
        JPanel logPanel = new JPanel(new BorderLayout(10, 10));
        logPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            "📋 Recent Activity",
            0, 0, new Font("Arial", Font.BOLD, 14)));
        
        activityLog = new JTextArea(8, 40);
        activityLog.setEditable(false);
        activityLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        activityLog.setText("System initialized. Welcome to Internship Management Dashboard!\n");
        
        JScrollPane logScroll = new JScrollPane(activityLog);
        logPanel.add(logScroll, BorderLayout.CENTER);
        
        // Add components to main panel
        add(header, BorderLayout.NORTH);
        add(statsPanel, BorderLayout.CENTER);
        add(logPanel, BorderLayout.SOUTH);
    }
    
    private JPanel createStatCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color.darker(), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(color);
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        
        JPanel valuePanel = new JPanel();
        valuePanel.setBackground(color);
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 52));
        valueLabel.setForeground(Color.WHITE);
        valuePanel.add(valueLabel);
        
        card.add(titlePanel, BorderLayout.NORTH);
        card.add(valuePanel, BorderLayout.CENTER);
        
        return card;
    }
    
    @Override
    public void onDataChanged() {
        activityLog.append("Data updated at " + new java.util.Date() + "\n");
        activityLog.setCaretPosition(activityLog.getDocument().getLength());
    }
    
    @Override
    public void updateStatistics(int students, int companies, int internships, int placement) {
        studentCountLabel.setText(String.valueOf(students));
        companyCountLabel.setText(String.valueOf(companies));
        internshipCountLabel.setText(String.valueOf(internships));
        placementRateLabel.setText(placement + "%");
        onDataChanged();
    }
}

// ==================== STUDENT PANEL ====================

class StudentPanel extends JPanel {
    private final DataProvider dataProvider;
    private final StudentManager studentManager;
    private JTextField idField, nameField, emailField, phoneField, courseField;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public StudentPanel(InternshipDashboardInterface parent) {
        this.dataProvider = parent;
        this.studentManager = parent;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Form Panel
        JPanel formPanel = createFormPanel();
        
        // Table Panel
        JPanel tablePanel = createTablePanel();
        
        add(formPanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("👨‍🎓 Student Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        idField = new JTextField(15);
        nameField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        courseField = new JTextField(15);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Student ID:"), gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        panel.add(phoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Course:"), gbc);
        gbc.gridx = 1;
        panel.add(courseField, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("➕ Add");
        JButton updateBtn = new JButton("✏️ Update");
        JButton deleteBtn = new JButton("🗑️ Delete");
        JButton clearBtn = new JButton("🔄 Clear");
        
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        clearBtn.addActionListener(e -> clearFields());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Name", "Email", "Phone", "Course"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Student s = dataProvider.getStudents().get(row);
                    idField.setText(s.getId());
                    nameField.setText(s.getName());
                    emailField.setText(s.getEmail());
                    phoneField.setText(s.getPhone());
                    courseField.setText(s.getCourse());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Student Records"));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addStudent() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String course = courseField.getText().trim();
        
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID and Name are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Student student = new Student(id, name, email, phone, course);
        studentManager.addStudent(student);
        refreshTable();
        clearFields();
        JOptionPane.showMessageDialog(this, "✓ Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            Student student = new Student(
                idField.getText().trim(),
                nameField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim(),
                courseField.getText().trim()
            );
            studentManager.updateStudent(row, student);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "✓ Student updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this student?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                studentManager.deleteStudent(row);
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "✓ Student deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a student!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseField.setText("");
        table.clearSelection();
    }
    
    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : dataProvider.getStudents()) {
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getEmail(), s.getPhone(), s.getCourse()});
        }
    }
}

// ==================== COMPANY PANEL ====================

class CompanyPanel extends JPanel {
    private final DataProvider dataProvider;
    private final CompanyManager companyManager;
    private JTextField idField, nameField, locationField, emailField, phoneField;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public CompanyPanel(InternshipDashboardInterface parent) {
        this.dataProvider = parent;
        this.companyManager = parent;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("🏢 Company Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        idField = new JTextField(15);
        nameField = new JTextField(15);
        locationField = new JTextField(15);
        emailField = new JTextField(15);
        phoneField = new JTextField(15);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Company ID:"), gbc);
        gbc.gridx = 1;
        panel.add(idField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1;
        panel.add(locationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(emailField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        panel.add(phoneField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addBtn = new JButton("➕ Add");
        JButton updateBtn = new JButton("✏️ Update");
        JButton deleteBtn = new JButton("🗑️ Delete");
        JButton clearBtn = new JButton("🔄 Clear");
        
        addBtn.addActionListener(e -> addCompany());
        updateBtn.addActionListener(e -> updateCompany());
        deleteBtn.addActionListener(e -> deleteCompany());
        clearBtn.addActionListener(e -> clearFields());
        
        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"ID", "Company Name", "Location", "Email", "Phone"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    Company c = dataProvider.getCompanies().get(row);
                    idField.setText(c.getId());
                    nameField.setText(c.getName());
                    locationField.setText(c.getLocation());
                    emailField.setText(c.getEmail());
                    phoneField.setText(c.getPhone());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Company Records"));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void addCompany() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String location = locationField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        
        if (id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID and Name are required!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Company company = new Company(id, name, location, email, phone);
        companyManager.addCompany(company);
        refreshTable();
        clearFields();
        JOptionPane.showMessageDialog(this, "✓ Company added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateCompany() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            Company company = new Company(
                idField.getText().trim(),
                nameField.getText().trim(),
                locationField.getText().trim(),
                emailField.getText().trim(),
                phoneField.getText().trim()
            );
            companyManager.updateCompany(row, company);
            refreshTable();
            clearFields();
            JOptionPane.showMessageDialog(this, "✓ Company updated!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a company!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void deleteCompany() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this company?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                companyManager.deleteCompany(row);
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "✓ Company deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a company!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        emailField.setText("");
        phoneField.setText("");
        table.clearSelection();
    }
    
    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Company c : dataProvider.getCompanies()) {
            tableModel.addRow(new Object[]{c.getId(), c.getName(), c.getLocation(), c.getEmail(), c.getPhone()});
        }
    }
}

// ==================== INTERNSHIP PANEL ====================

class InternshipPanel extends JPanel {
    private final DataProvider dataProvider;
    private final InternshipManager internshipManager;
    private JComboBox<String> studentBox, companyBox;
    private JTextField positionField, durationField, stipendField;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public InternshipPanel(InternshipDashboardInterface parent) {
        this.dataProvider = parent;
        this.internshipManager = parent;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        add(createFormPanel(), BorderLayout.NORTH);
        add(createTablePanel(), BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("💼 Assign Internship"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        studentBox = new JComboBox<>();
        companyBox = new JComboBox<>();
        positionField = new JTextField(15);
        durationField = new JTextField(15);
        stipendField = new JTextField(15);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Student:"), gbc);
        gbc.gridx = 1;
        panel.add(studentBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Company:"), gbc);
        gbc.gridx = 1;
        panel.add(companyBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Position:"), gbc);
        gbc.gridx = 1;
        panel.add(positionField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Duration (months):"), gbc);
        gbc.gridx = 1;
        panel.add(durationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Stipend:"), gbc);
        gbc.gridx = 1;
        panel.add(stipendField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton assignBtn = new JButton("➕ Assign");
        JButton deleteBtn = new JButton("🗑️ Delete");
        JButton clearBtn = new JButton("🔄 Clear");
        JButton refreshBtn = new JButton("🔄 Refresh Lists");
        
        assignBtn.addActionListener(e -> assignInternship());
        deleteBtn.addActionListener(e -> deleteInternship());
        clearBtn.addActionListener(e -> clearFields());
        refreshBtn.addActionListener(e -> refreshComboBoxes());
        
        buttonPanel.add(assignBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(clearBtn);
        buttonPanel.add(refreshBtn);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);
        
        return panel;
    }
    
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        
        String[] columns = {"Student", "Company", "Position", "Duration", "Stipend"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Internship Records"));
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void assignInternship() {
        String student = (String) studentBox.getSelectedItem();
        String company = (String) companyBox.getSelectedItem();
        String position = positionField.getText().trim();
        String duration = durationField.getText().trim();
        String stipend = stipendField.getText().trim();
        
        if (student == null || company == null || position.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Internship internship = new Internship(student, company, position, duration, stipend);
        internshipManager.assignInternship(internship);
        refreshTable();
        clearFields();
        JOptionPane.showMessageDialog(this, "✓ Internship assigned successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void deleteInternship() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            int confirm = JOptionPane.showConfirmDialog(this, "Delete this internship?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                internshipManager.deleteInternship(row);
                refreshTable();
                clearFields();
                JOptionPane.showMessageDialog(this, "✓ Internship deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select an internship!", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void clearFields() {
        studentBox.setSelectedIndex(-1);
        companyBox.setSelectedIndex(-1);
        positionField.setText("");
        durationField.setText("");
        stipendField.setText("");
        table.clearSelection();
    }
    
    private void refreshComboBoxes() {
        studentBox.removeAllItems();
        companyBox.removeAllItems();
        
        for (Student s : dataProvider.getStudents()) {
            studentBox.addItem(s.getName());
        }
        
        for (Company c : dataProvider.getCompanies()) {
            companyBox.addItem(c.getName());
        }
    }
    
    public void refreshTable() {
        tableModel.setRowCount(0);
        for (Internship i : dataProvider.getInternships()) {
            tableModel.addRow(new Object[]{
                i.getStudentName(),
                i.getCompanyName(),
                i.getPosition(),
                i.getDuration(),
                i.getStipend()
            });
        }
        refreshComboBoxes();
    }
}

// ==================== MODEL CLASSES ====================

class Student {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final String course;
    
    public Student(String id, String name, String email, String phone, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCourse() { return course; }
}

class Company {
    private final String id;
    private final String name;
    private final String location;
    private final String email;
    private final String phone;
    
    public Company(String id, String name, String location, String email, String phone) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.email = email;
        this.phone = phone;
    }
    
    public String getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}

class Internship {
    private final String studentName;
    private final String companyName;
    private final String position;
    private final String duration;
    private final String stipend;
    
    public Internship(String studentName, String companyName, String position, String duration, String stipend) {
        this.studentName = studentName;
        this.companyName = companyName;
        this.position = position;
        this.duration = duration;
        this.stipend = stipend;
    }
    
    public String getStudentName() { return studentName; }
    public String getCompanyName() { return companyName; }
    public String getPosition() { return position; }
    public String getDuration() { return duration; }
    public String getStipend() { return stipend; }
}
