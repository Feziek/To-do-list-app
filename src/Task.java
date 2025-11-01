import javax.swing.*;
import java.awt.*;

public class Task {
    private final String text;
    private final JPanel panel;
    private final JCheckBox checkBox;
    private final JLabel label;
    private final JButton deleteButton;

    public Task(String text) {
        this.text = text;
        // panel for task
        panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(0, 40));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
        //label for tasks
        label = new JLabel("<html><center>" + text + "</center></html>");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        //checkbox
        checkBox = new JCheckBox();
        checkBox.setBackground(Color.WHITE);
        //icons for checkbox:
        //unchecked icon
        ImageIcon uncheckedIcon = new ImageIcon(getClass().getResource("/resources/unchecked.png"));
        checkBox.setIcon(uncheckedIcon);
        //checked icon
        ImageIcon checkedIcon = new ImageIcon(
            new ImageIcon(getClass().getResource("/resources/checked.png"))
                .getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH)
        );
        checkBox.setSelectedIcon(checkedIcon);
        //delete button
        deleteButton = new JButton("Delete");
        deleteButton.setPreferredSize(new Dimension(70, 30));
        deleteButton.setForeground(Color.WHITE);
        deleteButton.setBackground(Color.RED);
        deleteButton.setFocusPainted(false);
        deleteButton.setBorder(BorderFactory.createLineBorder(new Color(220, 53, 69), 1, true));

        panel.add(checkBox, BorderLayout.WEST);
        panel.add(label, BorderLayout.CENTER);
        panel.add(deleteButton, BorderLayout.EAST);
    }
    //getter methods
    public JPanel getPanel() {
    	return panel; }
    public JCheckBox getCheckBox() {
    	return checkBox; 
    	}
    public JButton getDeleteButton() {
    	return deleteButton; 
    	}
    // toggle effect on checkbox
    public void toggleCompleted() {
        if (checkBox.isSelected()) {
        	label.setText("<html><i><strike>" + text + "</strike></i></html>");
            label.setForeground(Color.GRAY);
            panel.setBackground(new Color(220, 220, 220)); 
        } else {
            label.setText("<html><center>" + text + "</center></html>");
            label.setForeground(Color.BLACK);
            panel.setBackground(Color.white); 
        }
    }
}
