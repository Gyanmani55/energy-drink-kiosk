package CIT130;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class EnergyDrinkKiosk extends JFrame {

    private final Map<String, Double> prices = new LinkedHashMap<>();
    private final Map<String, Integer> cart = new LinkedHashMap<>();

    private JTextArea cartArea;
    private JLabel totalLabel;

    public EnergyDrinkKiosk() {

        setTitle("EnergyRush Kiosk");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        prices.put("EnergyRush Original", 2.99);
        prices.put("Blue Blast", 3.29);
        prices.put("Tropical Green", 3.19);
        prices.put("Orange Charge", 3.09);
        prices.put("Berry Power", 3.49);

        createInterface();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(16, 18, 24));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel("⚡ ENERGYRUSH KIOSK");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        mainPanel.add(title, BorderLayout.NORTH);

        JPanel productsPanel = new JPanel(
                new GridLayout(0, 2, 15, 15)
        );

        productsPanel.setBackground(new Color(16, 18, 24));

        for (Map.Entry<String, Double> entry : prices.entrySet()) {

            String name = entry.getKey();
            double price = entry.getValue();

            JPanel productPanel = new JPanel();
            productPanel.setLayout(
                    new BoxLayout(productPanel, BoxLayout.Y_AXIS)
            );

            productPanel.setBackground(new Color(27, 30, 39));
            productPanel.setBorder(
                    BorderFactory.createEmptyBorder(15, 15, 15, 15)
            );

            JLabel nameLabel = new JLabel(name);
            nameLabel.setForeground(Color.WHITE);
            nameLabel.setFont(
                    new Font("Arial", Font.BOLD, 18)
            );

            JLabel priceLabel = new JLabel(
                    String.format("$%.2f", price)
            );

            priceLabel.setForeground(
                    new Color(0, 230, 118)
            );

            priceLabel.setFont(
                    new Font("Arial", Font.BOLD, 20)
            );

            JButton addButton = new JButton("ADD TO ORDER");

            addButton.setBackground(
                    new Color(255, 23, 68)
            );

            addButton.setForeground(Color.WHITE);

            addButton.addActionListener(e -> addToCart(name));

            productPanel.add(nameLabel);
            productPanel.add(Box.createVerticalStrut(10));
            productPanel.add(priceLabel);
            productPanel.add(Box.createVerticalStrut(15));
            productPanel.add(addButton);

            productsPanel.add(productPanel);
        }

        JScrollPane productScroll =
                new JScrollPane(productsPanel);

        productScroll.setBorder(null);

        mainPanel.add(productScroll, BorderLayout.CENTER);

        // Cart

        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));

        cartPanel.setBackground(
                new Color(27, 30, 39)
        );

        cartPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel cartTitle = new JLabel("YOUR ORDER");

        cartTitle.setForeground(Color.WHITE);

        cartTitle.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        cartArea = new JTextArea();

        cartArea.setEditable(false);

        cartArea.setBackground(
                new Color(20, 22, 29)
        );

        cartArea.setForeground(Color.WHITE);

        cartArea.setFont(
                new Font("Monospaced", Font.PLAIN, 15)
        );

        JScrollPane cartScroll =
                new JScrollPane(cartArea);

        totalLabel = new JLabel("Total: $0.00");

        totalLabel.setForeground(
                new Color(0, 230, 118)
        );

        totalLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        JButton checkoutButton =
                new JButton("CHECKOUT");

        checkoutButton.setBackground(
                new Color(0, 200, 83)
        );

        checkoutButton.setForeground(Color.WHITE);

        checkoutButton.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        checkoutButton.addActionListener(
                e -> checkout()
        );

        JButton clearButton =
                new JButton("CLEAR ORDER");

        clearButton.addActionListener(
                e -> clearCart()
        );

        JPanel bottom = new JPanel(
                new GridLayout(3, 1, 5, 5)
        );

        bottom.setBackground(
                new Color(27, 30, 39)
        );

        bottom.add(totalLabel);
        bottom.add(checkoutButton);
        bottom.add(clearButton);

        cartPanel.add(cartTitle, BorderLayout.NORTH);
        cartPanel.add(cartScroll, BorderLayout.CENTER);
        cartPanel.add(bottom, BorderLayout.SOUTH);

        mainPanel.add(cartPanel, BorderLayout.EAST);

        add(mainPanel);

        updateCart();
    }

    private void addToCart(String product) {

        cart.put(
                product,
                cart.getOrDefault(product, 0) + 1
        );

        updateCart();
    }

    private void removeFromCart(String product) {

        if (!cart.containsKey(product)) {
            return;
        }

        int quantity = cart.get(product);

        if (quantity <= 1) {
            cart.remove(product);
        } else {
            cart.put(product, quantity - 1);
        }

        updateCart();
    }

    private void clearCart() {

        cart.clear();
        updateCart();
    }

    private double calculateTotal() {

        double total = 0;

        for (Map.Entry<String, Integer> item : cart.entrySet()) {

            double price = prices.get(item.getKey());

            total += price * item.getValue();
        }

        return total;
    }

    private void updateCart() {

        StringBuilder text = new StringBuilder();

        if (cart.isEmpty()) {

            text.append("Your order is empty.");

        } else {

            for (Map.Entry<String, Integer> item :
                    cart.entrySet()) {

                String name = item.getKey();
                int quantity = item.getValue();
                double price = prices.get(name);

                text.append(name)
                        .append("\n");

                text.append("  ")
                        .append(quantity)
                        .append(" x $")
                        .append(String.format("%.2f", price))
                        .append("\n\n");
            }
        }

        cartArea.setText(text.toString());

        totalLabel.setText(
                String.format(
                        "Total: $%.2f",
                        calculateTotal()
                )
        );
    }

    private void checkout() {

        if (cart.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a drink first.",
                    "Empty Order",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        double total = calculateTotal();

        int result = JOptionPane.showConfirmDialog(
                this,
                String.format(
                        "Your total is $%.2f.\n\n"
                                + "Complete purchase?",
                        total
                ),
                "Checkout",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                    this,
                    String.format(
                            "Thank you for your purchase!\n\n"
                                    + "Total: $%.2f",
                            total
                    ),
                    "Purchase Complete",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearCart();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            EnergyDrinkKiosk kiosk =
                    new EnergyDrinkKiosk();

            kiosk.setVisible(true);
        });
    }
}