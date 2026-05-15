package org.example;
import javax.swing.*;
import java.awt.*;

public class Main{
    public static void main(String[] args) {

        GradesSystem.loadData();

        JFrame frame = new JFrame("Gradess");
        frame.setSize(1100, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top panel holding title + buttons
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Gradess", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Subject");
        JButton removeButton = new JButton("Remove Subject");
        JButton modifyGrade = new JButton("Change Grade");
        JButton theAverage = new JButton("Display Average");

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(modifyGrade);
        buttonPanel.add(theAverage);

        topPanel.add(Box.createVerticalStrut(20));
        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(buttonPanel);

        frame.add(topPanel, BorderLayout.NORTH);

        // Center panel holding input field + result label
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> subjectList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(subjectList);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(400, 300));

        centerPanel.add(scrollPane);
        for (Subject subject : GradesSystem.subjects) {
            listModel.addElement(subject.name + "-" + subject.grade);
        }

        JTextField inputField = new JTextField();
        inputField.setMaximumSize(new Dimension(300, 40));
        inputField.setAlignmentX(Component.CENTER_ALIGNMENT);
        inputField.setVisible(false);

        JLabel resultLabel = new JLabel("");
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalStrut(20));
        centerPanel.add(inputField);
        centerPanel.add(Box.createVerticalStrut(10));
        centerPanel.add(resultLabel);

        frame.add(centerPanel, BorderLayout.CENTER);

        String[] currentAction = {""};

        addButton.addActionListener(e -> {
            currentAction[0] = "add";
            inputField.setVisible(true);
            frame.revalidate();
        });

        removeButton.addActionListener(e -> {
            currentAction[0] = "remove";
            inputField.setVisible(true);
            frame.revalidate();
        });

        modifyGrade.addActionListener(e -> {
            currentAction[0] = "modify";
            inputField.setVisible(true);
            frame.revalidate();
        });

        theAverage.addActionListener(e -> {
            double avg = GradesSystem.theAverage();
            if(avg == -1){
                resultLabel.setText("The list is empty.");
            } else {
                resultLabel.setText("Average: " + avg);
            }
            frame.revalidate();
        });

        String[] modifyStep = {""};

        inputField.addActionListener(e ->{

            String text = inputField.getText();

            if(currentAction[0].equals("add")){
                GradesSystem.addSubject(text);
                GradesSystem.saveData();
                listModel.clear();
                for (Subject subject : GradesSystem.subjects){
                    listModel.addElement(subject.name + "-" + subject.grade);
                }
            }
            else if (currentAction[0].equals("remove")) {
                GradesSystem.removeSubject(text);
                GradesSystem.saveData();
                listModel.clear();
                for(Subject subject : GradesSystem.subjects){
                    listModel.addElement(subject.name + "-" + subject.grade);
                }
            }
            else if (currentAction[0].equals("modify")){
                if(modifyStep[0].equals("")){
                    modifyStep[0] = text;
                    inputField.setText("");
                    return;
                } else {
                    GradesSystem.changeGrade(modifyStep[0], Integer.parseInt(text));
                    GradesSystem.saveData();
                    modifyStep[0] = "";
                    listModel.clear();
                    for(Subject subject : GradesSystem.subjects){
                        listModel.addElement(subject.name + "-" + subject.grade);
                    }

                }

            }
            inputField.setText("");
            inputField.setVisible(false);
            frame.revalidate();

        });

        frame.setVisible(true);

    }
}