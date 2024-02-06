import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.sql.ResultSet;
import java.sql.SQLException;

public class NewBill extends JFrame {
    int getPreviousId(){
        String query="select max(id) from bills;";
        try {
            ResultSet rs= MainScreen.stmt.executeQuery(query);
        if (rs.next()) return rs.getInt(1);
       JOptionPane.showMessageDialog(null,"error");return -2;
        } catch (SQLException e) {
            return -1;
        }


    }
    NewBill(){
        add(panel1);
        WindowListener w=new WindowListener() {
            @Override
            public void windowOpened(WindowEvent e) {

            }

            @Override
            public void windowClosing(WindowEvent e) {
        setVisible(false);
        MainScreen.order.setVisible(true);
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
        };addWindowListener(w);
        int billid=getPreviousId()+1;
        String[] columnNames = {"Item number", "Item name", "Raw", "labour", "Chillai", "Meena", "color meena", "Nagine", "Quantity", "Cost", "$$Gold(in mg)$$", "$$Gold costing$$", "$$Total costing$$"};

        Object[][] data = {
        };

        TableModel model = new DefaultTableModel(data, columnNames);

        billTable.setModel(model);
pack();
setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
    private JPanel panel1;
    private JTable billTable;

}
