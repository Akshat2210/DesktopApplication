import javax.swing.*;
import javax.swing.event.CellEditorListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.EventObject;

public class NewBill extends JFrame {
    int SNo;
    int id;
    // Assuming the row data is stored in a 2D array called data
// and the gold rate per gra
// intm is stored in a variable called goldratepergram
    int goldratepergram = 6350;
    String name;

    void insertithItem(int rownumber) throws SQLException {
        String[] values = new String[13];
        for (int i = 0; i < 13; i++) {
            values[i] = billTable.getValueAt(rownumber, i).toString();
        }
        String sql = "INSERT INTO billnumber (customerName, itemName, K, L, C, M, CM, Gold, id, quantity,SNO) VALUES (?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = MainScreen.con.prepareStatement(sql);
        pstmt.setString(1, name); // set the customer name
        pstmt.setString(2, values[1]); // set the item name
        pstmt.setInt(3, Integer.parseInt(values[2])); // set the raw value
        pstmt.setInt(4, Integer.parseInt(values[3])); // set the labour value
        pstmt.setInt(5, Integer.parseInt(values[4])); // set the chillai value
        pstmt.setInt(6, Integer.parseInt(values[5])); // set the meena value
        pstmt.setInt(7, Integer.parseInt(values[6])); // set the color meena value
        pstmt.setInt(8, Integer.parseInt(values[10])); // set the gold value
        pstmt.setDouble(9, id); // set the id value
        pstmt.setInt(10, Integer.parseInt(values[8])); // set the quantity value
        pstmt.setInt(11, SNo); // set the sno value
        pstmt.executeUpdate();
        SNo++;
    }

    String[] calculateAndAppendValues(int i) {
        // Get the values of raw, labour, chillai, meena, color meena, nagine, quantity, and gold from the row
        String[] data = new String[13];
        DefaultTableModel m = (DefaultTableModel) billTable.getModel();
        for (int k = 0; k < 13; k++) {
            data[k] = billTable.getValueAt(i, k).toString();

        }
        double raw = Double.parseDouble(data[2]);
        double labour = Double.parseDouble(data[3]);
        double chillai = Double.parseDouble(data[4]);
        double meena = Double.parseDouble(data[5]);
        double colorMeena = Double.parseDouble(data[6]);
        double nagine = Double.parseDouble(data[7]);
        double quantity = Double.parseDouble(data[8]);
        double gold = Double.parseDouble(data[10]);

        // Calculate the cost as the sum of raw, labour, chillai, meena, color meena, and nagine multiplied by quantity
        double cost = (raw + labour + chillai + meena + colorMeena + nagine) * quantity;

        // Calculate the gold costing as gold(in mg) * goldratepergram / 100
        double goldCosting = gold * goldratepergram / 1000;

        // Calculate the total costing as the sum of cost and gold costing
        double totalCosting = cost + goldCosting;

        // Append the cost, gold costing, and total costing to the row
        data[9] = String.valueOf(cost);
        data[11] = String.valueOf(goldCosting);
        data[12] = String.valueOf(totalCosting);
        return data;
    }

    int getPreviousId() {
        String query = "select max(id) from bills;";
        try {
            ResultSet rs = MainScreen.stmt.executeQuery(query);
            if (rs.next()) {
                return rs.getInt(1) == 0 ? 1 : rs.getInt(1);
            }
            JOptionPane.showMessageDialog(null, "error");
            return -2;
        } catch (SQLException e) {
            return 0;
        }
    }

    int getInsertSno(int id) {
        try {
            String query = "select max(SNO) from billnumber where id=" + id + ";";
            ResultSet rs = MainScreen.stmt.executeQuery(query);
            if (rs.next()) {

                return rs.getInt(1);
            }
            JOptionPane.showMessageDialog(null, "error");
            return -1;
        } catch (SQLException e) {
            return -1;
        }
    }

    NewBill(String name) {
        add(panel1);
        this.name = name;
        WindowListener w = new WindowListener() {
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
        };
        addWindowListener(w);
        String[] columnNames = {"Item number", "Item name", "Raw", "labour", "Chillai", "Meena", "color meena", "Nagine", "Quantity", "Cost", "Gold(in mg)", "Gold costing", "Total costing"};
        String[][] data = new String[1][13];
        Arrays.fill(data[0], "0");
        data[0][0] = "1";
        data[0][1] = "";

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return (column != 0 && column != 9 && column != 11 && column != 12);
            }
        };
        billTable.setModel(model);
        pack();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        billTable.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                addButton.setEnabled(e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_TAB);

                submitBillButton.setEnabled(e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_TAB);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                String[] values = calculateAndAppendValues(billTable.getSelectedRow());
                for (int i = 0; i < 13; i++) {
                    model.setValueAt(values[i], billTable.getSelectedRow(), i);
                }
            }
        });
        SNo = getInsertSno(id) + 1;
        String sql = null;
        try {
            sql = "INSERT INTO bills (CustName, ForwardAmount, CurAmount, goldrate) VALUES (?, 0, 0, 0)";
            PreparedStatement pstmt = MainScreen.con.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.executeUpdate();
        } catch (SQLException e) {
        }
        id = getPreviousId();

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                DefaultTableModel m = (DefaultTableModel) billTable.getModel();
                for (int i = 0; i < 13; i++) {
                    try {
                        if (m.getValueAt(m.getRowCount() - 1, i).toString().contentEquals("")) {
                            JOptionPane.showMessageDialog(null, "Please input all the values");

                            return;
                        }
                        if (i != 1)
                            Double.parseDouble(m.getValueAt(m.getRowCount() - 1, i).toString());
                    } catch (NullPointerException n) {
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "invalid number values entered");
                        return;
                    }
                }
                try {
                    String query = "";

//                    String[] columnNames = {"Item number",
//                    "Item name",1
//                    "Raw",2
//                    "labour3",
//                    "Chillai",4
//                    "Meena",5
//                    "color meena",6
//                    "Nagine",7
//                    "Quantity",8
//                    "Cost",9
//                    "Gold(in mg)",10
//                    "Gold costing", 11
//                    "Total costing"};12
                    insertithItem(billTable.getRowCount() - 1);

                } catch (SQLException ex) {
                }
                data[0][0] = SNo + "";
                m.addRow(data[0]);

                billTable.grabFocus();
            }
        });
//        billTable.addKeyListener(new KeyAdapter() {
//            @Override
//            public void keyPressed(KeyEvent e) {
//                super.keyPressed(e);
//                System.out.print("hi");
//
//                if(billTable.getSelectedColumn()!=1 && billTable.getSelectedColumn()!=-1)
//                {
//                    try{
//
//                            double x=Double.parseDouble(billTable.getValueAt(billTable.getSelectedRow(), billTable.getSelectedColumn()).toString());
//
//                        System.out.print("hi");
//                    }catch (NumberFormatException ex){
//                        JOptionPane.showMessageDialog(null, "please do not enter invalid values");
//                    }
//                }
//            }
//        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DefaultTableModel m = (DefaultTableModel) billTable.getModel();
                String[] columnNames = {"Item number", "Item name", "Raw", "labour", "Chillai", "Meena", "color meena", "Nagine", "Quantity", "Cost", "Gold(in mg)", "Gold costing", "Total costing"};

                try {
                    MainScreen.stmt.executeUpdate("delete from billnumber where (sno= " + (billTable.getSelectedRow() + 1) + ") and id=" + id + ";");
                    m.removeRow(billTable.getSelectedRow());

                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(null, "fail");
                }

            }
        });
        submitBillButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int total = 0;
                try {
                    MainScreen.stmt.executeUpdate("delete from bills where id=" + id);
                    System.out.println(id + "bhaiya bhaiya");
                    MainScreen.stmt.executeUpdate("insert into bills (id,custname,forwardamount,curamount,goldrate) values(" + id + ",'test',0,0,0);");

                    for (int i = 0; i < billTable.getRowCount(); i++) {
                        insertithItem(i);
                    }
                    MainScreen.updateOutstandings("test", id);
                    ResultSet rs = MainScreen.stmt.executeQuery("select date_,amount from accounts where (name='" + name + "') and (bill_id=" + id + ");");
                    while (rs.next()) {
                        textArea2.append(rs.getString("date_")+":");
                        textArea2.append(rs.getString("amount")+"\n");

                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    NewBill(int mode,String name) {
        this(name);
        if (mode == 0)//means new bill
        {

        } else //means existing bill
        {

        }
    }

    private JPanel panel1;
    private JTable billTable;
    private JButton addButton;
    private JButton editButton;
    private JButton removeButton;
    private JButton submitBillButton;
    private JTextArea textArea1;
    private JTextArea textArea2;

}
