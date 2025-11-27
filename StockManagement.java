import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;



interface Manageable {
    String getName();
    int getQuantity();
    double getPrice();
}


class Item implements Manageable {
    protected String name;
    protected int quantity;
    protected double price;

    public Item(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}


class Product extends Item {
    public Product(String name, int quantity, double price) {
        super(name, quantity, price);
    }
}


class WelcomeFrame extends JFrame {
    public WelcomeFrame() {
        setTitle("Welcome");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("WELCOME VIKRAM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));

        JButton enterBtn = new JButton("ENTER SHOP");
        enterBtn.setFont(new Font("Arial", Font.BOLD, 14));

        enterBtn.addActionListener(e -> {
            dispose();
            new StockManagementGUI();
        });

        add(title, BorderLayout.CENTER);
        add(enterBtn, BorderLayout.SOUTH);

        setVisible(true);
    }
}


class StockManagementGUI extends JFrame {
    private ArrayList<Product> stockList = new ArrayList<>();
    private DefaultTableModel model;

    public StockManagementGUI() {
        setTitle("Stock Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        model = new DefaultTableModel(new String[]{"Name", "Qty", "Price"}, 0);
        JTable table = new JTable(model);

        JTextField nameField = new JTextField(10);
        JTextField qtyField = new JTextField(5);
        JTextField priceField = new JTextField(5);

        JButton addBtn = new JButton("Add Product");

       
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int qty = Integer.parseInt(qtyField.getText());
                double price = Double.parseDouble(priceField.getText());

                Product p = new Product(name, qty, price);
                stockList.add(p);

                model.addRow(new Object[]{name, qty, price});
                nameField.setText("");
                qtyField.setText("");
                priceField.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid details!");
            }
        });

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Qty:"));
        inputPanel.add(qtyField);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(priceField);
        inputPanel.add(addBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }
}


public class StockManagement {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeFrame());
    }
}
