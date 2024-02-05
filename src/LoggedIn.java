import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LoggedIn extends JFrame {
    private JButton accountsButton;
    private JPanel panel1;
    private JButton signOutButton;
    private JButton ORDERSButton;
    private JButton stocksButton;
    public JButton backUpAndRestoreButton;

    void backUp() {
    }
    void restore(){}

    public static void main(String args[]) {
        LoggedIn i = new LoggedIn();

    }

    public void init() {
        MainScreen.accounts = new Accounts();
        MainScreen.accounts.addWindowListener(MainScreen.windowListener);
        MainScreen.transaction = new newTransaction();
        MainScreen.transaction.addWindowListener(MainScreen.windowListener);
        MainScreen.addPeople = new AddPeople();
        MainScreen.addPeople.addWindowListener(MainScreen.windowListener);
        MainScreen.order = new Order();
        MainScreen.order.addWindowListener(MainScreen.windowListener);


    }

    public LoggedIn() {
        setSize(300, 300);
        setLocation(MainScreen.fullx / 2 - 150, MainScreen.fully / 2 - 150);
        setContentPane(panel1);


        accountsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                MainScreen.accounts.setVisible(true);
            }
        });
        signOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainScreen.n1.clearPass();
                dispose();
                MainScreen.n1.setVisible(true);
            }
        });

        ORDERSButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainScreen.order.setVisible(true);
                setVisible(false);
            }
        });
        backUpAndRestoreButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Object[] options = {"Backup", "Restore", "Cancel"};

                int result = JOptionPane.showOptionDialog(null, "Select an option:", "Options",
                        JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

                if (result == 0) {
                    backUp();
                } else if (result == 1) {
                    restore();
                } else if (result == 2) {
                    JOptionPane.showMessageDialog(null, "Cancel selected");
                }

            }
        });

        stocksButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new StockManager().setVisible(true);
            }
        });
    }

    void backup() {

        Tester t = new Tester();
        String user = MainScreen.n1.getUser();
        System.out.print(user);
        try {
            MainScreen.stmt.execute("use userAuth");
            ResultSet rs = MainScreen.stmt.executeQuery("select dbnam from dbset;");
            StringBuilder fileContent = new StringBuilder();
            StringBuilder databaseList = new StringBuilder();
            ArrayList<String> a = new ArrayList<>();
            while (rs.next()) {
                fileContent.append("mysqldump -u root -p").append(MainScreen.n1.getPass()).append(" ").append(rs.getString("dbnam")).append(">C:\\Windows\\Temp\\").append(rs.getString("dbnam")).append("\n");
                a.add(rs.getString("dbnam"));
                databaseList.append(rs.getString("dbnam")).append("\n");
            }
            fileContent.append("cls\ncd E:\\Akshat\\PROGRAMMING\\JAVA\\ManagementProject\\src\\" + "\n" + "python E:\\Akshat\\PROGRAMMING\\JAVA\\ManagementProject\\src\\app.py \n");
            fileContent.append("cd C:\\Windows\\Temp\nexit");
            t.createFile("C:\\Windows\\Temp\\del.bat", fileContent.toString());
            t.createFile("list", databaseList.toString());
            t.runCommand("C:\\Windows\\Temp\\del.bat");

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
