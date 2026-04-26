import javax.swing.*;
import java.awt.*;

public class Main {
	static double balance = 0;
    public static void main(String[] args) {
        JFrame frame = new JFrame("Bank Balance");
        frame.setSize(500, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(3, 1));
        
        // FIRST PANEL
        JPanel askBalancePanel = new JPanel();
        JLabel promptLabel = new JLabel("What is your balance?");
        JTextField balanceDisplay = new JTextField(10);
        JButton submitButton = new JButton("Submit");
        askBalancePanel.add(promptLabel);
        askBalancePanel.add(balanceDisplay);
        askBalancePanel.add(submitButton);
        //SECOND PANEL
        JPanel outputPanel = new JPanel();
        JLabel displayLabel = new JLabel(" ");
        outputPanel.add(displayLabel);
        //THIRD PANEL
        JPanel actionPanel = new JPanel();
        JButton depositButton = new JButton("Make a Deposit");
        JButton withdrawalButton = new JButton("Make a Withdrawal");
        actionPanel.add(depositButton);
        actionPanel.add(withdrawalButton);
        actionPanel.setVisible(false);
        
        frame.add(askBalancePanel);
        frame.add(outputPanel);
        frame.add(actionPanel);
        frame.setVisible(true);
        
        //GETTING BALANCE AMOUNT
        submitButton.addActionListener(e -> {
            String input = balanceDisplay.getText();
            try {
                balance = Double.parseDouble(input);
                displayLabel.setText("Your balance is: $" + balance);
                balanceDisplay.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid number.");
            }
            displayLabel.setText("Current balance: $ " + balance);
            balanceDisplay.setText("");
            actionPanel.setVisible(true);
            frame.add(outputPanel);
            frame.add(actionPanel);
        });
        //GETTING WITHDRAWAL AMOUNT
        withdrawalButton.addActionListener(e->{
        	frame.remove(askBalancePanel);
        	JLabel withdrawalLabel = new JLabel("Enter withdrawal amount:");
            JTextField withdrawalField = new JTextField(10);
            JButton submitDepositButton = new JButton("Submit Withdrawal");
            
            JPanel depositPanel = new JPanel();
            depositPanel.add(withdrawalLabel);
            depositPanel.add(withdrawalField);
            depositPanel.add(submitDepositButton);
            
            frame.remove(askBalancePanel);
            frame.add(depositPanel,0);
            frame.revalidate();
            frame.repaint();
            submitDepositButton.addActionListener(ev -> {
                String inputText = withdrawalField.getText().trim();
                try {
                    double depositAmount = Double.parseDouble(inputText);
                    balance -= depositAmount;
                    JOptionPane.showMessageDialog(frame, "Withdrawal of $" + depositAmount + " successful.");
                    withdrawalField.setText(""); 
                    withdrawalField.setText("");
                    displayLabel.setText("Your balance is: $" + balance);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number.");
                }
            });
        });
        //CONFIRM MAKE A DEPOSIT
        depositButton.addActionListener(e-> {
        	frame.remove(askBalancePanel);
        	JLabel depositLabel = new JLabel("Enter deposit amount:");
            JTextField depositField = new JTextField(10);
            JButton submitDepositButton = new JButton("Submit Deposit");
            
            JPanel depositPanel = new JPanel();
            depositPanel.add(depositLabel);
            depositPanel.add(depositField);
            depositPanel.add(submitDepositButton);
            
            frame.remove(askBalancePanel);
            frame.add(depositPanel,0);
            frame.revalidate();
            frame.repaint();
            submitDepositButton.addActionListener(ev -> {
                String inputText = depositField.getText().trim();
                try {
                    double depositAmount = Double.parseDouble(inputText);
                    balance += depositAmount;
                    JOptionPane.showMessageDialog(frame, "Deposit of $" + depositAmount + " successful.");
                    depositField.setText(""); 
                    depositField.setText("");
                    displayLabel.setText("Your balance is: $" + balance);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid number.");
                }
        });
        
        });
   
}
}
