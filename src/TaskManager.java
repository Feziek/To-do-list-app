import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TaskManager implements ActionListener {
    private final MainWindow window;

    public TaskManager(MainWindow window) {
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        if (source == window.getAddTaskButton()) {
            window.addTaskDialog();
        } else if (source == window.getConfirmButton()) {
            String text = window.getTaskField().getText().trim();
            if (!text.isEmpty()) {
                addTask(text);
                window.getAddTaskDialog().dispose();
            } else {
            	JOptionPane.showMessageDialog(window, "Please enter a task","Warning", JOptionPane.WARNING_MESSAGE);
            }
        } else if (source == window.getCancelButton()) {
            window.getAddTaskDialog().dispose();
        }
    }

    public void attachTaskListeners(Task task) {
    	
    	task.getDeleteButton().addActionListener(new ActionListener() {
    		//delete task
    		@Override
    		public void actionPerformed (ActionEvent e) {
    			window.getTaskPanel().remove(task.getPanel());
                window.getTaskPanel().revalidate();
                window.getTaskPanel().repaint();
    		}
    	});
    			
         // Checkbox
        task.getCheckBox().addActionListener(new ActionListener() {
        	@Override
        	public void actionPerformed(ActionEvent e) {
        		task.toggleCompleted();
        	}
        });
    }
    // Adds task to the main window
    public void addTask(String text) {
    	Task task = new Task(text);
    	window.getTaskPanel().add(task.getPanel());         
        window.getTaskPanel().revalidate();
        window.getTaskPanel().repaint();

        attachTaskListeners(task);
    }	

    public void handleWindowClosing() {
        // closing dialog object
        JDialog closingDialog = window.createClosingDialog();
        closingDialog.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                // If user clicks X, terminates app immediately
                window.dispose();
                System.exit(0);
            }
        });

        // 5-seconds auto-close timer
        Timer timer = new Timer(5000, new ActionListener() {
        	@Override
        	public void actionPerformed (ActionEvent e) {
        		if (closingDialog.isShowing()) {
                	closingDialog.dispose();
                    window.dispose();
                    System.exit(0);
                }
        	}            
        });
        timer.setRepeats(false);
        timer.start();

        closingDialog.setVisible(true);
    }
}
