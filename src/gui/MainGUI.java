package gui;

import db.OracleConnection;
import models.*;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class MainGUI extends JFrame {

    // ── Colours
    private static final Color BG_DARK      = new Color(18,  18,  18);
    private static final Color BG_PANEL     = new Color(28,  28,  30);
    private static final Color BG_CARD      = new Color(38,  38,  42);
    private static final Color BG_FIELD     = new Color(50,  50,  55);
    private static final Color ACCENT       = new Color(99,  102, 241);
    private static final Color DANGER       = new Color(239, 68,  68);
    private static final Color SUCCESS      = new Color(34,  197, 94);
    private static final Color WARNING      = new Color(234, 179, 8);
    private static final Color TEXT_PRIMARY = new Color(245, 245, 245);
    private static final Color TEXT_MUTED   = new Color(160, 160, 170);
    private static final Color BORDER_COLOR = new Color(60,  60,  67);

    // ── Fonts
    private static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD,  22);
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD,  14);
    private static final Font FONT_BODY   = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD,  12);
    private static final Font FONT_STAT   = new Font("Segoe UI", Font.BOLD,  32);
    private static final Font FONT_STAT_L = new Font("Segoe UI", Font.PLAIN, 12);

    // ── State
    private JPanel     sidebarPanel;
    private JPanel     contentPanel;
    private CardLayout cardLayout;
    private JLabel     statusLabel;
    private Connection con;

    // ── Dashboard stat labels (kept as fields so we can refresh them)
    private JLabel statPersons;
    private JLabel statDoctors;
    private JLabel statAdopters;
    private JLabel statAdmins;
    private JLabel statAnimals;
    private JLabel statAvailable;
    private JLabel statAdopted;
    private JLabel statShelters;

    // ── Dashboard recent-animals model (kept to refresh)
    private DefaultTableModel dashRecentModel;

    // ══════════════════════════════════════════════
    //  CONSTRUCTOR
    // ══════════════════════════════════════════════
    public MainGUI() {
        con = OracleConnection.getConnection();

        setTitle("ARAMS  Animal Rescue & Adoption Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 780);
        setMinimumSize(new Dimension(1000, 620));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        buildTopBar();
        buildSidebar();
        buildContent();
        buildStatusBar();
    }

    // ══════════════════════════════════════════════
    //  TOP BAR
    // ══════════════════════════════════════════════
    private void buildTopBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_PANEL);
        top.setPreferredSize(new Dimension(0, 54));
        top.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        JLabel logo = new JLabel("   ARAMS");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        logo.setForeground(ACCENT);
        top.add(logo, BorderLayout.WEST);

        JLabel sub = new JLabel("Animal Rescue & Adoption Management System   ");
        sub.setFont(FONT_SMALL);
        sub.setForeground(TEXT_MUTED);
        top.add(sub, BorderLayout.EAST);

        add(top, BorderLayout.NORTH);
    }

    // ══════════════════════════════════════════════
    //  SIDEBAR
    // ══════════════════════════════════════════════
    private void buildSidebar() {
        sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setBackground(BG_PANEL);
        sidebarPanel.setPreferredSize(new Dimension(200, 0));
        sidebarPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_COLOR));

        sidebarPanel.add(Box.createVerticalStrut(20));
        sidebarPanel.add(sidebarLabel("OVERVIEW"));
        sidebarPanel.add(Box.createVerticalStrut(4));
        sidebarPanel.add(sidebarBtn("Dashboard", "DASHBOARD"));

        sidebarPanel.add(Box.createVerticalStrut(16));
        sidebarPanel.add(sidebarLabel("MANAGE"));
        sidebarPanel.add(Box.createVerticalStrut(4));
        sidebarPanel.add(sidebarBtn("Persons",  "PERSON"));
        sidebarPanel.add(sidebarBtn("Doctors",  "DOCTOR"));
        sidebarPanel.add(sidebarBtn("Adopters", "ADOPTER"));
        sidebarPanel.add(sidebarBtn("Admins",   "ADMIN"));
        sidebarPanel.add(sidebarBtn("Shelters", "SHELTER"));
        sidebarPanel.add(sidebarBtn("Animals",  "ANIMAL"));
        sidebarPanel.add(Box.createVerticalGlue());

        add(sidebarPanel, BorderLayout.WEST);
    }

    private JLabel sidebarLabel(String text) {
        JLabel lbl = new JLabel("  " + text);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        return lbl;
    }

    private JButton sidebarBtn(String text, String card) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setForeground(TEXT_PRIMARY);
        btn.setBackground(BG_PANEL);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(BG_CARD); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(BG_PANEL); }
        });

        btn.addActionListener(e -> {
            cardLayout.show(contentPanel, card);
            setStatus("Viewing: " + card);
        });

        return btn;
    }

    // ══════════════════════════════════════════════
    //  CONTENT
    // ══════════════════════════════════════════════
    private void buildContent() {
        cardLayout   = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG_DARK);

        contentPanel.add(buildDashboardPanel(), "DASHBOARD");
        contentPanel.add(buildPersonPanel(),    "PERSON");
        contentPanel.add(buildDoctorPanel(),    "DOCTOR");
        contentPanel.add(buildAdopterPanel(),   "ADOPTER");
        contentPanel.add(buildAdminPanel(),     "ADMIN");
        contentPanel.add(buildShelterPanel(),   "SHELTER");
        contentPanel.add(buildAnimalPanel(),    "ANIMAL");

        cardLayout.show(contentPanel, "DASHBOARD");
        add(contentPanel, BorderLayout.CENTER);
    }

    // ══════════════════════════════════════════════
    //  STATUS BAR
    // ══════════════════════════════════════════════
    private void buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_PANEL);
        bar.setPreferredSize(new Dimension(0, 28));
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        statusLabel = new JLabel("  Ready");
        statusLabel.setFont(FONT_SMALL);
        statusLabel.setForeground(TEXT_MUTED);
        bar.add(statusLabel, BorderLayout.WEST);

        JLabel conn = new JLabel(con != null ? "  Connected  " : "  Disconnected  ");
        conn.setFont(FONT_SMALL);
        conn.setForeground(con != null ? SUCCESS : DANGER);
        bar.add(conn, BorderLayout.EAST);

        add(bar, BorderLayout.SOUTH);
    }

    private void setStatus(String msg) {
        statusLabel.setText("  " + msg);
    }

    // ══════════════════════════════════════════════
    //  DASHBOARD
    // ══════════════════════════════════════════════
    private JPanel buildDashboardPanel() {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(22, 24, 14, 24));
        JLabel ttl = new JLabel("Dashboard");
        ttl.setFont(FONT_TITLE);
        ttl.setForeground(TEXT_PRIMARY);
        header.add(ttl, BorderLayout.WEST);
        root.add(header, BorderLayout.NORTH);

        // ── Stat cards grid — uses GridLayout so cards always stretch to fill
        JPanel grid = new JPanel(new GridLayout(2, 4, 14, 14));
        grid.setBackground(BG_DARK);
        grid.setBorder(BorderFactory.createEmptyBorder(0, 24, 16, 24));

        statPersons   = new JLabel("0"); statPersons.setFont(FONT_STAT);
        statDoctors   = new JLabel("0"); statDoctors.setFont(FONT_STAT);
        statAdopters  = new JLabel("0"); statAdopters.setFont(FONT_STAT);
        statAdmins    = new JLabel("0"); statAdmins.setFont(FONT_STAT);
        statAnimals   = new JLabel("0"); statAnimals.setFont(FONT_STAT);
        statAvailable = new JLabel("0"); statAvailable.setFont(FONT_STAT);
        statAdopted   = new JLabel("0"); statAdopted.setFont(FONT_STAT);
        statShelters  = new JLabel("0"); statShelters.setFont(FONT_STAT);

        grid.add(buildStatCard("Total Persons",   statPersons,   ACCENT));
        grid.add(buildStatCard("Doctors",         statDoctors,   new Color(168, 85,  247)));
        grid.add(buildStatCard("Adopters",        statAdopters,  new Color(236, 72,  153)));
        grid.add(buildStatCard("Admins",          statAdmins,    WARNING));
        grid.add(buildStatCard("Total Animals",   statAnimals,   new Color(20,  184, 166)));
        grid.add(buildStatCard("Available",       statAvailable, SUCCESS));
        grid.add(buildStatCard("Adopted",         statAdopted,   ACCENT));
        grid.add(buildStatCard("Shelters",        statShelters,  new Color(249, 115, 22)));

        root.add(grid, BorderLayout.CENTER);

        // ── Recent animals table
        JPanel bottomWrapper = new JPanel(new BorderLayout());
        bottomWrapper.setBackground(BG_DARK);
        bottomWrapper.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        JLabel recentLbl = new JLabel("Recently Rescued Animals");
        recentLbl.setFont(FONT_HEADER);
        recentLbl.setForeground(TEXT_MUTED);
        recentLbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        bottomWrapper.add(recentLbl, BorderLayout.NORTH);

        String[] cols = {"ID", "Name", "Species", "Breed", "Rescue Date", "Status", "Shelter"};
        dashRecentModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable recentTable = new JTable(dashRecentModel);
        styleTable(recentTable);

        JScrollPane scroll = new JScrollPane(recentTable);
        scroll.setBackground(BG_CARD);
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        bottomWrapper.add(scroll, BorderLayout.CENTER);

        root.add(bottomWrapper, BorderLayout.SOUTH);

        // Initial load
        refreshDashboard();

        return root;
    }

    // Build one stat card with a pre-created label
    private JPanel buildStatCard(String label, JLabel valueLabel, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 6));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)
            )
        ));

        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_STAT_L);
        lbl.setForeground(TEXT_MUTED);

        valueLabel.setForeground(accent);

        card.add(lbl,        BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);
        return card;
    }

    // Called after every insert / update / delete across ALL panels
    private void refreshDashboard() {
        statPersons.setText(  String.valueOf(countQuery("SELECT COUNT(*) FROM PERSON")));
        statDoctors.setText(  String.valueOf(countQuery("SELECT COUNT(*) FROM DOCTOR")));
        statAdopters.setText( String.valueOf(countQuery("SELECT COUNT(*) FROM ADOPTER")));
        statAdmins.setText(   String.valueOf(countQuery("SELECT COUNT(*) FROM ADMIN")));
        statAnimals.setText(  String.valueOf(countQuery("SELECT COUNT(*) FROM ANIMAL")));
        statAvailable.setText(String.valueOf(countQuery("SELECT COUNT(*) FROM ANIMAL WHERE adoptionStatus='Available'")));
        statAdopted.setText(  String.valueOf(countQuery("SELECT COUNT(*) FROM ANIMAL WHERE adoptionStatus='Adopted'")));
        statShelters.setText( String.valueOf(countQuery("SELECT COUNT(*) FROM SHELTER")));

        dashRecentModel.setRowCount(0);
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(
                 "SELECT A.animalID, A.name, A.species, A.breed, A.rescueDate, " +
                 "A.adoptionStatus, S.name AS shelterName " +
                 "FROM ANIMAL A JOIN SHELTER S ON A.shelterID = S.shelterID " +
                 "ORDER BY A.rescueDate DESC")) {
            while (rs.next())
                dashRecentModel.addRow(new Object[]{
                    rs.getInt("animalID"),
                    rs.getString("name"),
                    rs.getString("species"),
                    rs.getString("breed"),
                    rs.getDate("rescueDate"),
                    rs.getString("adoptionStatus"),
                    rs.getString("shelterName")
                });
        } catch (SQLException e) { /* silent */ }
    }

    private int countQuery(String sql) {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { /* ignore */ }
        return 0;
    }

    // ══════════════════════════════════════════════
    //  PERSON PANEL  (read-only)
    // ══════════════════════════════════════════════
    private DefaultTableModel personTableModel;

    private JPanel buildPersonPanel() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(BG_DARK);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(22, 24, 12, 24));

        JLabel ttl = new JLabel("Persons");
        ttl.setFont(FONT_TITLE);
        ttl.setForeground(TEXT_PRIMARY);
        header.add(ttl, BorderLayout.WEST);

        JLabel note = new JLabel("Read-only  —  manage via Doctors or Adopters   ");
        note.setFont(FONT_SMALL);
        note.setForeground(TEXT_MUTED);
        header.add(note, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        String[] cols = {"Person ID", "First Name", "Last Name", "Phone", "Role"};
        personTableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(personTableModel);
        styleTable(table);

        // Colour the Role column
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                String role = val != null ? val.toString() : "";
                setForeground(role.equals("Doctor")
                    ? new Color(168, 85, 247)
                    : new Color(236, 72, 153));
                setBackground(sel ? new Color(99, 102, 241, 80)
                                  : row % 2 == 0 ? BG_CARD : new Color(44, 44, 48));
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        });

        refreshPersonTable();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(BG_CARD);
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(BG_DARK);
        wrap.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));
        wrap.add(scroll);
        root.add(wrap, BorderLayout.CENTER);

        return root;
    }

    private void refreshPersonTable() {
        if (personTableModel == null) return;
        personTableModel.setRowCount(0);
        String sql =
            "SELECT P.personID, P.firstName, P.lastName, P.phone, 'Doctor' AS role " +
            "FROM PERSON P JOIN DOCTOR D ON P.personID = D.doctorID " +
            "UNION ALL " +
            "SELECT P.personID, P.firstName, P.lastName, P.phone, 'Adopter' AS role " +
            "FROM PERSON P JOIN ADOPTER A ON P.personID = A.adopterID " +
            "ORDER BY 1";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next())
                personTableModel.addRow(new Object[]{
                    rs.getInt("personID"),
                    rs.getString("firstName"),
                    rs.getString("lastName"),
                    rs.getString("phone"),
                    rs.getString("role")
                });
        } catch (SQLException e) { showError(e.getMessage()); }
    }

    // ══════════════════════════════════════════════
    //  DOCTOR PANEL
    // ══════════════════════════════════════════════
    private JPanel buildDoctorPanel() {
        String[] cols = {"ID", "First Name", "Last Name", "Phone",
                         "Specialization", "Exp (yrs)", "License No"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);

        JLabel autoIdLabel = new JLabel("—");
        autoIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        autoIdLabel.setForeground(ACCENT);

        JTextField fFN  = styledField("First Name");
        JTextField fLN  = styledField("Last Name");
        JTextField fPH  = styledField("Phone");
        JTextField fSP  = styledField("Specialization");
        JTextField fEXP = styledField("e.g. 5");
        JTextField fLIC = styledField("License No");

        int[] selectedID = {-1};

        Runnable refresh = () -> {
            model.setRowCount(0);
            String sql =
                "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                "D.specialization, D.experience, D.licenseNo " +
                "FROM PERSON P JOIN DOCTOR D ON P.personID = D.doctorID " +
                "ORDER BY P.personID";
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("personID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("phone"),
                        rs.getString("specialization"),
                        rs.getInt("experience"),
                        rs.getString("licenseNo")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
            autoIdLabel.setText(String.valueOf(getNextPersonID()));
            selectedID[0] = -1;
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedID[0] = Integer.parseInt(model.getValueAt(row, 0).toString());
                autoIdLabel.setText("ID: " + selectedID[0]);
                fFN.setText(model.getValueAt(row, 1).toString());
                fLN.setText(model.getValueAt(row, 2).toString());
                fPH.setText(model.getValueAt(row, 3).toString());
                fSP.setText(model.getValueAt(row, 4).toString());
                fEXP.setText(model.getValueAt(row, 5).toString());
                fLIC.setText(model.getValueAt(row, 6).toString());
            }
        });

        Runnable clearForm = () -> {
            fFN.setText(""); fLN.setText(""); fPH.setText("");
            fSP.setText(""); fEXP.setText(""); fLIC.setText("");
            selectedID[0] = -1;
            autoIdLabel.setText(String.valueOf(getNextPersonID()));
            table.clearSelection();
        };

        JPanel form = buildForm(new String[]{
            "Auto Person ID", "First Name", "Last Name",
            "Phone", "Specialization", "Experience (yrs)", "License No"
        }, new JComponent[]{
            autoIdLabel, fFN, fLN, fPH, fSP, fEXP, fLIC
        }, 3, 3);

        return buildCrudPanel("Doctors", cols, form, table,
            e -> {
                int newID = getNextPersonID();
                Doctor.insert(con, newID, fFN.getText(), fLN.getText(),
                              fPH.getText(), fSP.getText(),
                              parseInt(fEXP), fLIC.getText());
                refresh.run(); clearForm.run();
                refreshDashboard(); refreshPersonTable();
                setStatus("Doctor inserted — ID: " + newID);
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to update."); return; }
                Doctor.update(con, selectedID[0], fFN.getText(), fLN.getText(),
                              fPH.getText(), fSP.getText(),
                              parseInt(fEXP), fLIC.getText());
                refresh.run(); clearForm.run();
                refreshDashboard(); refreshPersonTable();
                setStatus("Doctor updated.");
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to delete."); return; }
                if (confirmDelete("Doctor", selectedID[0])) {
                    Doctor.delete(con, selectedID[0]);
                    refresh.run(); clearForm.run();
                    refreshDashboard(); refreshPersonTable();
                    setStatus("Doctor deleted.");
                }
            }
        );
    }

    // ══════════════════════════════════════════════
    //  ADOPTER PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAdopterPanel() {
        String[] cols = {"ID", "First Name", "Last Name", "Phone",
                         "Street", "City", "Province", "Postal", "Email"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);

        JLabel autoIdLabel = new JLabel("—");
        autoIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        autoIdLabel.setForeground(ACCENT);

        JTextField fFN = styledField("First Name");
        JTextField fLN = styledField("Last Name");
        JTextField fPH = styledField("Phone");
        JTextField fST = styledField("Street");
        JTextField fCI = styledField("City");
        JTextField fPR = styledField("Province");
        JTextField fPC = styledField("Postal Code");
        JTextField fEM = styledField("Email");

        int[] selectedID = {-1};

        Runnable refresh = () -> {
            model.setRowCount(0);
            String sql =
                "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                "A.street, A.city, A.province, A.postalCode, A.email " +
                "FROM PERSON P JOIN ADOPTER A ON P.personID = A.adopterID " +
                "ORDER BY P.personID";
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("personID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("phone"),
                        rs.getString("street"),
                        rs.getString("city"),
                        rs.getString("province"),
                        rs.getString("postalCode"),
                        rs.getString("email")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
            autoIdLabel.setText(String.valueOf(getNextPersonID()));
            selectedID[0] = -1;
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedID[0] = Integer.parseInt(model.getValueAt(row, 0).toString());
                autoIdLabel.setText("ID: " + selectedID[0]);
                fFN.setText(model.getValueAt(row, 1).toString());
                fLN.setText(model.getValueAt(row, 2).toString());
                fPH.setText(model.getValueAt(row, 3).toString());
                fST.setText(model.getValueAt(row, 4).toString());
                fCI.setText(model.getValueAt(row, 5).toString());
                fPR.setText(model.getValueAt(row, 6).toString());
                fPC.setText(model.getValueAt(row, 7).toString());
                fEM.setText(model.getValueAt(row, 8).toString());
            }
        });

        Runnable clearForm = () -> {
            fFN.setText(""); fLN.setText(""); fPH.setText("");
            fST.setText(""); fCI.setText(""); fPR.setText("");
            fPC.setText(""); fEM.setText("");
            selectedID[0] = -1;
            autoIdLabel.setText(String.valueOf(getNextPersonID()));
            table.clearSelection();
        };

        JPanel form = buildForm(new String[]{
            "Auto Person ID", "First Name", "Last Name",
            "Phone", "Street", "City",
            "Province", "Postal Code", "Email"
        }, new JComponent[]{
            autoIdLabel, fFN, fLN, fPH, fST, fCI, fPR, fPC, fEM
        }, 3, 3);

        return buildCrudPanel("Adopters", cols, form, table,
            e -> {
                int newID = getNextPersonID();
                Adopter.insert(con, newID, fFN.getText(), fLN.getText(),
                               fPH.getText(), fST.getText(), fCI.getText(),
                               fPR.getText(), fPC.getText(), fEM.getText());
                refresh.run(); clearForm.run();
                refreshDashboard(); refreshPersonTable();
                setStatus("Adopter inserted — ID: " + newID);
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to update."); return; }
                Adopter.update(con, selectedID[0], fFN.getText(), fLN.getText(),
                               fPH.getText(), fST.getText(), fCI.getText(),
                               fPR.getText(), fPC.getText(), fEM.getText());
                refresh.run(); clearForm.run();
                refreshDashboard(); refreshPersonTable();
                setStatus("Adopter updated.");
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to delete."); return; }
                if (confirmDelete("Adopter", selectedID[0])) {
                    Adopter.delete(con, selectedID[0]);
                    refresh.run(); clearForm.run();
                    refreshDashboard(); refreshPersonTable();
                    setStatus("Adopter deleted.");
                }
            }
        );
    }

    // ══════════════════════════════════════════════
    //  ADMIN PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAdminPanel() {
        String[] cols = {"Admin ID", "Role", "Username", "Phone", "Email"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);

        JLabel autoIdLabel = new JLabel("—");
        autoIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        autoIdLabel.setForeground(ACCENT);

        JTextField fROLE = styledField("e.g. Shelter Manager");
        JTextField fUSER = styledField("Username");
        JTextField fPASS = styledField("Password");
        JTextField fPH   = styledField("Phone");
        JTextField fEM   = styledField("Email");

        int[] selectedID = {-1};

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT * FROM ADMIN ORDER BY adminID")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("adminID"),
                        rs.getString("adminRole"),
                        rs.getString("username"),
                        rs.getString("phone"),
                        rs.getString("email")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
            autoIdLabel.setText(String.valueOf(getNextAdminID()));
            selectedID[0] = -1;
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedID[0] = Integer.parseInt(model.getValueAt(row, 0).toString());
                autoIdLabel.setText("ID: " + selectedID[0]);
                fROLE.setText(model.getValueAt(row, 1).toString());
                fUSER.setText(model.getValueAt(row, 2).toString());
                fPH.setText(  model.getValueAt(row, 3).toString());
                fEM.setText(  model.getValueAt(row, 4).toString());
                fPASS.setText("");
            }
        });

        Runnable clearForm = () -> {
            fROLE.setText(""); fUSER.setText(""); fPASS.setText("");
            fPH.setText(""); fEM.setText("");
            selectedID[0] = -1;
            autoIdLabel.setText(String.valueOf(getNextAdminID()));
            table.clearSelection();
        };

        JPanel form = buildForm(new String[]{
            "Auto Admin ID", "Role", "Username",
            "Password", "Phone", "Email"
        }, new JComponent[]{
            autoIdLabel, fROLE, fUSER, fPASS, fPH, fEM
        }, 2, 3);

        return buildCrudPanel("Admins", cols, form, table,
            e -> {
                int newID = getNextAdminID();
                Admin.insert(con, newID, fROLE.getText(), fUSER.getText(),
                             fPASS.getText(), fPH.getText(), fEM.getText());
                refresh.run(); clearForm.run();
                refreshDashboard();
                setStatus("Admin inserted — ID: " + newID);
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to update."); return; }
                Admin.update(con, selectedID[0], fROLE.getText(), fUSER.getText(),
                             fPASS.getText(), fPH.getText(), fEM.getText());
                refresh.run(); clearForm.run();
                refreshDashboard();
                setStatus("Admin updated.");
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to delete."); return; }
                if (confirmDelete("Admin", selectedID[0])) {
                    Admin.delete(con, selectedID[0]);
                    refresh.run(); clearForm.run();
                    refreshDashboard();
                    setStatus("Admin deleted.");
                }
            }
        );
    }

    // ══════════════════════════════════════════════
    //  SHELTER PANEL
    // ══════════════════════════════════════════════
    private JPanel buildShelterPanel() {
        String[] cols = {"Shelter ID", "Name", "Location", "Capacity"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);

        JLabel autoIdLabel = new JLabel("—");
        autoIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        autoIdLabel.setForeground(ACCENT);

        JTextField fNM  = styledField("Shelter Name");
        JTextField fLOC = styledField("Location");
        JTextField fCAP = styledField("e.g. 50");

        int[] selectedID = {-1};

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT * FROM SHELTER ORDER BY shelterID")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("shelterID"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getInt("capacity")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
            autoIdLabel.setText(String.valueOf(getNextShelterID()));
            selectedID[0] = -1;
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedID[0] = Integer.parseInt(model.getValueAt(row, 0).toString());
                autoIdLabel.setText("ID: " + selectedID[0]);
                fNM.setText( model.getValueAt(row, 1).toString());
                fLOC.setText(model.getValueAt(row, 2).toString());
                fCAP.setText(model.getValueAt(row, 3).toString());
            }
        });

        Runnable clearForm = () -> {
            fNM.setText(""); fLOC.setText(""); fCAP.setText("");
            selectedID[0] = -1;
            autoIdLabel.setText(String.valueOf(getNextShelterID()));
            table.clearSelection();
        };

        JPanel form = buildForm(new String[]{
            "Auto Shelter ID", "Name", "Location", "Capacity"
        }, new JComponent[]{
            autoIdLabel, fNM, fLOC, fCAP
        }, 1, 4);

        return buildCrudPanel("Shelters", cols, form, table,
            e -> {
                int newID = getNextShelterID();
                Shelter.insert(con, newID, fNM.getText(),
                               fLOC.getText(), parseInt(fCAP));
                refresh.run(); clearForm.run();
                refreshDashboard();
                setStatus("Shelter inserted — ID: " + newID);
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to update."); return; }
                Shelter.update(con, selectedID[0], fNM.getText(),
                               fLOC.getText(), parseInt(fCAP));
                refresh.run(); clearForm.run();
                refreshDashboard();
                setStatus("Shelter updated.");
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to delete."); return; }
                if (confirmDelete("Shelter", selectedID[0])) {
                    Shelter.delete(con, selectedID[0]);
                    refresh.run(); clearForm.run();
                    refreshDashboard();
                    setStatus("Shelter deleted.");
                }
            }
        );
    }

    // ══════════════════════════════════════════════
    //  ANIMAL PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAnimalPanel() {
        String[] cols = {"ID", "Name", "Species", "Breed",
                         "Rescue Date", "Gender", "Health", "Status", "Shelter ID"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);

        JLabel autoIdLabel = new JLabel("—");
        autoIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        autoIdLabel.setForeground(ACCENT);

        JTextField fNM  = styledField("Name");
        JTextField fSP  = styledField("e.g. Dog");
        JTextField fBR  = styledField("Breed");
        JTextField fRD  = styledField("YYYY-MM-DD");
        JTextField fGN  = styledField("M / F / U");
        JTextField fHS  = styledField("Health Status");
        JTextField fAS  = styledField("Available / Adopted");
        JTextField fSID = styledField("Shelter ID");

        int[] selectedID = {-1};

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT * FROM ANIMAL ORDER BY animalID")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("animalID"),
                        rs.getString("name"),
                        rs.getString("species"),
                        rs.getString("breed"),
                        rs.getDate("rescueDate"),
                        rs.getString("gender"),
                        rs.getString("healthStatus"),
                        rs.getString("adoptionStatus"),
                        rs.getInt("shelterID")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
            autoIdLabel.setText(String.valueOf(getNextAnimalID()));
            selectedID[0] = -1;
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedID[0] = Integer.parseInt(model.getValueAt(row, 0).toString());
                autoIdLabel.setText("ID: " + selectedID[0]);
                fNM.setText( model.getValueAt(row, 1).toString());
                fSP.setText( model.getValueAt(row, 2).toString());
                fBR.setText( model.getValueAt(row, 3) != null ? model.getValueAt(row, 3).toString() : "");
                fRD.setText( model.getValueAt(row, 4).toString());
                fGN.setText( model.getValueAt(row, 5) != null ? model.getValueAt(row, 5).toString() : "");
                fHS.setText( model.getValueAt(row, 6) != null ? model.getValueAt(row, 6).toString() : "");
                fAS.setText( model.getValueAt(row, 7) != null ? model.getValueAt(row, 7).toString() : "");
                fSID.setText(model.getValueAt(row, 8).toString());
            }
        });

        Runnable clearForm = () -> {
            fNM.setText(""); fSP.setText(""); fBR.setText("");
            fRD.setText(""); fGN.setText(""); fHS.setText("");
            fAS.setText(""); fSID.setText("");
            selectedID[0] = -1;
            autoIdLabel.setText(String.valueOf(getNextAnimalID()));
            table.clearSelection();
        };

        JPanel form = buildForm(new String[]{
            "Auto Animal ID", "Name", "Species",
            "Breed", "Rescue Date", "Gender",
            "Health Status", "Adoption Status", "Shelter ID"
        }, new JComponent[]{
            autoIdLabel, fNM, fSP, fBR, fRD, fGN, fHS, fAS, fSID
        }, 3, 3);

        return buildCrudPanel("Animals", cols, form, table,
            e -> {
                try {
                    int newID = getNextAnimalID();
                    Animal.insert(con, newID, fNM.getText(), fSP.getText(),
                                  fBR.getText(), Date.valueOf(fRD.getText()),
                                  fGN.getText(), fHS.getText(),
                                  fAS.getText(), parseInt(fSID));
                    refresh.run(); clearForm.run();
                    refreshDashboard();
                    setStatus("Animal inserted — ID: " + newID);
                } catch (IllegalArgumentException ex) {
                    showError("Invalid date. Use format: YYYY-MM-DD");
                }
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to update."); return; }
                try {
                    Animal.update(con, selectedID[0], fNM.getText(), fSP.getText(),
                                  fBR.getText(), Date.valueOf(fRD.getText()),
                                  fGN.getText(), fHS.getText(),
                                  fAS.getText(), parseInt(fSID));
                    refresh.run(); clearForm.run();
                    refreshDashboard();
                    setStatus("Animal updated.");
                } catch (IllegalArgumentException ex) {
                    showError("Invalid date. Use format: YYYY-MM-DD");
                }
            },
            e -> {
                if (selectedID[0] == -1) { showError("Select a row to delete."); return; }
                if (confirmDelete("Animal", selectedID[0])) {
                    Animal.delete(con, selectedID[0]);
                    refresh.run(); clearForm.run();
                    refreshDashboard();
                    setStatus("Animal deleted.");
                }
            }
        );
    }

    // ══════════════════════════════════════════════
    //  GENERIC CRUD PANEL BUILDER
    // ══════════════════════════════════════════════
    private JPanel buildCrudPanel(String title, String[] columns,
                                   JPanel formPanel, JTable table,
                                   ActionListener onInsert,
                                   ActionListener onUpdate,
                                   ActionListener onDelete) {
        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(22, 24, 12, 24));
        JLabel ttl = new JLabel(title);
        ttl.setFont(FONT_TITLE);
        ttl.setForeground(TEXT_PRIMARY);
        header.add(ttl, BorderLayout.WEST);
        root.add(header, BorderLayout.NORTH);

        // Table
        styleTable(table);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBackground(BG_CARD);
        scroll.getViewport().setBackground(BG_CARD);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));

        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBackground(BG_DARK);
        tableWrapper.setBorder(BorderFactory.createEmptyBorder(0, 24, 12, 24));
        tableWrapper.add(scroll);
        root.add(tableWrapper, BorderLayout.CENTER);

        // Form
        formPanel.setBackground(BG_CARD);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 8));
        btnPanel.setBackground(BG_DARK);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 0));

        JButton insBtn = accentBtn("Insert", SUCCESS);
        JButton updBtn = accentBtn("Update", ACCENT);
        JButton delBtn = accentBtn("Delete", DANGER);

        insBtn.addActionListener(onInsert);
        updBtn.addActionListener(onUpdate);
        delBtn.addActionListener(onDelete);

        btnPanel.add(insBtn);
        btnPanel.add(updBtn);
        btnPanel.add(delBtn);

        JPanel bottom = new JPanel(new BorderLayout(0, 0));
        bottom.setBackground(BG_DARK);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 24, 22, 24));
        bottom.add(formPanel, BorderLayout.CENTER);
        bottom.add(btnPanel,  BorderLayout.EAST);
        root.add(bottom, BorderLayout.SOUTH);

        return root;
    }

    // ══════════════════════════════════════════════
    //  GENERIC FORM BUILDER
    // ══════════════════════════════════════════════
    private JPanel buildForm(String[] labels, JComponent[] fields,
                              int rows, int cols) {
        JPanel form = new JPanel(new GridLayout(rows, cols, 12, 10));
        form.setOpaque(false);
        for (int i = 0; i < labels.length; i++) {
            JPanel cell = new JPanel(new BorderLayout(0, 4));
            cell.setOpaque(false);
            JLabel lbl = new JLabel(labels[i]);
            lbl.setFont(FONT_SMALL);
            lbl.setForeground(TEXT_MUTED);
            cell.add(lbl,      BorderLayout.NORTH);
            cell.add(fields[i], BorderLayout.CENTER);
            form.add(cell);
        }
        // Fill remaining grid cells if labels don't fill them
        int remainder = (rows * cols) - labels.length;
        for (int i = 0; i < remainder; i++) {
            JPanel empty = new JPanel();
            empty.setOpaque(false);
            form.add(empty);
        }
        return form;
    }

    // ══════════════════════════════════════════════
    //  AUTO ID GENERATORS  (MAX + 1, no recycling)
    // ══════════════════════════════════════════════
    private int getNextPersonID() {
        return maxPlusOne("SELECT NVL(MAX(personID), 0) + 1 FROM PERSON");
    }
    private int getNextAdminID() {
        return maxPlusOne("SELECT NVL(MAX(adminID), 0) + 1 FROM ADMIN");
    }
    private int getNextShelterID() {
        return maxPlusOne("SELECT NVL(MAX(shelterID), 0) + 1 FROM SHELTER");
    }
    private int getNextAnimalID() {
        return maxPlusOne("SELECT NVL(MAX(animalID), 0) + 1 FROM ANIMAL");
    }

    private int maxPlusOne(String sql) {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { /* ignore */ }
        return 1;
    }

    // ══════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════
    private void styleTable(JTable table) {
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_PRIMARY);
        table.setFont(FONT_BODY);
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(99, 102, 241, 80));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setBackground(BG_PANEL);
        table.getTableHeader().setForeground(TEXT_MUTED);
        table.getTableHeader().setFont(FONT_HEADER);
        table.getTableHeader().setBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBackground(sel
                    ? new Color(99, 102, 241, 80)
                    : row % 2 == 0 ? BG_CARD : new Color(44, 44, 48));
                setForeground(TEXT_PRIMARY);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return this;
            }
        });
    }

    private JTextField styledField(String placeholder) {
        JTextField f = new JTextField();
        f.setBackground(BG_FIELD);
        f.setForeground(TEXT_PRIMARY);
        f.setCaretColor(TEXT_PRIMARY);
        f.setFont(FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        f.setToolTipText(placeholder);
        return f;
    }

    private JButton accentBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(color.brighter()); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(color); }
        });
        return btn;
    }

    private int parseInt(JTextField f) {
        try { return Integer.parseInt(f.getText().trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    private boolean confirmDelete(String entity, int id) {
        int r = JOptionPane.showConfirmDialog(this,
            "Delete " + entity + " with ID " + id + "?\nThis cannot be undone.",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        return r == JOptionPane.YES_OPTION;
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error",
            JOptionPane.ERROR_MESSAGE);
    }
}