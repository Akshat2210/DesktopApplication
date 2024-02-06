import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class MainScreen extends JFrame {
    private String pass = "";
    static int fullx = 1375, fully = 700;
    private final int port = 1254;
    private JPanel panel1;
    private String user;
    public static String databasename;
    private JTextField USER;
    private JTextField PASS;
    private JButton SUBMITFORMButton;
    private JButton signUpButton;
    private JTextField database;
    private JButton backUpAndRestoreButton;
    private JCheckBox betaModeCheckBox;
    private boolean verified = false;
    static MainScreen n1;
    static LoggedIn loggedIn;
    static Accounts accounts;
    static AccountOf accountOf;
    static newTransaction transaction;
    static AddPeople addPeople;
    static Order order;
    static NewBill newBill;

    static Statement stmt;
    static Connection con;

    private void LoggedIn() {

    }

    static WindowListener windowListener;

    public String getUser() {
        return user;
    }

    public void clearPass() {
        pass = "";
    }

    public boolean getVerification() {
        return verified;
    }

    public String getDatabasename() {
        return database.getText();
    }

    public static void main(String args[]) {

        n1 = new MainScreen(false);
        n1.setVisible(true);

    }

    public String getPass() {
        return pass;
    }

    MainScreen(boolean beta) {
        signUpButton.setVisible(false);
        backUpAndRestoreButton.setVisible(false);
        windowListener = new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {

            }

            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }

            @Override
            public void windowClosed(WindowEvent e) {

            }

            @Override
            public void windowIconified(WindowEvent e) {

            }

            @Override
            public void windowDeiconified(WindowEvent e) {

            }

            @Override
            public void windowActivated(WindowEvent e) {

            }

            @Override
            public void windowDeactivated(WindowEvent e) {

            }
        };
        addWindowListener(windowListener);

        url = "jdbc:mysql://localhost/";
        setVisible(true);
        add(panel1);
        setSize(MainScreen.fullx, fully);
        loggedIn = new LoggedIn();
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                signup();
                signUpButton.setVisible(false);
                backUpAndRestoreButton.setVisible(false);

            }
        });

        USER.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                super.keyTyped(e);
                if ((USER.getText() + e.getKeyChar()).equals("root")) {
                    database.setEnabled(true);
                    database.setText("");
                    signUpButton.setVisible(true);
                    backUpAndRestoreButton.setVisible(true);
                } else {
                    database.setEnabled(false);
                    signUpButton.setVisible(false);
                    backUpAndRestoreButton.setVisible(false);
                    database.setText(USER.getText() + e.getKeyChar());
                }
            }
        });
        backUpAndRestoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Object[] options = {"Backup", "Restore", "Cancel"};

                int result = JOptionPane.showOptionDialog(null, "Select an option:", "Options",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

                if (result == 0) {
                    loggedIn.backUp();
                } else if (result == 1) {
                    loggedIn.restore();
                } else if (result == 2) {
                    JOptionPane.showMessageDialog(null, "Cancel selected");
                }

            }
        });

        PASS.addKeyListener(new KeyAdapter() {
                                @Override
                                public void keyPressed(KeyEvent e) {
                                    super.keyPressed(e);
                                    super.keyTyped(e);

                                    user = USER.getText();
                                    pass = PASS.getText() + e.getKeyChar();
                                    if (!database.isEnabled()) {
//                                        MainScreen.loggedIn.backUpAndRestoreButton.setEnabled(MainScreen.n1.getUser().contentEquals("root"));
                                        databasename = database.getText();
                                        try {
                                            Class.forName("com.mysql.cj.jdbc.Driver");
                                            con = DriverManager.getConnection(
                                                    url + databasename, user, pass);
//here sonoo is database ysqname, root is username and password
                                            stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);
                                            verified = true;
                                            setVisible(false);
                                            loggedIn.init();
                                            loggedIn.setVisible(true);
                                            USER.setText("");
                                            PASS.setText("");
                                        } catch (ClassNotFoundException ex) {
                                            //do nothing
                                        } catch (SQLException ex) {
                                            //
                                        }
                                        if (verified) {
                                            LoggedIn();
                                        }
                                    }
                                }

                            }
        );

    }

    String url = "jdbc:mysql://gurukripa.cvnekrmf4svl.eu-north-1.rds.amazonaws.com:3306/";

    void signup() {
        user = USER.getText();
        pass = PASS.getText();
        databasename = user;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                    url, user, pass);
            stmt = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);
            USER.setText("");
            PASS.setText("");
        } catch (ClassNotFoundException ex) {
            ex.printStackTrace();
            return;
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(MainScreen.n1, "You might have entererd wrong password or id");
            return;
        }
        setVisible(false);
        new SignUp().setVisible(true);
    }

}




