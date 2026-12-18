import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class GigWatchApp {

    private static Repository repository = new Repository();
    private static NotificationService notificationService = new NotificationService();

    // ---- Cyberpunk palette ----
    private static final Color BG       = new Color(10, 10, 18);     // near-black page
    private static final Color HEADER   = new Color(13, 13, 26);
    private static final Color SIDEBAR  = new Color(15, 15, 30);
    private static final Color NAV_BTN  = new Color(22, 22, 44);
    private static final Color CARD     = new Color(18, 18, 36);
    private static final Color BORDER   = new Color(45, 45, 90);
    private static final Color CYAN     = new Color(0, 255, 247);    // main neon
    private static final Color MAGENTA  = new Color(255, 0, 140);    // secondary neon
    private static final Color YELLOW   = new Color(252, 238, 10);   // action buttons
    private static final Color TEXT     = new Color(224, 230, 255);
    private static final Color MUTED    = new Color(122, 130, 170);

    private JButton[] navButtons;

    public static void main(String[] args) {

        // Metal look and feel so custom colours show up properly (esp. on macOS)
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        // Dark theme for dialogs and default components
        UIManager.put("OptionPane.background", CARD);
        UIManager.put("Panel.background", CARD);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("OptionPane.messageFont", mono(Font.PLAIN, 13));
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.background", NAV_BTN);
        UIManager.put("Button.foreground", CYAN);
        UIManager.put("Button.select", MAGENTA);
        UIManager.put("TextField.background", BG);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextField.caretForeground", CYAN);
        UIManager.put("ComboBox.background", NAV_BTN);
        UIManager.put("ComboBox.foreground", CYAN);
        UIManager.put("ComboBox.selectionBackground", MAGENTA);
        UIManager.put("ComboBox.selectionForeground", Color.WHITE);
        UIManager.put("ScrollBar.thumb", new Color(60, 60, 120));
        UIManager.put("ScrollBar.thumbHighlight", new Color(60, 60, 120));
        UIManager.put("ScrollBar.thumbShadow", new Color(60, 60, 120));
        UIManager.put("ScrollBar.track", BG);

        SwingUtilities.invokeLater(() -> {
            GigWatchApp app = new GigWatchApp();
            app.createGUI();
        });
    }

    private static Font mono(int style, int size) {
        return new Font(Font.MONOSPACED, style, size);
    }

    // ---------------------------------------------------------------
    // Main window
    // ---------------------------------------------------------------
    public void createGUI() {

        JFrame frame = new JFrame("GIGWATCH // Event Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);
        frame.setContentPane(mainPanel);

        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(HEADER);
        headerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, CYAN),
                BorderFactory.createEmptyBorder(18, 25, 18, 25)));

        JLabel titleLabel = new JLabel("GIGWATCH");
        titleLabel.setForeground(CYAN);
        titleLabel.setFont(mono(Font.BOLD, 30));

        JLabel subtitleLabel = new JLabel("// your events. your experience.");
        subtitleLabel.setForeground(MAGENTA);
        subtitleLabel.setFont(mono(Font.PLAIN, 13));

        JPanel titleContainer = new JPanel(new GridLayout(2, 1));
        titleContainer.setOpaque(false);
        titleContainer.add(titleLabel);
        titleContainer.add(subtitleLabel);
        headerPanel.add(titleContainer, BorderLayout.WEST);

        // Navigation
        JPanel navigationPanel = new JPanel(new GridLayout(4, 1, 10, 15));
        navigationPanel.setBackground(SIDEBAR);
        navigationPanel.setBorder(BorderFactory.createEmptyBorder(25, 18, 25, 18));
        navigationPanel.setPreferredSize(new Dimension(220, 290));

        // Wrapper keeps the buttons at the top of the sidebar
        JPanel navWrapper = new JPanel(new BorderLayout());
        navWrapper.setBackground(SIDEBAR);
        navWrapper.setPreferredSize(new Dimension(220, 0));
        navWrapper.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, MAGENTA));
        navWrapper.add(navigationPanel, BorderLayout.NORTH);

        JButton viewEventsButton = new JButton("VIEW EVENTS");
        JButton addEventButton = new JButton("ADD EVENT");
        JButton manageUsersButton = new JButton("MANAGE USERS");
        JButton notificationsButton = new JButton("NOTIFICATIONS");

        navButtons = new JButton[]{
            viewEventsButton, addEventButton, manageUsersButton, notificationsButton
        };

        for (JButton button : navButtons) {
            styleNavButton(button);
            navigationPanel.add(button);
        }

        // Content area
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(BG);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(40, 45, 30, 45));

        JLabel welcomeLabel = heading("Welcome to GigWatch!");
        JLabel descriptionLabel = new JLabel(
                "<html>Manage concerts, music festivals and musicals.<br>"
                + "Explore events and keep up with the latest updates.</html>");
        descriptionLabel.setFont(mono(Font.PLAIN, 15));
        descriptionLabel.setForeground(MUTED);
        descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentPanel.add(welcomeLabel);
        contentPanel.add(Box.createVerticalStrut(12));
        contentPanel.add(descriptionLabel);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(navWrapper, BorderLayout.WEST);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Button actions
        viewEventsButton.addActionListener(e -> {
            setActive(viewEventsButton);
            displayEvents(contentPanel);
        });
        addEventButton.addActionListener(e -> {
            setActive(addEventButton);
            displayAddEventForm(contentPanel);
        });
        manageUsersButton.addActionListener(e -> {
            setActive(manageUsersButton);
            displayUsers(contentPanel);
        });
        notificationsButton.addActionListener(e -> {
            setActive(notificationsButton);
            displayNotifications(contentPanel);
        });

        // Sample events
        Event concert = EventFactory.createEvent(
                "Concert", "Summer Music Night",
                LocalDate.of(2027, 6, 15),
                "O2 Arena", "London", 45.00,
                "Coldplay", "Supporting Artist");

        Event festival = EventFactory.createEvent(
                "Music Festival", "Summer Festival",
                LocalDate.of(2027, 7, 20),
                "Hyde Park", "London", 80.00,
                "Multiple Artists", "3");

        repository.addEvent(concert);
        repository.addEvent(festival);

        frame.setSize(950, 650);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------------------------------------------------------
    // Styling helpers
    // ---------------------------------------------------------------
    private void styleNavButton(JButton button) {
        button.setFont(mono(Font.BOLD, 14));
        button.setBackground(NAV_BTN);
        button.setForeground(CYAN);
        button.setBorder(BorderFactory.createLineBorder(CYAN, 1));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setRolloverEnabled(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void setActive(JButton active) {
        for (JButton b : navButtons) {
            boolean isActive = (b == active);
            b.setBackground(isActive ? CYAN : NAV_BTN);
            b.setForeground(isActive ? BG : CYAN);
        }
    }

    private void stylePrimaryButton(JButton button) {
        button.setFont(mono(Font.BOLD, 14));
        button.setBackground(YELLOW);
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createLineBorder(YELLOW, 1));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleDangerButton(JButton button) {
        button.setFont(mono(Font.BOLD, 12));
        button.setBackground(MAGENTA);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    private void styleField(JTextField field) {
        field.setFont(mono(Font.PLAIN, 14));
        field.setBackground(BG);
        field.setForeground(CYAN);
        field.setCaretColor(CYAN);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    private JLabel heading(String text) {
        JLabel label = new JLabel(text.toUpperCase());
        label.setFont(mono(Font.BOLD, 26));
        label.setForeground(CYAN);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel subheading(String text) {
        JLabel label = new JLabel("// " + text);
        label.setFont(mono(Font.PLAIN, 13));
        label.setForeground(MAGENTA);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JLabel formLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(mono(Font.BOLD, 13));
        label.setForeground(MUTED);
        return label;
    }

    private JPanel makeCard(int maxHeight) {
        JPanel card = new JPanel(new BorderLayout(10, 10));
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        BorderFactory.createMatteBorder(0, 4, 0, 0, MAGENTA)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, maxHeight));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        return card;
    }

    private JScrollPane makeScrollPane(JPanel inner) {
        JScrollPane scrollPane = new JScrollPane(inner);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(BG);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        return scrollPane;
    }

    private JPanel makeListPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BG);
        return panel;
    }

    private JLabel emptyLabel(String text) {
        JLabel label = new JLabel("> " + text);
        label.setFont(mono(Font.ITALIC, 14));
        label.setForeground(MUTED);
        return label;
    }

    // ---------------------------------------------------------------
    // Events page
    // ---------------------------------------------------------------
    private void displayEvents(JPanel contentPanel) {

        contentPanel.removeAll();

        contentPanel.add(heading("Available Events"));
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(subheading("explore upcoming concerts, festivals and musicals"));
        contentPanel.add(Box.createVerticalStrut(22));

        JPanel eventsListPanel = makeListPanel();

        for (Event event : repository.getAllEvents()) {

            JPanel eventCard = makeCard(210);

            JLabel eventTitle = new JLabel(event.getEventName().toUpperCase());
            eventTitle.setFont(mono(Font.BOLD, 18));
            eventTitle.setForeground(CYAN);

            StringBuilder details = new StringBuilder();
            details.append("Type: ").append(event.getEventType()).append("\n");
            details.append("Date: ").append(event.getEventDate()).append("\n");
            details.append("Venue: ").append(event.getVenue()).append("\n");
            details.append("Address: ").append(event.getAddress()).append("\n");
            details.append("Ticket Price: £")
                   .append(String.format("%.2f", event.getTicketPrice()))
                   .append("\n");

            if (event instanceof Concert) {
                Concert concert = (Concert) event;
                details.append("Artist: ").append(concert.getArtistName()).append("\n");
                details.append("Supporting Act: ").append(concert.getSupportingAct());

            } else if (event instanceof MusicFestival) {
                MusicFestival festival = (MusicFestival) event;
                details.append("Line-up: ").append(festival.getLineUp()).append("\n");
                details.append("Duration: ").append(festival.getDuration()).append(" days");

            } else if (event instanceof Musical) {
                Musical musical = (Musical) event;
                details.append("Composer: ").append(musical.getComposer()).append("\n");
                details.append("Lead Cast: ").append(musical.getLeadCast());
            }

            JTextArea detailsArea = new JTextArea(details.toString());
            detailsArea.setFont(mono(Font.PLAIN, 13));
            detailsArea.setForeground(TEXT);
            detailsArea.setEditable(false);
            detailsArea.setOpaque(false);

            eventCard.add(eventTitle, BorderLayout.NORTH);
            eventCard.add(detailsArea, BorderLayout.CENTER);

            eventsListPanel.add(eventCard);
            eventsListPanel.add(Box.createVerticalStrut(15));
        }

        if (repository.getAllEvents().isEmpty()) {
            eventsListPanel.add(emptyLabel("No events available at the moment."));
        }

        contentPanel.add(makeScrollPane(eventsListPanel));

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ---------------------------------------------------------------
    // Add event page
    // ---------------------------------------------------------------
    private void displayAddEventForm(JPanel contentPanel) {

        contentPanel.removeAll();

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 14, 14));
        formPanel.setBackground(CARD);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CYAN, 1),
                BorderFactory.createEmptyBorder(22, 22, 22, 22)));
        formPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 400));
        formPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JComboBox<String> eventTypeCombo = new JComboBox<>(
                new String[]{"Concert", "Music Festival", "Musical"});
        eventTypeCombo.setFont(mono(Font.PLAIN, 14));
        eventTypeCombo.setBackground(NAV_BTN);
        eventTypeCombo.setForeground(CYAN);

        JTextField nameField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField venueField = new JTextField();
        JTextField addressField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField detail1Field = new JTextField();
        JTextField detail2Field = new JTextField();

        for (JTextField f : new JTextField[]{nameField, dateField, venueField,
                addressField, priceField, detail1Field, detail2Field}) {
            styleField(f);
        }

        JLabel detail1Label = formLabel("Artist Name:");
        JLabel detail2Label = formLabel("Supporting Act:");

        formPanel.add(formLabel("Event Type:"));
        formPanel.add(eventTypeCombo);
        formPanel.add(formLabel("Event Name:"));
        formPanel.add(nameField);
        formPanel.add(formLabel("Event Date (YYYY-MM-DD):"));
        formPanel.add(dateField);
        formPanel.add(formLabel("Venue:"));
        formPanel.add(venueField);
        formPanel.add(formLabel("Address:"));
        formPanel.add(addressField);
        formPanel.add(formLabel("Ticket Price (£):"));
        formPanel.add(priceField);
        formPanel.add(detail1Label);
        formPanel.add(detail1Field);
        formPanel.add(detail2Label);
        formPanel.add(detail2Field);

        eventTypeCombo.addActionListener(e -> {
            String selectedType = (String) eventTypeCombo.getSelectedItem();

            if (selectedType.equals("Concert")) {
                detail1Label.setText("Artist Name:");
                detail2Label.setText("Supporting Act:");
            } else if (selectedType.equals("Music Festival")) {
                detail1Label.setText("Festival Line-up:");
                detail2Label.setText("Duration (Days):");
            } else {
                detail1Label.setText("Composer:");
                detail2Label.setText("Lead Cast:");
            }

            detail1Field.setText("");
            detail2Field.setText("");
        });

        JButton saveButton = new JButton("SAVE EVENT");
        stylePrimaryButton(saveButton);
        saveButton.setPreferredSize(new Dimension(170, 42));
        saveButton.setMaximumSize(new Dimension(170, 42));

        saveButton.addActionListener(e -> {

            String eventType = (String) eventTypeCombo.getSelectedItem();
            String eventName = nameField.getText();
            String dateInput = dateField.getText();
            String venue = venueField.getText();
            String address = addressField.getText();
            String priceInput = priceField.getText();
            String detail1 = detail1Field.getText();
            String detail2 = detail2Field.getText();

            if (!InputValidator.isNotEmpty(eventName)
                    || !InputValidator.isNotEmpty(dateInput)
                    || !InputValidator.isNotEmpty(venue)
                    || !InputValidator.isNotEmpty(address)
                    || !InputValidator.isNotEmpty(priceInput)
                    || !InputValidator.isNotEmpty(detail1)
                    || !InputValidator.isNotEmpty(detail2)) {

                JOptionPane.showMessageDialog(contentPanel,
                        "Please complete all fields.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!InputValidator.isValidDate(dateInput)) {
                JOptionPane.showMessageDialog(contentPanel,
                        "Please enter a valid date (YYYY-MM-DD).",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!InputValidator.isValidPrice(priceInput)) {
                JOptionPane.showMessageDialog(contentPanel,
                        "Please enter a valid ticket price.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (eventType.equals("Music Festival")
                    && !InputValidator.isValidDuration(detail2)) {
                JOptionPane.showMessageDialog(contentPanel,
                        "Duration must be a positive whole number.",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                LocalDate eventDate = LocalDate.parse(dateInput);
                double ticketPrice = Double.parseDouble(priceInput);

                Event newEvent = EventFactory.createEvent(
                        eventType, eventName, eventDate,
                        venue, address, ticketPrice,
                        detail1, detail2);

                repository.addEvent(newEvent);

                notificationService.sendNotification(
                        "New event added: " + newEvent.getEventName());

                JOptionPane.showMessageDialog(contentPanel,
                        "Event added successfully!");

                displayEvents(contentPanel);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(contentPanel,
                        "Unable to add event: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        contentPanel.add(heading("Add New Event"));
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(subheading("enter the details of the event you want to register"));
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(formPanel);
        contentPanel.add(Box.createVerticalStrut(18));
        contentPanel.add(saveButton);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ---------------------------------------------------------------
    // Users page
    // ---------------------------------------------------------------
    private void displayUsers(JPanel contentPanel) {

        contentPanel.removeAll();

        JButton registerButton = new JButton("REGISTER NEW USER");
        stylePrimaryButton(registerButton);
        registerButton.setPreferredSize(new Dimension(220, 40));
        registerButton.setMaximumSize(new Dimension(220, 40));

        JPanel userListPanel = makeListPanel();

        for (User user : repository.getAllUsers()) {

            JPanel userCard = makeCard(95);

            JLabel userDetails = new JLabel(
                    "<html><b>" + user.getName() + "</b><br>"
                    + "<span style='color:#7A82AA'>" + user.getEmail() + "</span></html>");
            userDetails.setFont(mono(Font.PLAIN, 14));
            userDetails.setForeground(CYAN);

            JButton removeButton = new JButton("REMOVE");
            styleDangerButton(removeButton);

            removeButton.addActionListener(e -> {
                int result = JOptionPane.showConfirmDialog(contentPanel,
                        "Are you sure you want to remove " + user.getName() + "?",
                        "Confirm Removal", JOptionPane.YES_NO_OPTION);

                if (result == JOptionPane.YES_OPTION) {
                    repository.removeUser(user);
                    JOptionPane.showMessageDialog(contentPanel,
                            "User removed successfully!");
                    displayUsers(contentPanel);
                }
            });

            userCard.add(userDetails, BorderLayout.CENTER);
            userCard.add(removeButton, BorderLayout.EAST);

            userListPanel.add(userCard);
            userListPanel.add(Box.createVerticalStrut(12));
        }

        if (repository.getAllUsers().isEmpty()) {
            userListPanel.add(emptyLabel("No registered users yet."));
        }

        registerButton.addActionListener(e -> {

            String name = JOptionPane.showInputDialog(contentPanel, "Enter user's name:");
            if (!InputValidator.isNotEmpty(name)) {
                return;
            }

            String email = JOptionPane.showInputDialog(contentPanel, "Enter user's email:");
            if (!InputValidator.isNotEmpty(email)) {
                return;
            }

            User newUser = new User(name.trim(), email.trim());
            repository.addUser(newUser);

            notificationService.addObserver(notification -> {
                System.out.println("Notification for " + newUser.getName()
                        + ": " + notification.getMessage());
            });

            JOptionPane.showMessageDialog(contentPanel, "User registered successfully!");

            displayUsers(contentPanel);
        });

        contentPanel.add(heading("Manage Users"));
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(subheading("register and manage gigwatch users"));
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(registerButton);
        contentPanel.add(Box.createVerticalStrut(20));
        contentPanel.add(makeScrollPane(userListPanel));

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ---------------------------------------------------------------
    // Notifications page
    // ---------------------------------------------------------------
    private void displayNotifications(JPanel contentPanel) {

        contentPanel.removeAll();

        contentPanel.add(heading("Notifications"));
        contentPanel.add(Box.createVerticalStrut(8));
        contentPanel.add(subheading("all incoming transmissions from gigwatch"));
        contentPanel.add(Box.createVerticalStrut(22));

        JPanel notificationListPanel = makeListPanel();

        if (notificationService.getAllNotifications().isEmpty()) {
            notificationListPanel.add(emptyLabel("No notifications available."));

        } else {
            for (Notification notification : notificationService.getAllNotifications()) {

                JPanel notificationCard = makeCard(75);

                JLabel messageLabel = new JLabel("> " + notification.getMessage());
                messageLabel.setFont(mono(Font.PLAIN, 14));
                messageLabel.setForeground(TEXT);

                notificationCard.add(messageLabel, BorderLayout.CENTER);

                notificationListPanel.add(notificationCard);
                notificationListPanel.add(Box.createVerticalStrut(10));
            }
        }

        contentPanel.add(makeScrollPane(notificationListPanel));

        contentPanel.revalidate();
        contentPanel.repaint();
    }
}