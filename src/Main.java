import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    public Main() {
        setTitle("Химический калькулятор");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showMenu(); // вызавает метод "Главное меню"

        setVisible(true); // показывает окно
    }

    // Главное меню
    public void showMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        JPanel buttons = new JPanel();

        buttons.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));

        JButton start = new JButton("Калькулятор");
        JButton exit = new JButton("Выход");

        buttons.add(start);
        buttons.add(exit);

        panel.add(buttons);


        start.addActionListener(e -> showCalculator());
        exit.addActionListener(e -> System.exit(0));

        start.setPreferredSize(new Dimension(140, 40));
        exit.setPreferredSize(new Dimension(140, 40));


        setContentPane(panel);
        revalidate();
        repaint();
    }

    // Экран ввода реакции
    public void showCalculator() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        JPanel elements = new JPanel();

        elements.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));

        JLabel label = new JLabel("Введите реакцию:");
        JTextField input = new JTextField(20);
        JButton back = new JButton("Назад");

        back.setPreferredSize(new Dimension(140, 40));
        label.setPreferredSize(new Dimension(140, 40));
        input.setPreferredSize(new Dimension(140, 40));

        elements.add(label);
        elements.add(input);
        elements.add(back);

        panel.add(elements);

        back.addActionListener(e -> showMenu());

        setContentPane(panel);
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}