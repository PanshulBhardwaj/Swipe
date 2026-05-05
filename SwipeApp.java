import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SwipeApp extends JFrame {

    // ── Data ──────────────────────────────────────────────
    private List<Item> items = new ArrayList<>();
    private List<String> history = new ArrayList<>();
    private int currentIndex = 0;

    // ── UI components ─────────────────────────────────────
    private JLabel titleLabel;
    private JLabel descLabel;
    private JLabel counterLabel;
    private JButton likeBtn;
    private JButton dislikeBtn;

    // ── Constructor ───────────────────────────────────────
    public SwipeApp() {
        loadItems();   // fill the list
        buildUI();     // build the window
        showCard();    // show the first card
    }

    // ── Step 1: Load items (replace with DB later) ────────
    private void loadItems() {
        items.add(new Item("Interstellar",   "Sci-Fi · 2014 · Christopher Nolan"));
        items.add(new Item("Inception",      "Thriller · 2010 · Christopher Nolan"));
        items.add(new Item("Dune",           "Adventure · 2021 · Denis Villeneuve"));
        items.add(new Item("Java Developer", "Remote · Full-time · $90k/year"));
        items.add(new Item("UI Designer",    "Hybrid · Contract · $70k/year"));
        items.add(new Item("The Matrix",     "Sci-Fi · 1999 · Wachowski Sisters"));
    }

    // ── Step 2: Build the window ──────────────────────────
    private void buildUI() {
        setTitle("SwipeBait");
        setSize(400, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);          // center on screen
        setLayout(new BorderLayout(10, 10));

        // --- Menu bar: History | Preferences ---
        JMenuBar menuBar = new JMenuBar();

        JMenu viewMenu = new JMenu("View");

        JMenuItem historyItem = new JMenuItem("History");
        historyItem.addActionListener(e -> showHistory());

        JMenuItem prefsItem = new JMenuItem("Preferences");
        prefsItem.addActionListener(e ->
            JOptionPane.showMessageDialog(this, "Preferences coming soon!"));

        viewMenu.add(historyItem);
        viewMenu.add(prefsItem);
        menuBar.add(viewMenu);
        setJMenuBar(menuBar);

        // --- Card panel (white box in the middle) ---
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.LIGHT_GRAY),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setMaximumSize(new Dimension(300, 220));

        // Image placeholder (grey box)
        JPanel imagePlaceholder = new JPanel();
        imagePlaceholder.setBackground(new Color(230, 230, 230));
        imagePlaceholder.setPreferredSize(new Dimension(260, 120));
        imagePlaceholder.setMaximumSize(new Dimension(260, 120));
        JLabel imgLabel = new JLabel("[ image ]", SwingConstants.CENTER);
        imgLabel.setForeground(Color.GRAY);
        imagePlaceholder.add(imgLabel);
        cardPanel.add(imagePlaceholder);

        cardPanel.add(Box.createVerticalStrut(12));

        // Title
        titleLabel = new JLabel("Title");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(titleLabel);

        cardPanel.add(Box.createVerticalStrut(6));

        // Description
        descLabel = new JLabel("Description");
        descLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descLabel.setForeground(Color.GRAY);
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        cardPanel.add(descLabel);

        // --- Counter label ---
        counterLabel = new JLabel("", SwingConstants.CENTER);
        counterLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        counterLabel.setForeground(Color.GRAY);

        // --- Buttons ---
        dislikeBtn = new JButton("✕  Dislike");
        dislikeBtn.setBackground(new Color(252, 235, 235));
        dislikeBtn.setForeground(new Color(163, 45, 45));
        dislikeBtn.setFocusPainted(false);
        dislikeBtn.addActionListener(e -> swipe("DISLIKE"));

        likeBtn = new JButton("♥  Like");
        likeBtn.setBackground(new Color(225, 245, 238));
        likeBtn.setForeground(new Color(8, 80, 65));
        likeBtn.setFocusPainted(false);
        likeBtn.addActionListener(e -> swipe("LIKE"));

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnPanel.add(dislikeBtn);
        btnPanel.add(likeBtn);

        // --- Put it all together ---
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(20, 40, 10, 40));

        cardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        counterLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(cardPanel);
        center.add(Box.createVerticalStrut(10));
        center.add(counterLabel);
        center.add(Box.createVerticalStrut(10));
        center.add(btnPanel);

        add(center, BorderLayout.CENTER);
    }

    // ── Step 3: Show the current card ─────────────────────
    private void showCard() {
        if (currentIndex < items.size()) {
            Item item = items.get(currentIndex);
            titleLabel.setText(item.title);
            descLabel.setText(item.description);
            counterLabel.setText("Card " + (currentIndex + 1) + " of " + items.size());
            likeBtn.setEnabled(true);
            dislikeBtn.setEnabled(true);
        } else {
            // All cards have been swiped
            titleLabel.setText("All done!");
            descLabel.setText("Go to View → History to see your picks.");
            counterLabel.setText("");
            likeBtn.setEnabled(false);
            dislikeBtn.setEnabled(false);
        }
    }

    // ── Step 4: Handle a swipe ────────────────────────────
    private void swipe(String type) {
        Item item = items.get(currentIndex);
        history.add(type + ": " + item.title);  // save to history
        currentIndex++;                          // move to next card
        showCard();                              // refresh the display
    }

    // ── Step 5: Show history popup ────────────────────────
    private void showHistory() {
        if (history.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No swipes yet!");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (String entry : history) {
            sb.append(entry).append("\n");
        }
        JOptionPane.showMessageDialog(this,
            sb.toString(), "Your Swipe History",
            JOptionPane.INFORMATION_MESSAGE);
    }
}
