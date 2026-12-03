import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;

public class Main extends JFrame {

    private static final String[] CHEMICAL_ELEMENTS = {
            "H", "He",
            "Li", "Be", "B", "C", "N", "O", "F", "Ne",
            "Na", "Mg", "Al", "Si", "P", "S", "Cl", "Ar",
            "K", "Ca", "Sc", "Ti", "V", "Cr", "Mn", "Fe", "Co", "Ni", "Cu", "Zn",
            "Ga", "Ge", "As", "Se", "Br", "Kr",
            "Rb", "Sr", "Y", "Zr", "Nb", "Mo", "Tc", "Ru", "Rh", "Pd", "Ag", "Cd",
            "In", "Sn", "Sb", "Te", "I", "Xe",
            "Cs", "Ba", "La", "Ce", "Pr", "Nd", "Pm", "Sm", "Eu", "Gd", "Tb", "Dy",
            "Ho", "Er", "Tm", "Yb", "Lu", "Hf", "Ta", "W", "Re", "Os", "Ir", "Pt",
            "Au", "Hg", "Tl", "Pb", "Bi", "Po", "At", "Rn",
            "Fr", "Ra", "Ac", "Th", "Pa", "U", "Np", "Pu", "Am", "Cm", "Bk", "Cf",
            "Es", "Fm", "Md", "No", "Lr", "Rf", "Db", "Sg", "Bh", "Hs", "Mt", "Ds",
            "Rg", "Cn", "Nh", "Fl", "Mc", "Lv", "Ts", "Og"
    };

    public static boolean isElement(String element) {
        for (String chemicalElement : CHEMICAL_ELEMENTS) {
            if (chemicalElement.equals(element)) {
                return true;
            }
        }
        return false;
    }

    public Main() {
        setTitle("Химический калькулятор");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showMenu();
        setVisible(true);
    }

    Color background = new Color(220, 235, 250);

    // Главное меню — две кнопки по центру окна.
    public void showMenu() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());


        panel.setBackground(background);

        JPanel buttons = new JPanel();
        buttons.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttons.setBackground(background);

        JButton start = new JButton("Калькулятор");
        JButton exit = new JButton("Выход");

        start.setFont(start.getFont().deriveFont(16f));
        exit.setFont(exit.getFont().deriveFont(16f));

        start.setPreferredSize(new Dimension(180, 60));
        exit.setPreferredSize(new Dimension(180, 60));

        buttons.add(start);
        buttons.add(exit);
        panel.add(buttons);

        start.addActionListener(e -> showCalculator());
        exit.addActionListener(e -> System.exit(0));

        setContentPane(panel);
        revalidate();
        repaint();
    }

    // Экран калькулятора: ввод уравнения и вывод состава веществ.
    public void showCalculator() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(background);

        JPanel content = new JPanel();
        content.setLayout(new BorderLayout(0, 15));
        content.setPreferredSize(new Dimension(600, 420));
        content.setBackground(background);

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BorderLayout(10, 0));
        inputPanel.setBackground(background);

        JLabel label = new JLabel("Введите уравнение:");
        JTextField input = new JTextField();
        JButton enter = new JButton("Ввод");

        // Размеры текста
        label.setFont(label.getFont().deriveFont(16f));
        input.setFont(input.getFont().deriveFont(18f));
        enter.setFont(enter.getFont().deriveFont(14f));

        // Размер кнопки и предпочтительная высота поля
        enter.setPreferredSize(new Dimension(100, 40));
        input.setPreferredSize(new Dimension(250, 40));

        // Расположение элементов
        inputPanel.add(label, BorderLayout.WEST);
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(enter, BorderLayout.EAST);

        JTextArea result = new JTextArea();
        String startText = """
                 Введите уравнение и нажмите «Ввод»
                        Пример: Fe + O2 = Fe2O3 
                                        H2 + O2 = H2O
                    
                 Можно также вводить отдельные формулы через +
                        Пример: H2SO4 + CH3COOH + NaCl
                    
                 Ввод скобок и коэффициентов перед веществами пока что не поддерживается""";
        result.setFont(result.getFont().deriveFont(14f));
        result.setEditable(false);
        result.setLineWrap(true);
        result.setWrapStyleWord(true);
        result.setText(startText);

        JScrollPane scrollPane = new JScrollPane(result);

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout(FlowLayout.CENTER,20, 0));

        JButton reset = new JButton("Сброс");
        reset.setFont(reset.getFont().deriveFont(14f));
        reset.setPreferredSize(new Dimension(140, 40));
        bottomPanel.add(reset);

        JButton back = new JButton("Назад");
        back.setFont(back.getFont().deriveFont(14f));
        back.setPreferredSize(new Dimension(140, 40));
        bottomPanel.add(back);

        bottomPanel.setBackground(background);

        content.add(inputPanel, BorderLayout.NORTH);
        content.add(scrollPane, BorderLayout.CENTER);
        content.add(bottomPanel, BorderLayout.SOUTH);
        panel.add(content);

        // Считаем атомы после нажатия на кнопку «Ввод».
        enter.addActionListener(e -> {
            String reaction = input.getText();
            result.setText(analyzeReaction(reaction));
        });

        // Также можно нажать Enter прямо в строке ввода.
        input.addActionListener(e -> enter.doClick());
        back.addActionListener(e -> showMenu());
        reset.addActionListener(e -> result.setText(startText));

        setContentPane(panel);
        revalidate();
        repaint();
    }

    // Разделение уравнения на реагенты и продукты.
    public static String analyzeReaction(String reaction) {
        reaction = reaction.trim();
        reaction = reaction.replace("->", "=");
        reaction = reaction.replace("→", "=");

        if (reaction.isEmpty()) {
            return "Ошибка: введите формулу или уравнение.";
        }

        // Сохраняем возможность вводить формулы без знака =.
        if (!reaction.contains("=")) {
            return analyzeSide(reaction);
        }

        String[] sides = reaction.split("=", -1);
        if (sides.length != 2) {
            return "Ошибка: в уравнении должен быть один знак =.";
        }

        String left = analyzeSide(sides[0]);
        if (left.startsWith("Ошибка")) {
            return "Ошибка в реагентах:\n" + left;
        }

        String right = analyzeSide(sides[1]);
        if (right.startsWith("Ошибка")) {
            return "Ошибка в продуктах:\n" + right;
        }

        return "Реагенты:\n\n" + left + "\n" + "Продукты:\n\n" + right;
    }

    // Разделение одной стороны уравнения на отдельные вещества.
    public static String analyzeSide(String side) {
        String[] substances = side.split("\\+", -1);
        String answer = "";

        for (int i = 0; i < substances.length; i++) {
            String formula = substances[i].trim();

            if (formula.isEmpty()) {
                return "Ошибка: пропущено вещество между разделителями.";
            }

            String current = countAtoms(formula);
            if (current.startsWith("Ошибка")) {
                return "Ошибка в формуле " + formula + ":\n" + current;
            }

            answer += current + "\n";
        }

        return answer;
    }

    // Подсчёт атомов в одной простой формуле, например H2O или Fe2O3.
    public static String countAtoms(String formula) {
        if (formula.isEmpty()) {
            return "Ошибка: сначала введите химическую формулу.";
        }


        // Ключ — символ элемента, значение — количество его атомов.
        LinkedHashMap<String, Integer> atoms = new LinkedHashMap<>();

        int i = 0;
        while (i < formula.length()) {
            char letter = formula.charAt(i);

            // Каждый новый элемент начинается с заглавной латинской буквы.
            if (letter < 'A' || letter > 'Z') {
                return "Ошибка в формуле. Пример правильного ввода: H2O.\n"
                        + "Пока нельзя вводить скобки, коэффициенты и пробелы внутри формулы.\n"
                        + "Используйте латиницу.";
            }

            String element = "" + letter;
            i++;

            // Вторая буква символа элемента может быть строчной: Fe, Na, Cl.
            if (i < formula.length()) {
                char next = formula.charAt(i);
                if (next >= 'a' && next <= 'z') {
                    element += next;

                    i++;
                }
            }

            if (!isElement(element)) {
                return "Ошибка: элемента " + element + " не существует!";
            }

            // Число после символа: H2 означает два атома H.
            int quantity = 0;
            boolean hasNumber = false;
            while (i < formula.length()) {
                char digit = formula.charAt(i);

                if (digit < '0' || digit > '9') {
                    break;
                }
                //Fe2O3
                if (!hasNumber && digit == '0') {
                    return "Ошибка: число атомов элемента не должно начинаться с нуля!";
                }

                hasNumber = true;
                if (quantity > 100000) {
                    return "Ошибка: слишком большое количество атомов.";
                }
                quantity = quantity * 10 + (digit - '0');
                i++;
            }

            // Если число не написано, значит у элемента один атом.
            if (!hasNumber) {
                quantity = 1;
            }
            if (quantity == 0) {
                return "Ошибка: число атомов не может быть нулём.";
            }

            // Если элемент уже встречался, прибавляем его атомы.
            // Пример: в CH3COOH углерод C встречается дважды.

            atoms.put(element, atoms.getOrDefault(element, 0) + quantity);
        }

        String answer = "В формуле " + formula + ":\n\n";
        for (String element : atoms.keySet()) {
            int count = atoms.get(element);
            answer += "Элемент " + element + " — " + count
                    + " " + atomWord(count) + "\n";
        }
        return answer;
    }

    // Правильное окончание: 1 атом, 2 атома, 5 атомов и тд.
    public static String atomWord(int count) {
        if (count % 100 >= 11 && count % 100 <= 14) {
            return "атомов";
        }
        if (count % 10 == 1) {
            return "атом";
        }
        if (count % 10 >= 2 && count % 10 <= 4) {
            return "атома";
        }
        return "атомов";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
