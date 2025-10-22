package ru.vsu.oop.koneva.task12;

import ru.vsu.oop.koneva.task1.MyStringUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class StringUtilsGUI extends JFrame {
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JTextField additionalField1;
    private JTextField additionalField2;
    private JComboBox<String> operationComboBox;
    private JLabel param1Label, param2Label;

    public StringUtilsGUI() {
        setTitle("MyStringUtils GUI Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 550);
        setLocationRelativeTo(null);

        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        inputTextArea = new JTextArea(5, 40);
        inputTextArea.setLineWrap(true);
        outputTextArea = new JTextArea(5, 40);
        outputTextArea.setLineWrap(true);
        outputTextArea.setEditable(false);

        additionalField1 = new JTextField(25);
        additionalField2 = new JTextField(25);

        param1Label = new JLabel("Параметр 1:");
        param2Label = new JLabel("Параметр 2:");

        String[] operations = {
                "Выберите операцию",
                "toUpperCase - В верхний регистр",
                "toLowerCase - В нижний регистр",
                "equalsIgnoreCase - Сравнение строк",
                "split - Разделение строки",
                "join - Объединение в строку",
                "replace - Замена подстроки",
                "indexOf - Поиск подстроки",
                "format - Форматирование",
                "trim - Удаление пробелов",
                "reverse - Переворот строки"
        };
        operationComboBox = new JComboBox<>(operations);

        operationComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateFieldsVisibility();
            }
        });
    }

    private void layoutComponents() {
        setLayout(new BorderLayout(10, 10));

        JPanel operationPanel = new JPanel(new FlowLayout());
        operationPanel.add(new JLabel("Операция:"));
        operationPanel.add(operationComboBox);

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.setBorder(BorderFactory.createTitledBorder("Входная строка/данные"));
        inputPanel.add(new JScrollPane(inputTextArea), BorderLayout.CENTER);

        JLabel inputHint = new JLabel("Для join: вводите элементы через запятую");
        inputHint.setForeground(Color.GRAY);
        inputPanel.add(inputHint, BorderLayout.SOUTH);

        JPanel additionalPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        additionalPanel.setBorder(BorderFactory.createTitledBorder("Дополнительные параметры"));
        additionalPanel.add(param1Label);
        additionalPanel.add(additionalField1);
        additionalPanel.add(param2Label);
        additionalPanel.add(additionalField2);

        JPanel outputPanel = new JPanel(new BorderLayout());
        outputPanel.setBorder(BorderFactory.createTitledBorder("Результат"));
        outputPanel.add(new JScrollPane(outputTextArea), BorderLayout.CENTER);


        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton executeButton = new JButton("Выполнить операцию");
        executeButton.addActionListener(new ExecuteButtonListener());

        JButton clearButton = new JButton("Очистить всё");
        clearButton.addActionListener(e -> {
            inputTextArea.setText("");
            outputTextArea.setText("");
            additionalField1.setText("");
            additionalField2.setText("");
        });

        buttonPanel.add(executeButton);
        buttonPanel.add(clearButton);


        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(operationPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(additionalPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(outputPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(buttonPanel);

        add(mainPanel, BorderLayout.CENTER);
        updateFieldsVisibility();
    }

    private void updateFieldsVisibility() {
        String selectedOp = (String) operationComboBox.getSelectedItem();

        if (selectedOp == null) return;

        additionalField1.setText("");
        additionalField2.setText("");

        if (selectedOp.contains("equalsIgnoreCase")) {
            param1Label.setText("Вторая строка:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);

        } else if (selectedOp.contains("split")) {
            param1Label.setText("Разделитель:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);

        } else if (selectedOp.contains("join")) {
            param1Label.setText("Разделитель:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);

        } else if (selectedOp.contains("replace")) {
            param1Label.setText("Что заменять:");
            param2Label.setText("На что заменять:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(true);
            additionalField2.setVisible(true);

        } else if (selectedOp.contains("indexOf")) {
            param1Label.setText("Что искать:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);

        } else if (selectedOp.contains("format")) {
            param1Label.setText("Аргументы через запятую:");
            param1Label.setVisible(true);
            additionalField1.setVisible(true);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);

        } else {
            param1Label.setVisible(false);
            additionalField1.setVisible(false);
            param2Label.setVisible(false);
            additionalField2.setVisible(false);
        }

        revalidate();
        repaint();
    }

    private class ExecuteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String operation = (String) operationComboBox.getSelectedItem();
                String input = inputTextArea.getText().trim();
                String param1 = additionalField1.getText().trim();
                String param2 = additionalField2.getText().trim();

                if (operation.contains("Выберите операцию")) {
                    JOptionPane.showMessageDialog(StringUtilsGUI.this,
                            "Выберите операцию из списка!", "Ошибка", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String result = executeOperation(operation, input, param1, param2);
                outputTextArea.setText(result);

            } catch (Exception ex) {
                outputTextArea.setText("Ошибка выполнения: " + ex.getMessage());
            }
        }

        private String executeOperation(String operation, String input, String param1, String param2) {
            if (operation.contains("toUpperCase")) {
                return "Результат: " + MyStringUtils.toUpperCase(input);

            } else if (operation.contains("toLowerCase")) {
                return "Результат: " + MyStringUtils.toLowerCase(input);

            } else if (operation.contains("equalsIgnoreCase")) {
                if (param1.isEmpty()) {
                    return "Ошибка: Введите вторую строку для сравнения";
                }
                boolean equals = MyStringUtils.equalsIgnoreCase(input, param1);
                return "Строки '" + input + "' и '" + param1 + "' \nравны (без учета регистра): " + equals;

            } else if (operation.contains("split")) {
                if (param1.isEmpty()) {
                    return "Ошибка: Введите разделитель";
                }
                char delimiter = param1.charAt(0);
                String[] parts = MyStringUtils.split(input, delimiter);
                StringBuilder sb = new StringBuilder();
                sb.append("Разделено на ").append(parts.length).append(" частей:\n");
                for (int i = 0; i < parts.length; i++) {
                    sb.append(i + 1).append(": '").append(parts[i]).append("'\n");
                }
                return sb.toString();

            } else if (operation.contains("join")) {
                if (input.isEmpty()) {
                    return "Ошибка: Введите элементы через запятую в основном поле";
                }
                String[] joinArray = input.split(",");
                // Чистим пробелы вокруг элементов
                for (int i = 0; i < joinArray.length; i++) {
                    joinArray[i] = joinArray[i].trim();
                }
                String separator = param1.isEmpty() ? "," : param1;
                String joined = MyStringUtils.join(joinArray, separator);
                return "Объединено " + joinArray.length + " элементов:\n" + joined;

            } else if (operation.contains("replace")) {
                if (param1.isEmpty()) {
                    return "Ошибка: Укажите что заменять";
                }
                return "Результат замены: " + MyStringUtils.replace(input, param1, param2);

            } else if (operation.contains("indexOf")) {
                if (param1.isEmpty()) {
                    return "Ошибка: Укажите что искать";
                }
                int index = MyStringUtils.indexOf(input, param1);
                if (index != -1) {
                    return "Подстрока '" + param1 + "' найдена в позиции: " + index;
                } else {
                    return "Подстрока '" + param1 + "' не найдена";
                }

            } else if (operation.contains("format")) {
                if (param1.isEmpty()) {
                    return "Ошибка: Введите аргументы через запятую";
                }
                String[] formatArgs = param1.split(",");
                for (int i = 0; i < formatArgs.length; i++) {
                    formatArgs[i] = formatArgs[i].trim();
                }
                return "Форматированный результат: " + MyStringUtils.format(input, (Object[]) formatArgs);

            } else if (operation.contains("trim")) {
                return "Результат: '" + MyStringUtils.trim(input) + "'";

            } else if (operation.contains("reverse")) {
                return "Перевернутая строка: " + MyStringUtils.reverse(input);

            } else {
                return "Неизвестная операция";
            }
        }
    }


    public static void launch() {
        SwingUtilities.invokeLater(() -> new StringUtilsGUI().setVisible(true));
    }

    }
