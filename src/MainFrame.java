
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MainFrame extends JFrame {

    private SongDAO dao = new SongDAO();
    private ArrayList<Song> songs = new ArrayList<>();
    private int selectedId = -1;

    private Color background = new Color(24, 25, 43);
    private Color panelColor = new Color(38, 39, 62);
    private Color purple = new Color(151, 113, 235);
    private Color textColor = new Color(240, 238, 250);
    private Color softText = new Color(175, 172, 195);

    private JTextField txtTitle = new JTextField();
    private JTextField txtArtistId = new JTextField();
    private JTextField txtGenreId = new JTextField();
    private JTextField txtDuration = new JTextField();

    private JButton btnAdd = new JButton("Add Song");
    private JButton btnUpdate = new JButton("Update");
    private JButton btnDelete = new JButton("Delete");
    private JButton btnClear = new JButton("Clear");

    private JLabel lblStatus = new JLabel("Ready");
    private JLabel lblTotal = new JLabel("0");

    private DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID", "Title", "Artist", "Genre", "Duration (detik)"}, 0);

    private JTable table = new JTable(model);

    public MainFrame() {
        setTitle("Euphonia - Music Library");
        setSize(950, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(background);
        setLayout(new BorderLayout(15, 15));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(background);
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 5, 25));

        JLabel title = new JLabel("EUPHONIA");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(purple);

        JLabel subtitle = new JLabel("Your personal music library");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setForeground(softText);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(background);
        titlePanel.add(title);
        titlePanel.add(subtitle);

        header.add(titlePanel, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(background);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 25, 15, 25));

        JPanel formPanel = new JPanel(new BorderLayout(10, 15));
        formPanel.setBackground(panelColor);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(65, 62, 95)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JLabel formTitle = new JLabel("Manage Your Songs");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        formTitle.setForeground(textColor);

        JPanel form = new JPanel(new GridLayout(2, 4, 12, 10));
        form.setBackground(panelColor);

        form.add(createLabel("Song Title"));
        form.add(createLabel("Artist ID"));
        form.add(createLabel("Genre ID"));
        form.add(createLabel("Duration (detik)"));

        styleField(txtTitle);
        styleField(txtArtistId);
        styleField(txtGenreId);
        styleField(txtDuration);

        form.add(txtTitle);
        form.add(txtArtistId);
        form.add(txtGenreId);
        form.add(txtDuration);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        buttons.setBackground(panelColor);

        styleButton(btnAdd, purple);
        styleButton(btnUpdate, new Color(65, 170, 160));
        styleButton(btnDelete, new Color(215, 90, 110));
        styleButton(btnClear, new Color(90, 91, 115));

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnClear);

        JPanel formContent = new JPanel(new BorderLayout(10, 12));
        formContent.setBackground(panelColor);
        formContent.add(formTitle, BorderLayout.NORTH);
        formContent.add(form, BorderLayout.CENTER);
        formContent.add(buttons, BorderLayout.SOUTH);

        formPanel.add(formContent, BorderLayout.CENTER);

        JPanel tablePanel = new JPanel(new BorderLayout(10, 12));
        tablePanel.setBackground(panelColor);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(65, 62, 95)),
            BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JPanel tableHeader = new JPanel(new BorderLayout());
        tableHeader.setBackground(panelColor);

        JLabel tableTitle = new JLabel("Music Collection");
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        tableTitle.setForeground(textColor);

        JPanel totalPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        totalPanel.setBackground(panelColor);

        JLabel totalText = new JLabel("Total Songs:");
        totalText.setForeground(softText);
        totalText.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        lblTotal.setForeground(purple);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));

        totalPanel.add(totalText);
        totalPanel.add(lblTotal);

        tableHeader.add(tableTitle, BorderLayout.WEST);
        tableHeader.add(totalPanel, BorderLayout.EAST);

        table.setBackground(new Color(45, 46, 70));
        table.setForeground(textColor);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(32);
        table.setSelectionBackground(new Color(91, 73, 135));
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(65, 65, 90));
        table.setShowVerticalLines(false);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getTableHeader().setBackground(new Color(57, 55, 83));
        table.getTableHeader().setForeground(textColor);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(new Color(45, 46, 70));

        tablePanel.add(tableHeader, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBackground(new Color(31, 32, 51));
        statusPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        lblStatus.setForeground(softText);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        statusPanel.add(lblStatus, BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(background);
        content.add(formPanel, BorderLayout.NORTH);
        content.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(content, BorderLayout.CENTER);
        mainPanel.add(statusPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();

            if (row >= 0 && row < songs.size()) {
                Song s = songs.get(row);
                selectedId = s.getId();

                txtTitle.setText(s.getTitle());
                txtArtistId.setText(String.valueOf(s.getArtistId()));
                txtGenreId.setText(s.getGenreId() == null ? "" : String.valueOf(s.getGenreId()));
                txtDuration.setText(String.valueOf(s.getDuration()));
            }
        });

        btnAdd.addActionListener(e -> {
            Song song = readForm(0);
            if (song == null) return;

            setControlsEnabled(false);
            lblStatus.setText("Saving song...");

            new Thread(() -> {
                try {
                    dao.insert(song);

                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Song added successfully!");
                        clearForm();
                        loadTable();
                        setControlsEnabled(true);
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Error: " + ex.getMessage());
                        setControlsEnabled(true);
                    });
                }
            }).start();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this, "Pilih lagu di tabel terlebih dahulu");
                return;
            }

            Song song = readForm(selectedId);
            if (song == null) return;

            setControlsEnabled(false);
            lblStatus.setText("Updating song...");

            new Thread(() -> {
                try {
                    dao.update(song);

                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Song updated successfully!");
                        clearForm();
                        loadTable();
                        setControlsEnabled(true);
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Error: " + ex.getMessage());
                        setControlsEnabled(true);
                    });
                }
            }).start();
        });

        btnDelete.addActionListener(e -> {
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(this, "Pilih lagu di tabel terlebih dahulu");
                return;
            }

            int pilihan = JOptionPane.showConfirmDialog(
                this, "Yakin ingin menghapus lagu ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION);

            if (pilihan != JOptionPane.YES_OPTION) return;

            int id = selectedId;
            setControlsEnabled(false);
            lblStatus.setText("Deleting song...");

            new Thread(() -> {
                try {
                    dao.delete(id);

                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Song deleted successfully!");
                        clearForm();
                        loadTable();
                        setControlsEnabled(true);
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        lblStatus.setText("Error: " + ex.getMessage());
                        setControlsEnabled(true);
                    });
                }
            }).start();
        });

        btnClear.addActionListener(e -> clearForm());

        loadTable();
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(softText);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return label;
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(51, 52, 77));
        field.setForeground(textColor);
        field.setCaretColor(Color.WHITE);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(78, 75, 108)),
            BorderFactory.createEmptyBorder(7, 9, 7, 9)));
    }

    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(9, 17, 9, 17));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void setControlsEnabled(boolean enabled) {
        txtTitle.setEnabled(enabled);
        txtArtistId.setEnabled(enabled);
        txtGenreId.setEnabled(enabled);
        txtDuration.setEnabled(enabled);
        btnAdd.setEnabled(enabled);
        btnUpdate.setEnabled(enabled);
        btnDelete.setEnabled(enabled);
        btnClear.setEnabled(enabled);
        table.setEnabled(enabled);
    }

    private void loadTable() {
        new Thread(() -> {
            try {
                ArrayList<Song> hasil = dao.getAll();

                SwingUtilities.invokeLater(() -> {
                    songs = hasil;
                    model.setRowCount(0);

                    for (Song s : songs) {
                        model.addRow(new Object[]{
                            s.getId(), s.getTitle(), s.getArtistName(),
                            s.getGenreName(), s.getDuration()
                        });
                    }

                    lblTotal.setText(String.valueOf(songs.size()));
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() ->
                    lblStatus.setText("Gagal memuat data: " + ex.getMessage()));
            }
        }).start();
    }

    private Song readForm(int id) {
        String title = txtTitle.getText().trim();

        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title tidak boleh kosong");
            return null;
        }

        try {
            int artistId = Integer.parseInt(txtArtistId.getText().trim());
            int duration = Integer.parseInt(txtDuration.getText().trim());

            String genreText = txtGenreId.getText().trim();
            Integer genreId = genreText.isEmpty() ? null : Integer.parseInt(genreText);

            if (artistId <= 0 || duration < 0 || (genreId != null && genreId <= 0)) {
                JOptionPane.showMessageDialog(this, "Masukkan angka yang valid");
                return null;
            }

            return new Song(id, title, artistId, genreId, duration);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Artist ID, Genre ID, dan Duration harus berupa angka");
            return null;
        }
    }

    private void clearForm() {
        selectedId = -1;
        txtTitle.setText("");
        txtArtistId.setText("");
        txtGenreId.setText("");
        txtDuration.setText("");
        table.clearSelection();
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}