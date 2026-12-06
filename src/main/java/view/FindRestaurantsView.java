package view;

import interface_adapter.find_restaurants.FindRestaurantsController;
import interface_adapter.find_restaurants.FindRestaurantsState;
import interface_adapter.find_restaurants.FindRestaurantsViewModel;
import interface_adapter.find_restaurants.FindRestaurantsViewModelListener;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/** The Find Restaurants Nearby screen. */
public class FindRestaurantsView extends JPanel implements FindRestaurantsViewModelListener {
    private static final String MESSAGE_CARD = "message";
    private static final String LIST_CARD = "list";

    private final FindRestaurantsViewModel viewModel;
    private FindRestaurantsController controller;

    private final JComboBox<String> countryBox = new JComboBox<>();
    private final Map<String, String> codesByName = new HashMap<>();
    private final Map<String, String> namesByCode = new HashMap<>();
    private final JTextField addressField =
            new JTextField(25) {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (getText().isEmpty()) {
                        final Graphics2D g2 = (Graphics2D) g.create();
                        g2.setColor(Color.GRAY);
                        g2.setFont(getFont());
                        final Insets in = getInsets();
                        g2.drawString(
                                FindRestaurantsViewModel.ADDRESS_HINT,
                                in.left,
                                getHeight() / 2 + g2.getFontMetrics().getAscent() / 2 - 2);
                        g2.dispose();
                    }
                }
            };
    private final JTextField radiusField = new JTextField("2", 4);
    private final JButton searchButton = new JButton(FindRestaurantsViewModel.SEARCH_BUTTON_LABEL);
    private final JButton backButton = new JButton(FindRestaurantsViewModel.BACK_BUTTON_LABEL);
    private final JButton backToDiscoverButton =
            new JButton(FindRestaurantsViewModel.BACK_TO_DISCOVER_BUTTON_LABEL);
    private final JButton locationButton = new JButton("Use my location");
    private final DefaultListModel<String> listModel = new DefaultListModel<>();
    private final JList<String> resultsList = new JList<>(listModel);
    private final CardLayout cards = new CardLayout();
    private final JPanel resultsPanel = new JPanel(cards);
    private final JLabel messageLabel = new JLabel("", SwingConstants.CENTER);
    private final JLabel errorLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel matchedLabel = new JLabel(" ");

    /**
     * Builds the screen and registers it to hear about state changes.
     *
     * @param viewModel the view model holding this screen's state
     * @param countryNamesByCode country names keyed by their ISO alpha-3 codes
     */
    public FindRestaurantsView(
            FindRestaurantsViewModel viewModel, Map<String, String> countryNamesByCode) {
        this.viewModel = viewModel;
        viewModel.addListener(this);

        for (Map.Entry<String, String> entry : countryNamesByCode.entrySet()) {
            codesByName.put(entry.getValue(), entry.getKey());
            namesByCode.put(entry.getKey(), entry.getValue());
            countryBox.addItem(entry.getValue());
        }

        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // title, centered like the Profile page
        final JLabel title =
                new JLabel(FindRestaurantsViewModel.TITLE_LABEL, SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 24f));

        // search row, centered, no colons
        final JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        top.add(new JLabel(FindRestaurantsViewModel.COUNTRY_LABEL));
        top.add(countryBox);
        top.add(new JLabel(FindRestaurantsViewModel.ADDRESS_LABEL));
        top.add(addressField);
        top.add(new JLabel(FindRestaurantsViewModel.RADIUS_LABEL));
        top.add(radiusField);
        top.add(new JLabel(FindRestaurantsViewModel.KM_LABEL));
        top.add(searchButton);
        top.add(locationButton);

        final JPanel header = new JPanel(new BorderLayout());
        header.add(title, BorderLayout.NORTH);
        header.add(top, BorderLayout.CENTER);

        // "Results ------" header with the searching-near line under it
        final JLabel resultsLabel = new JLabel(FindRestaurantsViewModel.RESULTS_LABEL);
        resultsLabel.setFont(resultsLabel.getFont().deriveFont(Font.BOLD));
        final JPanel resultsHeader = new JPanel(new BorderLayout(10, 0));
        resultsHeader.add(resultsLabel, BorderLayout.WEST);
        resultsHeader.add(new JSeparator(), BorderLayout.CENTER);

        final JPanel resultsTop = new JPanel(new BorderLayout(0, 4));
        resultsTop.add(resultsHeader, BorderLayout.NORTH);
        resultsTop.add(matchedLabel, BorderLayout.SOUTH);

        final JPanel north = new JPanel(new BorderLayout());
        north.add(header, BorderLayout.NORTH);
        north.add(resultsTop, BorderLayout.SOUTH);
        add(north, BorderLayout.NORTH);

        // results area: a message card or the list card, never a blank box
        messageLabel.setForeground(Color.GRAY);
        resultsList.setCellRenderer(
                (list, value, index, selected, focus) -> {
                    final String[] parts = value.split(" - ", 2);
                    final StringBuilder html =
                            new StringBuilder("<html><b>" + escape(parts[0]) + "</b>");
                    if (parts.length > 1) {
                        html.append("<br><span style='font-size:90%;color:gray'>")
                                .append(escape(parts[1]).replace(" - ", " · "))
                                .append("</span>");
                    }
                    html.append("</html>");
                    final JLabel label = new JLabel(html.toString());
                    label.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
                    label.setOpaque(true);
                    label.setBackground(
                            selected ? list.getSelectionBackground() : list.getBackground());
                    return label;
                });
        resultsPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        resultsPanel.add(messageLabel, MESSAGE_CARD);
        resultsPanel.add(new JScrollPane(resultsList), LIST_CARD);
        add(resultsPanel, BorderLayout.CENTER);

        // centered, shorter buttons
        final JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        backToDiscoverButton.setVisible(false); // shown only when opened from Discover
        buttons.add(backToDiscoverButton);
        buttons.add(backButton);

        final JPanel bottom = new JPanel(new BorderLayout());
        errorLabel.setForeground(Color.RED);
        bottom.add(errorLabel, BorderLayout.NORTH);
        bottom.add(buttons, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        countryBox.addActionListener(
                event -> {
                    final String name = (String) countryBox.getSelectedItem();
                    if (name != null) {
                        viewModel.selectCountry(codesByName.get(name));
                    }
                });

        addressField
                .getDocument()
                .addDocumentListener(
                        new DocumentListener() {
                            @Override
                            public void insertUpdate(DocumentEvent e) {
                                viewModel.getState().setAddress(addressField.getText());
                            }

                            @Override
                            public void removeUpdate(DocumentEvent e) {
                                viewModel.getState().setAddress(addressField.getText());
                            }

                            @Override
                            public void changedUpdate(DocumentEvent e) {
                                viewModel.getState().setAddress(addressField.getText());
                            }
                        });

        searchButton.addActionListener(event -> search(false));
        locationButton.addActionListener(event -> search(true));

        // sync the state with the country the dropdown starts on
        final String first = (String) countryBox.getSelectedItem();
        if (first != null) {
            viewModel.selectCountry(codesByName.get(first));
        }
        stateChanged(); // draws the starting message even if the country didn't change
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private void showMessage(String text) {
        messageLabel.setForeground(Color.GRAY);
        messageLabel.setText(text);
        cards.show(resultsPanel, MESSAGE_CARD);
    }

    private void showError(String text) {
        messageLabel.setForeground(Color.RED);
        messageLabel.setText(text);
        cards.show(resultsPanel, MESSAGE_CARD);
    }

    /** Runs the search on a background thread so the window stays responsive. */
    private void search(boolean useCurrentLocation) {
        if (controller == null) {
            return;
        }
        final double radius;
        try {
            radius = Double.parseDouble(radiusField.getText().trim());
        } catch (NumberFormatException ex) {
            errorLabel.setText("Radius must be a number.");
            return;
        }
        final FindRestaurantsState state = viewModel.getState();
        state.setRadiusKm(radius);
        final String isoCode = state.getIsoCode();
        final String address = state.getAddress().trim();

        final int startedAt = viewModel.getGeneration();
        setSearching(true);
        new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                if (useCurrentLocation) {
                    controller.executeWithCurrentLocation(isoCode, radius);
                } else {
                    controller.execute(isoCode, address, radius);
                }
                return null;
            }

            @Override
            protected void done() {
                setSearching(false);
                if (viewModel.getGeneration() != startedAt) {
                    viewModel.reset(); // a logout happened mid-search: drop the late results
                    return;
                }
                try {
                    get();
                } catch (InterruptedException | ExecutionException ex) {
                    listModel.clear();
                    showError("Something went wrong. Please try again.");
                }
            }
        }.execute();
    }

    private void setSearching(boolean searching) {
        locationButton.setEnabled(!searching);
        searchButton.setEnabled(!searching);
        countryBox.setEnabled(!searching);
        addressField.setEnabled(!searching);
        radiusField.setEnabled(!searching);
        if (searching) {
            errorLabel.setText(" ");
            matchedLabel.setText(" ");
            listModel.clear();
            showMessage("Searching...");
        }
    }

    /**
     * Sets the controller that runs the search.
     *
     * @param controller the find restaurants controller
     */
    public void setFindRestaurantsController(FindRestaurantsController controller) {
        this.controller = controller;
    }

    /**
     * Sets what happens when the back button is pressed.
     *
     * @param action the action to run
     */
    public void setOnBack(Runnable action) {
        backButton.addActionListener(event -> action.run());
    }

    /**
     * Sets what happens when Back to Discover Dishes is pressed.
     *
     * @param action the action to run
     */
    public void setOnBackToDiscover(Runnable action) {
        backToDiscoverButton.addActionListener(event -> action.run());
    }

    @Override
    public void stateChanged() {
        // the presenter may call this from the background thread
        if (!SwingUtilities.isEventDispatchThread()) {
            SwingUtilities.invokeLater(this::stateChanged);
            return;
        }
        final FindRestaurantsState state = viewModel.getState();
        showCountry(state.getIsoCode());
        if (!addressField.getText().equals(state.getAddress())) {
            addressField.setText(state.getAddress());
        }

        final List<String> lines = state.getResultLines();
        final String error = state.getErrorMessage();
        listModel.clear();
        lines.forEach(listModel::addElement);
        final boolean searched = !state.getMatchedLocation().isEmpty();
        if (!lines.isEmpty()) {
            cards.show(resultsPanel, LIST_CARD);
        } else if (!error.isEmpty()) {
            showError(error);
        } else {
            showMessage(
                    FindRestaurantsViewModel.initialMessage(
                            namesByCode.get(state.getIsoCode())));
        }

        // the error already shows in the middle when there are no results
        errorLabel.setText(!lines.isEmpty() && !error.isEmpty() ? error : " ");
        matchedLabel.setText(
                searched
                        ? "Searching near: " + state.getMatchedLocation()
                                + "  ·  " + lines.size() + " found"
                        : " ");
        backToDiscoverButton.setVisible(state.isOpenedFromDiscover());
    }

    /**
     * Selects the given country in the dropdown.
     *
     * @param isoCode the ISO alpha-3 code of the country
     */
    public void showCountry(String isoCode) {
        final String name = namesByCode.get(isoCode);
        if (name != null && !name.equals(countryBox.getSelectedItem())) {
            countryBox.setSelectedItem(name);
        }
    }
}
