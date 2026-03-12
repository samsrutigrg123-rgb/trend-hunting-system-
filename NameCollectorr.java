import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class NameCollectorr {

    public static void main(String[] args) {
        //Create the fame
        JFrame frame = new JFrame("Name Collector");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLayout(new FlowLayout());
        
        // Create components
        JLabel nameLabel = new JLabel("Enter your name:");
        JTextField nameField = new JTextField(15);
        JButton submitButton = new JButton("Submit");

        //Add components to the frame
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(submitButton);
        // Add action listener to the button
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String userName = nameField.getText();
                if (!userName.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Hello, " + userName + "!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Please enter a name.", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // Make the frame visible
        frame.setLocationRelativeTo(null); // Center the window
        frame.setVisible(true);
    }
}


