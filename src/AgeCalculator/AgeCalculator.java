import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.DateTimeParseException;

public class AgeCalculator extends JFrame {
    private JComboBox<Integer> cbDay;
    private JComboBox<Integer> cbMonth;
    private JComboBox<Integer> cbYear;
    private JButton btnCalculate;
    private JButton btnReset;
    private JLabel lblResult;

    public AgeCalculator() {
        setTitle("Aplikasi Penghitung Umur");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 240);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lblInstr = new JLabel("Masukkan tanggal lahir:");
        lblInstr.setBounds(20, 10, 200, 25);
        panel.add(lblInstr);

        cbDay = new JComboBox<>();
        for (int d = 1; d <= 31; d++) cbDay.addItem(d);
        cbDay.setBounds(20, 45, 80, 28);
        panel.add(cbDay);

        cbMonth = new JComboBox<>();
        for (int m = 1; m <= 12; m++) cbMonth.addItem(m);
        cbMonth.setBounds(120, 45, 80, 28);
        panel.add(cbMonth);

        cbYear = new JComboBox<>();
        int currentYear = LocalDate.now().getYear();
        for (int y = currentYear; y >= 1900; y--) cbYear.addItem(y);
        cbYear.setBounds(220, 45, 100, 28);
        panel.add(cbYear);

        JLabel lblHint = new JLabel("Format: Hari  Bulan  Tahun");
        lblHint.setBounds(20, 75, 260, 20);
        panel.add(lblHint);

        btnCalculate = new JButton("Hitung Umur");
        btnCalculate.setBounds(20, 105, 140, 30);
        panel.add(btnCalculate);

        btnReset = new JButton("Reset");
        btnReset.setBounds(180, 105, 100, 30);
        panel.add(btnReset);

        lblResult = new JLabel("Hasil: -");
        lblResult.setBounds(20, 150, 380, 30);
        lblResult.setFont(lblResult.getFont().deriveFont(Font.BOLD, 14f));
        panel.add(lblResult);

        btnCalculate.addActionListener(e -> calculateAge());
        btnReset.addActionListener(e -> resetForm());
        cbMonth.addActionListener(e -> adjustDays());
        cbYear.addActionListener(e -> adjustDays());

        getContentPane().add(panel);
    }

    private void adjustDays() {
        int selectedDay = (Integer) cbDay.getSelectedItem();
        int month = (Integer) cbMonth.getSelectedItem();
        int year = (Integer) cbYear.getSelectedItem();

        int maxDays;
        try {
            YearMonth ym = YearMonth.of(year, month);
            maxDays = ym.lengthOfMonth();
        } catch (DateTimeException ex) {
            maxDays = 31;
        }

        cbDay.removeAllItems();
        for (int d = 1; d <= maxDays; d++) cbDay.addItem(d);
        if (selectedDay <= maxDays) cbDay.setSelectedItem(selectedDay);
    }

    private void calculateAge() {
        int day = (Integer) cbDay.getSelectedItem();
        int month = (Integer) cbMonth.getSelectedItem();
        int year = (Integer) cbYear.getSelectedItem();

        try {
            LocalDate birth = LocalDate.of(year, month, day);
            LocalDate today = LocalDate.now();

            if (birth.isAfter(today)) {
                JOptionPane.showMessageDialog(this,
                    "Tanggal lahir tidak boleh di masa depan.",
                    "Input salah", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Period p = Period.between(birth, today);
            int years = p.getYears();
            int months = p.getMonths();
            int days = p.getDays();

            lblResult.setText(String.format("Hasil: %d tahun, %d bulan, %d hari", years, months, days));
        } catch (DateTimeParseException | DateTimeException ex) {
            JOptionPane.showMessageDialog(this,
                "Tanggal tidak valid. Periksa kembali input.",
                "Input salah", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        cbDay.setSelectedIndex(0);
        cbMonth.setSelectedIndex(0);
        cbYear.setSelectedIndex(cbYear.getItemCount() - 1);
        lblResult.setText("Hasil: -");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new AgeCalculator().setVisible(true));
    }
}
