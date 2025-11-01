import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainWindow extends JFrame {

    // Buttons and fields needed by TaskManager
    private JButton addTask;
    private JButton confirm;
    private JButton cancel;
    private JDialog addTaskDialog;
    private JTextField taskField;
    private JPanel taskPanel;

    private final TaskManager taskManager;

    public MainWindow() {
        setTitle("To-Do List Application");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        ImageIcon icon = new ImageIcon(getClass().getResource("/resources/applogo.png"));
        setIconImage(icon.getImage());

        taskManager = new TaskManager(this);

        // Listen for window close
        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                taskManager.handleWindowClosing();
            }
        });

        getContentPane().setBackground(new Color(235, 235, 235));
        setLayout(new BorderLayout());

        // Add Task button
        addTask = new JButton("Add Task");
        addTask.setPreferredSize(new Dimension(120, 35));
        addTask.setFocusable(false);
        addTask.setForeground(Color.white);
        addTask.setBackground(Color.green);
        addTask.addActionListener(taskManager);

        JPanel addButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 10));
        addButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        addButtonPanel.add(addTask);

        // Task panel
        taskPanel = new JPanel();
        taskPanel.setLayout(new BoxLayout(taskPanel, BoxLayout.Y_AXIS));
        taskPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        taskPanel.setBackground(Color.white);

        JScrollPane scrollPane = new JScrollPane(taskPanel);
        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);
        add(addButtonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Creates the Add Task dialog
    public void addTaskDialog() {
        addTaskDialog = new JDialog(this, "Add Task", true);
        addTaskDialog.setSize(450, 180);
        addTaskDialog.setResizable(false);
        addTaskDialog.setLocationRelativeTo(this);
        addTaskDialog.setLayout(new BorderLayout());
        ImageIcon icon = new ImageIcon(getClass().getResource("/resources/applogo.png"));
        addTaskDialog.setIconImage(icon.getImage());

        // Input field panel
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        inputPanel.setBorder(new EmptyBorder(30, 0, 0, 0));
        taskField = new JTextField(30);
        inputPanel.add(taskField);

        // Confirm and Cancel buttons
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        confirm = new JButton("Confirm");
        confirm.setPreferredSize(new Dimension(100, 35));
        confirm.setFocusable(false);
        confirm.setForeground(Color.white);
        confirm.setBackground(Color.green);
        confirm.addActionListener(taskManager);

        cancel = new JButton("Cancel");
        cancel.setPreferredSize(new Dimension(100, 35));
        cancel.setFocusable(false);
        cancel.setForeground(Color.white);
        cancel.setBackground(Color.red);
        cancel.addActionListener(taskManager);

        bottomPanel.add(confirm);
        bottomPanel.add(cancel);

        addTaskDialog.add(inputPanel, BorderLayout.CENTER);
        addTaskDialog.add(bottomPanel, BorderLayout.SOUTH);

        addTaskDialog.setVisible(true);
    }

  //creates closing dialog
    public JDialog createClosingDialog() {
    	JDialog closingDialog = new JDialog(this, "Thank You", true);
    	closingDialog.setResizable(false);
    	closingDialog.setSize(480, 180);
    	ImageIcon icon = new ImageIcon(getClass().getResource("/resources/applogo.png"));
        closingDialog.setIconImage(icon.getImage());
    	closingDialog.setLocationRelativeTo(this);
    	closingDialog.setLayout(new BorderLayout());

        JLabel message = new JLabel("Thank you for using the app!", SwingConstants.CENTER);
        message.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        closingDialog.add(message, BorderLayout.CENTER);

        closingDialog.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        return  closingDialog;
    }
    // getter methods
    public JButton getAddTaskButton() {
    	return addTask;
    }

    public JButton getConfirmButton() {
    	return confirm;
    }

    public JButton getCancelButton() {
    	return cancel;
    }
    public JDialog getAddTaskDialog() {
    	return addTaskDialog;
    }

    public JTextField getTaskField() {
    	return taskField;
    }

    public JPanel getTaskPanel() {
    	return taskPanel;
    }
}
