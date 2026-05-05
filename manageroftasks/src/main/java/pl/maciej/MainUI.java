package pl.maciej;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;

public class MainUI {
    private TaskManager taskManager;
    private JFrame frame;

    public MainUI(){
        this.taskManager = new TaskManager();
        initializeGUI();
    }

    private void initializeGUI(){
        frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        JButton btnView = new JButton("View tasks");
        JButton btnAdd = new JButton("Add task");
        JButton btnDelete = new JButton("Delete task");
        JButton btnExit = new JButton("Exit");
        

        btnView.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAdd.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnDelete.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnExit.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnView.addActionListener(e -> {
            System.out.println("Opening tasks...");
            java.util.List<Task> getAllTasks = taskManager.getAllTasks();
            if(getAllTasks.isEmpty()){
                JOptionPane.showMessageDialog(frame, "There are no tasks. Add some!", "Your tasks", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            StringBuilder sb = new StringBuilder("List of your tasks: \n\n");
            for (int i = 0; i < getAllTasks.size(); i++){
                Task t = getAllTasks.get(i);
                sb.append(i+1).append(". ").append(t.getTaskName()).append(" Deadline: ").append(t.getDeadline().toString()).append(")\n");
            }
            JOptionPane.showMessageDialog(frame, sb.toString(), "Your tasks:", JOptionPane.PLAIN_MESSAGE);
        });
        btnAdd.addActionListener(e -> {
            System.out.println("Opening task adding...");
            String taskName = JOptionPane.showInputDialog(frame, "Enter new task's name: ");
            if(taskName != null && !taskName.trim().isEmpty()){
                LocalDateTime deadline = LocalDateTime.now().plusDays(1);
                Task newTask = new Task(taskName, deadline);
                taskManager.addTask(newTask);
                JOptionPane.showMessageDialog(frame, "Succes! Your task "+taskName+" has been saved!");
            }
        });
        btnDelete.addActionListener(e -> {
            System.out.println("Opening task deleting...");
            String taskToDelete = JOptionPane.showInputDialog(frame, "Enter task's name that you want to delete:");
            if (taskToDelete != null && !taskToDelete.trim().isEmpty()){
                java.util.List<Task> allTasks = taskManager.getAllTasks();
                int foundIndex = -1;

                for (int i = 0; i < allTasks.size(); i++){
                    Task t = allTasks.get(i);
                    if (taskToDelete.equals(t.getTaskName())){
                        foundIndex = i;
                        break;
                    } 
                }
                if (foundIndex != -1){
                    taskManager.deleteTasks(foundIndex);
                    JOptionPane.showMessageDialog(frame, "Succes! Your task "+ taskToDelete + " has been deleted!");
                } else{
                    JOptionPane.showMessageDialog(frame, "Task not found");
                }
            }
        });
        btnExit.addActionListener(e ->{
            System.out.println("Exiting...");
            System.exit(0);
        });

        panel.add(btnView);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnAdd);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnDelete);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(btnExit);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));

        frame.add(panel);
        frame.setLocationRelativeTo(null);
    }

    public void showWindow(){
        frame.setVisible(true);
    }
}
