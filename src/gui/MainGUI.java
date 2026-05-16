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
    private static final Color ACCENT_HOVER = new Color(129, 132, 255);
    private static final Color DANGER       = new Color(239, 68,  68);
    private static final Color SUCCESS      = new Color(34,  197, 94);
    private static final Color TEXT_PRIMARY = new Color(245, 245, 245);
    private static final Color TEXT_MUTED   = new Color(160, 160, 170);
    private static final Color BORDER_COLOR = new Color(60,  60,  67);

    // ── Fonts
    private static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD,  22);
    private static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD,  14);
    private static final Font FONT_BODY   = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    private static final Font FONT_BTN    = new Font("Segoe UI", Font.BOLD,  12);

    // ── Layout
    private JPanel     sidebarPanel;
    private JPanel     contentPanel;
    private CardLayout cardLayout;
    private JLabel     statusLabel;

    private Connection con;

    // ══════════════════════════════════════════════
    //  CONSTRUCTOR
    // ══════════════════════════════════════════════
    public MainGUI() {
        con = OracleConnection.getConnection();

        setTitle("ARAMS — Animal Rescue & Adoption Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 780);
        setMinimumSize(new Dimension(1100, 650));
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
        top.setPreferredSize(new Dimension(0, 56));
        top.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));

        JLabel logo = new JLabel("  ARAMS");
        logo.setFont(FONT_TITLE);
        logo.setForeground(ACCENT);
        top.add(logo, BorderLayout.WEST);

        JLabel sub = new JLabel("Animal Rescue & Adoption Management System  ");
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
        sidebarPanel.setPreferredSize(new Dimension(210, 0));
        sidebarPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_COLOR));

        sidebarPanel.add(Box.createVerticalStrut(20));
        sidebarPanel.add(sidebarLabel("MANAGE"));
        sidebarPanel.add(Box.createVerticalStrut(6));
        sidebarPanel.add(sidebarBtn(" Persons",  "PERSON"));
        sidebarPanel.add(sidebarBtn(" Doctors",  "DOCTOR"));
        sidebarPanel.add(sidebarBtn(" Adopters", "ADOPTER"));
        sidebarPanel.add(sidebarBtn(" Admins",   "ADMIN"));
        sidebarPanel.add(sidebarBtn(" Shelters", "SHELTER"));
        sidebarPanel.add(sidebarBtn(" Animals",  "ANIMAL"));
        sidebarPanel.add(Box.createVerticalGlue());

        add(sidebarPanel, BorderLayout.WEST);
    }

    private JLabel sidebarLabel(String text) {
        JLabel lbl = new JLabel("  " + text);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_MUTED);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        lbl.setMaximumSize(new Dimension(Integer.MAX_VALUE, 24));
        return lbl;
    }

    private JButton sidebarBtn(String text, String card) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setForeground(TEXT_PRIMARY);
        btn.setBackground(BG_PANEL);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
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
    //  CONTENT AREA (CardLayout)
    // ══════════════════════════════════════════════
    private void buildContent() {
        cardLayout   = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG_DARK);

        contentPanel.add(buildWelcomePanel(), "WELCOME");
        contentPanel.add(buildPersonPanel(),  "PERSON");
        contentPanel.add(buildDoctorPanel(),  "DOCTOR");
        contentPanel.add(buildAdopterPanel(), "ADOPTER");
        contentPanel.add(buildAdminPanel(),   "ADMIN");
        contentPanel.add(buildShelterPanel(), "SHELTER");
        contentPanel.add(buildAnimalPanel(),  "ANIMAL");

        cardLayout.show(contentPanel, "WELCOME");
        add(contentPanel, BorderLayout.CENTER);
    }

    // ══════════════════════════════════════════════
    //  STATUS BAR
    // ══════════════════════════════════════════════
    private void buildStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(BG_PANEL);
        bar.setPreferredSize(new Dimension(0, 30));
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR));

        statusLabel = new JLabel("  Ready");
        statusLabel.setFont(FONT_SMALL);
        statusLabel.setForeground(TEXT_MUTED);
        bar.add(statusLabel, BorderLayout.WEST);

        JLabel conn = new JLabel(con != null ? "● Connected  " : "● Disconnected  ");
        conn.setFont(FONT_SMALL);
        conn.setForeground(con != null ? SUCCESS : DANGER);
        bar.add(conn, BorderLayout.EAST);

        add(bar, BorderLayout.SOUTH);
    }

    private void setStatus(String msg) {
        statusLabel.setText("  " + msg);
    }

    // ══════════════════════════════════════════════
    //  WELCOME PANEL
    // ══════════════════════════════════════════════
    private JPanel buildWelcomePanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(BG_DARK);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(50, 70, 50, 70)
        ));

        JLabel icon = new JLabel("🐾", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("Welcome to ARAMS", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(TEXT_PRIMARY);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Select a section from the sidebar to get started.", SwingConstants.CENTER);
        sub.setFont(FONT_BODY);
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(16));
        card.add(title);
        card.add(Box.createVerticalStrut(10));
        card.add(sub);

        p.add(card);
        return p;
    }

    // ══════════════════════════════════════════════
    //  GENERIC PANEL BUILDER
    // ══════════════════════════════════════════════
    private JPanel buildSectionPanel(String title, String[] columns,
                                     JPanel formPanel,
                                     ActionListener onInsert,
                                     ActionListener onUpdate,
                                     ActionListener onDelete,
                                     ActionListener onRefresh,
                                     JTable table) {

        JPanel root = new JPanel(new BorderLayout(0, 0));
        root.setBackground(BG_DARK);

        // ── Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        header.setBorder(BorderFactory.createEmptyBorder(24, 24, 12, 24));

        JLabel ttl = new JLabel(title);
        ttl.setFont(FONT_TITLE);
        ttl.setForeground(TEXT_PRIMARY);
        header.add(ttl, BorderLayout.WEST);

        JButton refreshBtn = accentBtn(" Refresh", ACCENT);
        refreshBtn.addActionListener(onRefresh);
        header.add(refreshBtn, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);

        // ── Table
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

        // ── Form + Buttons
        JPanel bottom = new JPanel(new BorderLayout(16, 0));
        bottom.setBackground(BG_DARK);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 24, 24, 24));

        formPanel.setBackground(BG_CARD);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR),
            BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        bottom.add(formPanel, BorderLayout.CENTER);

        // Buttons
        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        btnPanel.setBackground(BG_DARK);

        JButton insBtn = accentBtn(" Insert", SUCCESS);
        JButton updBtn = accentBtn(" Update", ACCENT);
        JButton delBtn = accentBtn(" Delete", DANGER);

        insBtn.addActionListener(onInsert);
        updBtn.addActionListener(onUpdate);
        delBtn.addActionListener(onDelete);

        btnPanel.add(insBtn);
        btnPanel.add(updBtn);
        btnPanel.add(delBtn);

        bottom.add(btnPanel, BorderLayout.EAST);
        root.add(bottom, BorderLayout.SOUTH);

        return root;
    }

    // ══════════════════════════════════════════════
    //  PERSON PANEL
    // ══════════════════════════════════════════════
    private JPanel buildPersonPanel() {
        String[] cols = {"Person ID", "First Name", "Last Name", "Phone"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID = styledField("e.g. 10");
        JTextField fFN = styledField("First Name");
        JTextField fLN = styledField("Last Name");
        JTextField fPH = styledField("Phone");

        JPanel form = new JPanel(new GridLayout(2, 4, 10, 10));
        form.add(labeledField("Person ID",  fID));
        form.add(labeledField("First Name", fFN));
        form.add(labeledField("Last Name",  fLN));
        form.add(labeledField("Phone",      fPH));

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM PERSON")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("personID"),
                        rs.getString("firstName"),
                        rs.getString("lastName"),
                        rs.getString("phone")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
        };

        refresh.run();

        // Row click → fill form
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
                fFN.setText(model.getValueAt(row, 1).toString());
                fLN.setText(model.getValueAt(row, 2).toString());
                fPH.setText(model.getValueAt(row, 3).toString());
            }
        });

        return buildSectionPanel(" Persons", cols, form,
            e -> { Person.insert(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText()); refresh.run(); setStatus("Person inserted."); },
            e -> { Person.update(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText()); refresh.run(); setStatus("Person updated."); },
            e -> { Person.delete(con, parseInt(fID)); refresh.run(); setStatus("Person deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  DOCTOR PANEL
    // ══════════════════════════════════════════════
    private JPanel buildDoctorPanel() {
        String[] cols = {"ID", "First Name", "Last Name", "Phone", "Specialization", "Exp (yrs)", "License No"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID  = styledField("e.g. 1");
        JTextField fFN  = styledField("First Name");
        JTextField fLN  = styledField("Last Name");
        JTextField fPH  = styledField("Phone");
        JTextField fSP  = styledField("Specialization");
        JTextField fEXP = styledField("Years");
        JTextField fLIC = styledField("License No");

        JPanel form = new JPanel(new GridLayout(2, 4, 10, 10));
        form.add(labeledField("Person ID",      fID));
        form.add(labeledField("First Name",     fFN));
        form.add(labeledField("Last Name",      fLN));
        form.add(labeledField("Phone",          fPH));
        form.add(labeledField("Specialization", fSP));
        form.add(labeledField("Experience",     fEXP));
        form.add(labeledField("License No",     fLIC));

        Runnable refresh = () -> {
            model.setRowCount(0);
            String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                         "D.specialization, D.experience, D.licenseNo " +
                         "FROM PERSON P JOIN DOCTOR D ON P.personID = D.doctorID";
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
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
                fFN.setText(model.getValueAt(row, 1).toString());
                fLN.setText(model.getValueAt(row, 2).toString());
                fPH.setText(model.getValueAt(row, 3).toString());
                fSP.setText(model.getValueAt(row, 4).toString());
                fEXP.setText(model.getValueAt(row, 5).toString());
                fLIC.setText(model.getValueAt(row, 6).toString());
            }
        });

        return buildSectionPanel(" Doctors", cols, form,
            e -> { Doctor.insert(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText(), fSP.getText(), parseInt(fEXP), fLIC.getText()); refresh.run(); setStatus("Doctor inserted."); },
            e -> { Doctor.update(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText(), fSP.getText(), parseInt(fEXP), fLIC.getText()); refresh.run(); setStatus("Doctor updated."); },
            e -> { Doctor.delete(con, parseInt(fID)); refresh.run(); setStatus("Doctor deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  ADOPTER PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAdopterPanel() {
        String[] cols = {"ID", "First Name", "Last Name", "Phone", "Street", "City", "Province", "Postal", "Email"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID = styledField("e.g. 3");
        JTextField fFN = styledField("First Name");
        JTextField fLN = styledField("Last Name");
        JTextField fPH = styledField("Phone");
        JTextField fST = styledField("Street");
        JTextField fCI = styledField("City");
        JTextField fPR = styledField("Province");
        JTextField fPC = styledField("Postal Code");
        JTextField fEM = styledField("Email");

        JPanel form = new JPanel(new GridLayout(3, 3, 10, 10));
        form.add(labeledField("Person ID",   fID));
        form.add(labeledField("First Name",  fFN));
        form.add(labeledField("Last Name",   fLN));
        form.add(labeledField("Phone",       fPH));
        form.add(labeledField("Street",      fST));
        form.add(labeledField("City",        fCI));
        form.add(labeledField("Province",    fPR));
        form.add(labeledField("Postal Code", fPC));
        form.add(labeledField("Email",       fEM));

        Runnable refresh = () -> {
            model.setRowCount(0);
            String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                         "A.street, A.city, A.province, A.postalCode, A.email " +
                         "FROM PERSON P JOIN ADOPTER A ON P.personID = A.adopterID";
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
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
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

        return buildSectionPanel(" Adopters", cols, form,
            e -> { Adopter.insert(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText(), fST.getText(), fCI.getText(), fPR.getText(), fPC.getText(), fEM.getText()); refresh.run(); setStatus("Adopter inserted."); },
            e -> { Adopter.update(con, parseInt(fID), fFN.getText(), fLN.getText(), fPH.getText(), fST.getText(), fCI.getText(), fPR.getText(), fPC.getText(), fEM.getText()); refresh.run(); setStatus("Adopter updated."); },
            e -> { Adopter.delete(con, parseInt(fID)); refresh.run(); setStatus("Adopter deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  ADMIN PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAdminPanel() {
        String[] cols = {"Admin ID", "Role", "Username", "Phone", "Email"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID   = styledField("e.g. 1");
        JTextField fROLE = styledField("Role");
        JTextField fUSER = styledField("Username");
        JTextField fPASS = styledField("Password");
        JTextField fPH   = styledField("Phone");
        JTextField fEM   = styledField("Email");

        JPanel form = new JPanel(new GridLayout(2, 3, 10, 10));
        form.add(labeledField("Admin ID",  fID));
        form.add(labeledField("Role",      fROLE));
        form.add(labeledField("Username",  fUSER));
        form.add(labeledField("Password",  fPASS));
        form.add(labeledField("Phone",     fPH));
        form.add(labeledField("Email",     fEM));

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM ADMIN")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("adminID"),
                        rs.getString("adminRole"),
                        rs.getString("username"),
                        rs.getString("phone"),
                        rs.getString("email")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
                fROLE.setText(model.getValueAt(row, 1).toString());
                fUSER.setText(model.getValueAt(row, 2).toString());
                fPH.setText(model.getValueAt(row, 3).toString());
                fEM.setText(model.getValueAt(row, 4).toString());
            }
        });

        return buildSectionPanel(" Admins", cols, form,
            e -> { Admin.insert(con, parseInt(fID), fROLE.getText(), fUSER.getText(), fPASS.getText(), fPH.getText(), fEM.getText()); refresh.run(); setStatus("Admin inserted."); },
            e -> { Admin.update(con, parseInt(fID), fROLE.getText(), fUSER.getText(), fPASS.getText(), fPH.getText(), fEM.getText()); refresh.run(); setStatus("Admin updated."); },
            e -> { Admin.delete(con, parseInt(fID)); refresh.run(); setStatus("Admin deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  SHELTER PANEL
    // ══════════════════════════════════════════════
    private JPanel buildShelterPanel() {
        String[] cols = {"Shelter ID", "Name", "Location", "Capacity"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID  = styledField("e.g. 1");
        JTextField fNM  = styledField("Shelter Name");
        JTextField fLOC = styledField("Location");
        JTextField fCAP = styledField("Capacity");

        JPanel form = new JPanel(new GridLayout(1, 4, 10, 10));
        form.add(labeledField("Shelter ID", fID));
        form.add(labeledField("Name",       fNM));
        form.add(labeledField("Location",   fLOC));
        form.add(labeledField("Capacity",   fCAP));

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM SHELTER")) {
                while (rs.next())
                    model.addRow(new Object[]{
                        rs.getInt("shelterID"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getInt("capacity")
                    });
            } catch (SQLException e) { showError(e.getMessage()); }
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
                fNM.setText(model.getValueAt(row, 1).toString());
                fLOC.setText(model.getValueAt(row, 2).toString());
                fCAP.setText(model.getValueAt(row, 3).toString());
            }
        });

        return buildSectionPanel(" Shelters", cols, form,
            e -> { Shelter.insert(con, parseInt(fID), fNM.getText(), fLOC.getText(), parseInt(fCAP)); refresh.run(); setStatus("Shelter inserted."); },
            e -> { Shelter.update(con, parseInt(fID), fNM.getText(), fLOC.getText(), parseInt(fCAP)); refresh.run(); setStatus("Shelter updated."); },
            e -> { Shelter.delete(con, parseInt(fID)); refresh.run(); setStatus("Shelter deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  ANIMAL PANEL
    // ══════════════════════════════════════════════
    private JPanel buildAnimalPanel() {
        String[] cols = {"ID", "Name", "Species", "Breed", "Rescue Date", "Gender", "Health", "Status", "Shelter ID"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JTextField fID  = styledField("e.g. 1");
        JTextField fNM  = styledField("Name");
        JTextField fSP  = styledField("Species");
        JTextField fBR  = styledField("Breed");
        JTextField fRD  = styledField("YYYY-MM-DD");
        JTextField fGN  = styledField("M/F/U");
        JTextField fHS  = styledField("Health Status");
        JTextField fAS  = styledField("Available/Adopted");
        JTextField fSID = styledField("Shelter ID");

        JPanel form = new JPanel(new GridLayout(3, 3, 10, 10));
        form.add(labeledField("Animal ID",      fID));
        form.add(labeledField("Name",           fNM));
        form.add(labeledField("Species",        fSP));
        form.add(labeledField("Breed",          fBR));
        form.add(labeledField("Rescue Date",    fRD));
        form.add(labeledField("Gender",         fGN));
        form.add(labeledField("Health Status",  fHS));
        form.add(labeledField("Adoption Status",fAS));
        form.add(labeledField("Shelter ID",     fSID));

        Runnable refresh = () -> {
            model.setRowCount(0);
            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM ANIMAL")) {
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
        };

        refresh.run();

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                fID.setText(model.getValueAt(row, 0).toString());
                fNM.setText(model.getValueAt(row, 1).toString());
                fSP.setText(model.getValueAt(row, 2).toString());
                fBR.setText(model.getValueAt(row, 3) != null ? model.getValueAt(row, 3).toString() : "");
                fRD.setText(model.getValueAt(row, 4).toString());
                fGN.setText(model.getValueAt(row, 5) != null ? model.getValueAt(row, 5).toString() : "");
                fHS.setText(model.getValueAt(row, 6) != null ? model.getValueAt(row, 6).toString() : "");
                fAS.setText(model.getValueAt(row, 7) != null ? model.getValueAt(row, 7).toString() : "");
                fSID.setText(model.getValueAt(row, 8).toString());
            }
        });

        return buildSectionPanel(" Animals", cols, form,
            e -> {
                try {
                    Animal.insert(con, parseInt(fID), fNM.getText(), fSP.getText(), fBR.getText(),
                        Date.valueOf(fRD.getText()), fGN.getText(), fHS.getText(), fAS.getText(), parseInt(fSID));
                    refresh.run(); setStatus("Animal inserted.");
                } catch (IllegalArgumentException ex) { showError("Invalid date format. Use YYYY-MM-DD"); }
            },
            e -> {
                try {
                    Animal.update(con, parseInt(fID), fNM.getText(), fSP.getText(), fBR.getText(),
                        Date.valueOf(fRD.getText()), fGN.getText(), fHS.getText(), fAS.getText(), parseInt(fSID));
                    refresh.run(); setStatus("Animal updated.");
                } catch (IllegalArgumentException ex) { showError("Invalid date format. Use YYYY-MM-DD"); }
            },
            e -> { Animal.delete(con, parseInt(fID)); refresh.run(); setStatus("Animal deleted."); },
            e -> { refresh.run(); setStatus("Refreshed."); },
            table
        );
    }

    // ══════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════
    private void styleTable(JTable table) {
        table.setBackground(BG_CARD);
        table.setForeground(TEXT_PRIMARY);
        table.setFont(FONT_BODY);
        table.setRowHeight(32);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(99, 102, 241, 80));
        table.setSelectionForeground(TEXT_PRIMARY);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setBackground(BG_PANEL);
        table.getTableHeader().setForeground(TEXT_MUTED);
        table.getTableHeader().setFont(FONT_HEADER);
        table.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_COLOR));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Alternating row color
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val,
                    boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, val, sel, foc, row, col);
                setBackground(sel ? new Color(99, 102, 241, 80)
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

    private JPanel labeledField(String label, JTextField field) {
        JPanel p = new JPanel(new BorderLayout(0, 4));
        p.setOpaque(false);
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_MUTED);
        p.add(lbl,   BorderLayout.NORTH);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    private JButton accentBtn(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_BTN);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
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

    private int parseInt(int val) { return val; }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }
}