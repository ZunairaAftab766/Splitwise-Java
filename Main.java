import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Main extends JFrame {

    // ===== COLORS =====
    private final Color BACKGROUND = new Color(245, 247, 251);
    private final Color SIDEBAR = new Color(25, 32, 45);
    private final Color SIDEBAR_HOVER = new Color(45, 54, 72);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(35, 42, 52);
    private final Color MUTED = new Color(110, 118, 130);
    private final Color PRIMARY = new Color(72, 90, 190);
    private final Color PRIMARY_DARK = new Color(58, 74, 165);
    private final Color GREEN = new Color(35, 160, 100);
    private final Color RED = new Color(220, 75, 75);
    private final Color BORDER = new Color(225, 228, 235);
    private final Color LIGHT_GRAY = new Color(235, 237, 242);

    // ===== MAIN PANELS =====
    private JPanel contentPanel;
    private JLabel pageTitle;
    private JLabel pageSubtitle;

    // Sidebar buttons - active page highlight ke liye
    private HashMap<String, JButton> sidebarButtons = new HashMap<>();
    private String activePage = "Dashboard";

    // ===== REAL BACKEND (DSA) - GUI isi se connected hai =====
    private BalanceManager balanceManager = new BalanceManager();
    private ExpenseManager expenseManager = new ExpenseManager();
    private PaymentQueue paymentQueue = new PaymentQueue();
    private TransactionManager transactionManager = new TransactionManager();
    private SettlementManager settlementManager =
            new SettlementManager(balanceManager, paymentQueue);

    public Main() {
        setTitle("Splitwise Expense Management System");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        createGUI();
    }

    private void createGUI() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);
        mainPanel.add(createSidebar(), BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(BACKGROUND);
        rightPanel.add(createTopBar(), BorderLayout.NORTH);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(new EmptyBorder(20, 25, 25, 25));
        rightPanel.add(contentPanel, BorderLayout.CENTER);

        mainPanel.add(rightPanel, BorderLayout.CENTER);
        add(mainPanel);

        showDashboard();
        setActivePage("Dashboard");
    }

    // ===== SIDEBAR =====
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(SIDEBAR);
        sidebar.setLayout(new BorderLayout());

        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(SIDEBAR);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setBorder(new EmptyBorder(30, 25, 25, 20));

        JLabel logo = new JLabel("SPLITWISE");
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(Color.WHITE);

        JLabel logoSub = new JLabel("Expense Manager");
        logoSub.setFont(new Font("Arial", Font.PLAIN, 13));
        logoSub.setForeground(new Color(170, 178, 195));

        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(5));
        logoPanel.add(logoSub);
        sidebar.add(logoPanel, BorderLayout.NORTH);

        JPanel navPanel = new JPanel();
        navPanel.setBackground(SIDEBAR);
        navPanel.setLayout(new BoxLayout(navPanel, BoxLayout.Y_AXIS));
        navPanel.setBorder(new EmptyBorder(10, 15, 10, 15));

        addMenuButton(navPanel, "Dashboard", e -> showDashboard());
        addMenuButton(navPanel, "Add Person", e -> showAddPersonStep1());
        addMenuButton(navPanel, "Add Expense", e -> showAddExpense());
        addMenuButton(navPanel, "Balances", e -> showBalances());
        addMenuButton(navPanel, "Bill History", e -> showHistory());
        addMenuButton(navPanel, "Settlement", e -> showSettlement());
        addMenuButton(navPanel, "Pending Payments", e -> showPending());
        addMenuButton(navPanel, "Transaction History", e -> showTransactionHistory());

        sidebar.add(navPanel, BorderLayout.CENTER);

        JPanel footer = new JPanel();
        footer.setBackground(SIDEBAR);
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(45, 54, 72)),
                new EmptyBorder(15, 25, 18, 20)));

        JLabel footerText = new JLabel("Splitwise \u2022 v1.0");
        footerText.setFont(new Font("Arial", Font.PLAIN, 12));
        footerText.setForeground(new Color(140, 148, 165));

        footer.add(footerText);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private void addMenuButton(JPanel panel, String text, java.awt.event.ActionListener action) {
        JButton button = new JButton(text);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setPreferredSize(new Dimension(210, 48));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFont(new Font("Arial", Font.PLAIN, 14));
        button.setForeground(new Color(220, 225, 235));
        button.setBackground(SIDEBAR);
        button.setBorder(new EmptyBorder(0, 15, 0, 10));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> {
            action.actionPerformed(e);
            setActivePage(text);
        });

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (!text.equals(activePage)) button.setBackground(SIDEBAR_HOVER);
            }
            public void mouseExited(MouseEvent e) {
                if (!text.equals(activePage)) button.setBackground(SIDEBAR);
            }
        });

        sidebarButtons.put(text, button);
        panel.add(button);
        panel.add(Box.createVerticalStrut(5));
    }

    // Sidebar mein current page ko highlight karta hai
    private void setActivePage(String pageName) {
        activePage = pageName;
        for (Map.Entry<String, JButton> entry : sidebarButtons.entrySet()) {
            JButton b = entry.getValue();
            if (entry.getKey().equals(pageName)) {
                b.setBackground(PRIMARY);
                b.setForeground(Color.WHITE);
            } else {
                b.setBackground(SIDEBAR);
                b.setForeground(new Color(220, 225, 235));
            }
        }
    }

    // ===== TOP BAR =====
    private JPanel createTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(WHITE);
        topBar.setBorder(new EmptyBorder(18, 25, 18, 25));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(WHITE);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        pageTitle = new JLabel("Dashboard");
        pageTitle.setFont(new Font("Arial", Font.BOLD, 24));
        pageTitle.setForeground(TEXT);

        pageSubtitle = new JLabel("Manage your shared expenses easily");
        pageSubtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        pageSubtitle.setForeground(MUTED);

        titlePanel.add(pageTitle);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(pageSubtitle);
        topBar.add(titlePanel, BorderLayout.WEST);

        return topBar;
    }

    // ===== DASHBOARD =====
    private void showDashboard() {
        setPageTitle("Dashboard", "Overview of your shared expenses");
        contentPanel.removeAll();

        JPanel dashboard = new JPanel();
        dashboard.setBackground(BACKGROUND);
        dashboard.setLayout(new BoxLayout(dashboard, BoxLayout.Y_AXIS));

        double totalOwe = 0, totalReceive = 0;
        for (double bal : balanceManager.getBalances().values()) {
            if (bal < 0) totalOwe += Math.abs(bal);
            if (bal > 0) totalReceive += bal;
        }

        JPanel cards = new JPanel(new GridLayout(1, 4, 15, 15));
        cards.setBackground(BACKGROUND);
        cards.setAlignmentX(Component.LEFT_ALIGNMENT);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        cards.add(createCard("TOTAL PEOPLE", String.valueOf(balanceManager.getBalances().size()), "People in group", PRIMARY));
        cards.add(createCard("TOTAL EXPENSES", String.valueOf(expenseManager.getExpenses().size()), "Recorded bills", GREEN));
        cards.add(createCard("TOTAL OWED", "Rs. " + fmt(totalOwe), "Pending to pay", RED));
        cards.add(createCard("TOTAL TO RECEIVE", "Rs. " + fmt(totalReceive), "Pending to receive", PRIMARY));
        dashboard.add(cards);
        dashboard.add(Box.createVerticalStrut(20));

        JPanel welcome = createWhitePanel();
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);
        welcome.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));

        JLabel heading = new JLabel("Welcome to Splitwise!");
        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setForeground(TEXT);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel description = new JLabel("Manage group expenses, balances and settlements from one place.");
        description.setFont(new Font("Arial", Font.PLAIN, 14));
        description.setForeground(MUTED);
        description.setAlignmentX(Component.LEFT_ALIGNMENT);

        welcome.add(heading);
        welcome.add(Box.createVerticalStrut(10));
        welcome.add(description);
        welcome.add(Box.createVerticalStrut(20));

        JButton quickAdd = createPrimaryButton("+  Add New Expense");
        quickAdd.setAlignmentX(Component.LEFT_ALIGNMENT);
        quickAdd.addActionListener(e -> showAddExpense());
        welcome.add(quickAdd);

        dashboard.add(welcome);
        dashboard.add(Box.createVerticalGlue());
        contentPanel.add(dashboard, BorderLayout.CENTER);
        refresh();
    }

    // ===== ADD PERSON - STEP 1: kitne log add karne hain =====
    private void showAddPersonStep1() {
        setPageTitle("Add Person", "Add members to your expense group");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("How many people do you want to add?");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(TEXT);

        JLabel hint = new JLabel("Enter a number, then you can type all their names together.");
        hint.setFont(new Font("Arial", Font.PLAIN, 13));
        hint.setForeground(MUTED);

        JTextField countField = new JTextField();
        countField.setMaximumSize(new Dimension(150, 42));
        countField.setFont(new Font("Arial", Font.PLAIN, 15));
        countField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton nextButton = createPrimaryButton("Next");
        nextButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        nextButton.addActionListener(e -> {
            try {
                int count = Integer.parseInt(countField.getText().trim());
                if (count <= 0) throw new NumberFormatException();
                showAddPersonStep2(count);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number greater than 0.");
            }
        });

        panel.add(heading);
        panel.add(Box.createVerticalStrut(8));
        panel.add(hint);
        panel.add(Box.createVerticalStrut(20));
        panel.add(new JLabel("Number of People"));
        panel.add(Box.createVerticalStrut(8));
        panel.add(countField);
        panel.add(Box.createVerticalStrut(20));
        panel.add(nextButton);

        contentPanel.add(panel, BorderLayout.NORTH);
        refresh();
    }

    // ===== ADD PERSON - STEP 2: sab names ek sath enter karein =====
    private void showAddPersonStep2(int count) {
        setPageTitle("Add Person", "Enter names for all " + count + " people");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("Enter " + count + " Name(s)");
        heading.setFont(new Font("Arial", Font.BOLD, 20));
        heading.setForeground(TEXT);
        panel.add(heading);
        panel.add(Box.createVerticalStrut(18));

        ArrayList<JTextField> nameFields = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            JLabel label = new JLabel("Person " + i);
            label.setFont(new Font("Arial", Font.PLAIN, 13));
            label.setForeground(MUTED);

            JTextField field = new JTextField();
            field.setMaximumSize(new Dimension(400, 40));
            field.setAlignmentX(Component.LEFT_ALIGNMENT);
            field.setFont(new Font("Arial", Font.PLAIN, 14));
            nameFields.add(field);

            panel.add(label);
            panel.add(Box.createVerticalStrut(6));
            panel.add(field);
            panel.add(Box.createVerticalStrut(12));
        }

        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttonRow.setBackground(WHITE);
        buttonRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton backButton = createSecondaryButton("Back");
        backButton.addActionListener(e -> showAddPersonStep1());

        JButton addAllButton = createPrimaryButton("Add All");
        addAllButton.addActionListener(e -> {

            ArrayList<Person> people = new ArrayList<>();
            for (JTextField field : nameFields) {
                String name = field.getText().trim();

                Person person;
                try {
                    person = new Person(name);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, "Please fill in all names.");
                    return;
                }

                if (people.contains(person) || balanceManager.userExists(person.getName())) {
                    JOptionPane.showMessageDialog(this, "'" + person.getName() + "' is duplicate or already exists.");
                    return;
                }
                people.add(person);
            }

            for (Person person : people) {
                balanceManager.addUser(person.getName());
            }

            JOptionPane.showMessageDialog(this, people.size() + " people added successfully!\n" + people);
            showDashboard();
        });

        buttonRow.add(backButton);
        buttonRow.add(addAllButton);
        panel.add(buttonRow);

        JScrollPane scroll = new JScrollPane(panel);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        contentPanel.add(scroll, BorderLayout.CENTER);
        refresh();
    }

    // ===== ADD EXPENSE =====
    private void showAddExpense() {
        setPageTitle("Add Expense", "Record a new shared expense");
        contentPanel.removeAll();

        if (balanceManager.getBalances().isEmpty()) {
            JPanel panel = createWhitePanel();
            panel.add(new JLabel("Please add people first from 'Add Person' page."));
            contentPanel.add(panel, BorderLayout.NORTH);
            refresh();
            return;
        }

        JPanel form = createWhitePanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTHWEST;

        JTextField description = new JTextField(20);
        JTextField amount = new JTextField(20);

        JComboBox<String> paidBy = new JComboBox<>();
        for (String person : balanceManager.getBalances().keySet()) {
            paidBy.addItem(person);
        }

        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String person : balanceManager.getBalances().keySet()) {
            listModel.addElement(person);
        }
        JList<String> participantsList = new JList<>(listModel);
        participantsList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane listScroll = new JScrollPane(participantsList);
        listScroll.setPreferredSize(new Dimension(220, 100));

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("Expense Description"), gbc);
        gbc.gridx = 1;
        form.add(description, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("Amount"), gbc);
        gbc.gridx = 1;
        form.add(amount, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Paid By"), gbc);
        gbc.gridx = 1;
        form.add(paidBy, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        form.add(new JLabel("Split Among (select multiple)"), gbc);
        gbc.gridx = 1;
        form.add(listScroll, gbc);

        JButton save = createPrimaryButton("Save Expense");
        gbc.gridx = 1; gbc.gridy = 4;
        form.add(save, gbc);

        save.addActionListener(e -> {
            String desc = description.getText().trim();
            String amtText = amount.getText().trim();
            String payer = (String) paidBy.getSelectedItem();
            java.util.List<String> participants = participantsList.getSelectedValuesList();

            if (desc.isEmpty() || amtText.isEmpty() || payer == null) {
                JOptionPane.showMessageDialog(this, "Please fill all fields.");
                return;
            }
            if (participants.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select at least one participant.");
                return;
            }

            double value;
            try {
                value = Double.parseDouble(amtText);
                if (value <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
                return;
            }

            Expense expense = new Expense(desc, payer, value, new ArrayList<>(participants));
            expenseManager.addExpense(expense);

            double share = expense.getShare();
            balanceManager.updateBalance(payer, value);
            for (String person : participants) {
                balanceManager.updateBalance(person, -share);
            }

            description.setText("");
            amount.setText("");
            JOptionPane.showMessageDialog(this, "Expense added successfully!\n\n" + expense);
            showDashboard();
        });

        contentPanel.add(form, BorderLayout.NORTH);
        refresh();
    }

    // ===== BALANCES - card style rows =====
    private void showBalances() {
        setPageTitle("Balances", "See who owes and who receives money");
        contentPanel.removeAll();

        JPanel outer = new JPanel();
        outer.setLayout(new BoxLayout(outer, BoxLayout.Y_AXIS));
        outer.setBackground(BACKGROUND);

        // Sab logon ka balance check karein - agar sabka 0 hai to bara banner dikhayein
        boolean allSettled = !balanceManager.getBalances().isEmpty();
        for (double balance : balanceManager.getBalances().values()) {
            if (Math.abs(balance) > 0.01) {
                allSettled = false;
                break;
            }
        }

        if (allSettled) {
            outer.add(createAllSettledBanner());
            outer.add(Box.createVerticalStrut(15));
        }

        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(WHITE);

        if (balanceManager.getBalances().isEmpty()) {
            listPanel.add(emptyMessage("No people added yet."));
        } else {
            for (Map.Entry<String, Double> entry : balanceManager.getBalances().entrySet()) {
                listPanel.add(createBalanceRow(entry.getKey(), entry.getValue()));
            }
        }
        listPanel.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);

        outer.add(panel);
        contentPanel.add(outer, BorderLayout.CENTER);
        refresh();
    }

    // Jab poora group settled ho tab ye bara, saaf banner dikhta hai
    private JPanel createAllSettledBanner() {
        JPanel banner = new JPanel(new BorderLayout());
        banner.setBackground(new Color(230, 247, 238));
        banner.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GREEN), new EmptyBorder(16, 20, 16, 20)));

        JLabel label = new JLabel("All Settled! Everyone in the group is even - no one owes anything.");
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(GREEN);

        banner.add(label, BorderLayout.WEST);
        return banner;
    }

    private JPanel createBalanceRow(String name, double balance) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(WHITE);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(16, 8, 16, 8)));

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        nameLabel.setForeground(TEXT);

        String statusText;
        Color color;
        if (balance > 0.01) {
            statusText = "Receives Rs. " + fmt(balance);
            color = GREEN;
        } else if (balance < -0.01) {
            statusText = "Owes Rs. " + fmt(Math.abs(balance));
            color = RED;
        } else {
            statusText = "Settled";
            color = MUTED;
        }

        JLabel statusLabel = new JLabel(statusText);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(color);

        row.add(nameLabel, BorderLayout.WEST);
        row.add(statusLabel, BorderLayout.EAST);
        return row;
    }

    // ===== BILL HISTORY - card style rows with date =====
    private void showHistory() {
        setPageTitle("Bill History", "View all recorded expenses");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(WHITE);

        if (expenseManager.getExpenses().isEmpty()) {
            listPanel.add(emptyMessage("No expenses recorded yet."));
        } else {
            for (Expense expense : expenseManager.getExpenses()) {
                listPanel.add(createBillRow(expense));
            }
        }
        listPanel.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);

        contentPanel.add(panel, BorderLayout.CENTER);
        refresh();
    }

    private JPanel createBillRow(Expense expense) {
        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setBackground(WHITE);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(16, 8, 16, 8)));

        JPanel topRow = new JPanel(new BorderLayout());
        topRow.setBackground(WHITE);
        topRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        topRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 26));

        JLabel desc = new JLabel(expense.getDescription());
        desc.setFont(new Font("Arial", Font.BOLD, 16));
        desc.setForeground(TEXT);

        JLabel date = new JLabel(expense.getFormattedDate());
        date.setFont(new Font("Arial", Font.PLAIN, 12));
        date.setForeground(MUTED);

        topRow.add(desc, BorderLayout.WEST);
        topRow.add(date, BorderLayout.EAST);

        JLabel amountLine = new JLabel(
                expense.getPaidBy() + " paid Rs. " + fmt(expense.getAmount())
                        + "   \u2022   Rs. " + fmt(expense.getShare()) + " per person");
        amountLine.setFont(new Font("Arial", Font.PLAIN, 13));
        amountLine.setForeground(PRIMARY);
        amountLine.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel participantsLine = new JLabel("Split among: " + String.join(", ", expense.getParticipants()));
        participantsLine.setFont(new Font("Arial", Font.PLAIN, 12));
        participantsLine.setForeground(MUTED);
        participantsLine.setAlignmentX(Component.LEFT_ALIGNMENT);

        row.add(topRow);
        row.add(Box.createVerticalStrut(6));
        row.add(amountLine);
        row.add(Box.createVerticalStrut(4));
        row.add(participantsLine);
        return row;
    }

    // ===== SETTLEMENT - card style rows =====
    private void showSettlement() {
        setPageTitle("Settlement", "Calculate who should pay whom");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel("Settlement Summary");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(TEXT);

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(WHITE);
        listPanel.add(emptyMessage("Click 'Calculate Settlement' to generate the payment plan."));

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);

        JButton calculate = createPrimaryButton("Calculate Settlement");
        calculate.addActionListener(e -> {
            settlementManager.createSettlement();

            listPanel.removeAll();
            ArrayList<Payment> payments = paymentQueue.getAllPayments();
            if (payments.isEmpty()) {
                listPanel.add(emptyMessage("All balances are already settled. No payments needed."));
            } else {
                for (Payment p : payments) {
                    listPanel.add(createPaymentRow(p));
                }
            }
            listPanel.add(Box.createVerticalGlue());
            listPanel.revalidate();
            listPanel.repaint();
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(calculate, BorderLayout.SOUTH);

        contentPanel.add(panel, BorderLayout.CENTER);
        refresh();
    }

    // ===== PENDING PAYMENTS - card style rows =====
    private void showPending() {
        setPageTitle("Pending Payments", "Payments waiting to be completed");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(WHITE);
        refreshPendingList(listPanel);

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);

        JButton completeBtn = createPrimaryButton("Complete Next Payment");
        completeBtn.addActionListener(e -> {
            Payment done = paymentQueue.completePayment();
            if (done == null) {
                JOptionPane.showMessageDialog(this, "No pending payments.");
            } else {
                balanceManager.updateBalance(done.getFrom(), done.getAmount());
                balanceManager.updateBalance(done.getTo(), -done.getAmount());

                // Payment complete ho gayi - iska permanent Transaction record banayein
                Transaction transaction = new Transaction(done.getFrom(), done.getTo(), done.getAmount());
                transactionManager.addTransaction(transaction);

                JOptionPane.showMessageDialog(this, "Completed: " + done);
            }
            refreshPendingList(listPanel);
        });

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(completeBtn, BorderLayout.SOUTH);
        contentPanel.add(panel, BorderLayout.CENTER);
        refresh();
    }

    private void refreshPendingList(JPanel listPanel) {
        listPanel.removeAll();
        if (paymentQueue.isEmpty()) {
            listPanel.add(emptyMessage("No pending payments. Go to 'Settlement' page to generate payments."));
        } else {
            for (Payment p : paymentQueue.getAllPayments()) {
                listPanel.add(createPaymentRow(p));
            }
        }
        listPanel.add(Box.createVerticalGlue());
        listPanel.revalidate();
        listPanel.repaint();
    }

    private JPanel createPaymentRow(Payment payment) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(WHITE);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(14, 8, 14, 8)));

        JLabel text = new JLabel(payment.getFrom() + "  \u2192  " + payment.getTo());
        text.setFont(new Font("Arial", Font.BOLD, 14));
        text.setForeground(TEXT);

        JLabel amountLabel = new JLabel("Rs. " + fmt(payment.getAmount()));
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        amountLabel.setForeground(PRIMARY);

        row.add(text, BorderLayout.WEST);
        row.add(amountLabel, BorderLayout.EAST);
        return row;
    }

    // ===== TRANSACTION HISTORY (real completed payments, TransactionManager se) =====
    private void showTransactionHistory() {
        setPageTitle("Transaction History", "Payments that have already been completed");
        contentPanel.removeAll();

        JPanel panel = createWhitePanel();
        panel.setLayout(new BorderLayout());

        JPanel listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(WHITE);

        ArrayList<Transaction> transactions = transactionManager.getTransactions();
        if (transactions.isEmpty()) {
            listPanel.add(emptyMessage("No completed transactions yet."));
        } else {
            for (Transaction t : transactions) {
                listPanel.add(createTransactionRow(t));
            }
        }
        listPanel.add(Box.createVerticalGlue());

        JScrollPane scroll = new JScrollPane(listPanel);
        scroll.setBorder(null);
        panel.add(scroll, BorderLayout.CENTER);

        contentPanel.add(panel, BorderLayout.CENTER);
        refresh();
    }

    private JPanel createTransactionRow(Transaction transaction) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(WHITE);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 56));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(14, 8, 14, 8)));

        JPanel leftSide = new JPanel();
        leftSide.setLayout(new BoxLayout(leftSide, BoxLayout.Y_AXIS));
        leftSide.setBackground(WHITE);

        JLabel text = new JLabel(transaction.getFrom() + "  \u2192  " + transaction.getTo());
        text.setFont(new Font("Arial", Font.BOLD, 14));
        text.setForeground(TEXT);
        text.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel dateLabel = new JLabel("Paid on " + transaction.getFormattedDate());
        dateLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        dateLabel.setForeground(MUTED);
        dateLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        leftSide.add(text);
        leftSide.add(dateLabel);

        JLabel amountLabel = new JLabel("Rs. " + fmt(transaction.getAmount()));
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        amountLabel.setForeground(GREEN);

        row.add(leftSide, BorderLayout.WEST);
        row.add(amountLabel, BorderLayout.EAST);
        return row;
    }

    // ===== SMALL UI HELPERS =====
    private JLabel emptyMessage(String message) {
        JLabel label = new JLabel(message);
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(MUTED);
        label.setBorder(new EmptyBorder(10, 8, 10, 8));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private String fmt(double value) {
        return String.format("%.2f", value);
    }

    private JPanel createCard(String title, String value, String subtitle, Color accent) {
        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(18, 18, 18, 18)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 11));
        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 22));
        valueLabel.setForeground(accent);

        JLabel subLabel = new JLabel(subtitle);
        subLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subLabel.setForeground(MUTED);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(valueLabel);
        card.add(Box.createVerticalStrut(5));
        card.add(subLabel);
        return card;
    }

    private JPanel createWhitePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER), new EmptyBorder(25, 25, 25, 25)));
        return panel;
    }

    private JButton createPrimaryButton(String text) {
        return new RoundedButton(text, PRIMARY, PRIMARY_DARK, Color.WHITE);
    }

    private JButton createSecondaryButton(String text) {
        return new RoundedButton(text, LIGHT_GRAY, BORDER, TEXT);
    }

    private void setPageTitle(String title, String subtitle) {
        pageTitle.setText(title);
        pageSubtitle.setText(subtitle);
    }

    private void refresh() {
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main app = new Main();
            app.setVisible(true);
        });
    }
}
