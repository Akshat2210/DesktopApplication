import javax.swing.*;

public class Classy {

    void backUp(){
    }
    void restore(){JOptionPane.showMessageDialog(null,"restore");}
    public static void main(String args[])
    {
        Classy object=new Classy();
        Object[] options = {"Backup", "Restore", "Cancel"};

        int result = JOptionPane.showOptionDialog(null, "Select an option:", "Options",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

        if (result == 0) {
            object.backUp();
        } else if (result == 1) {
            object.restore();
        } else if (result == 2) {
            JOptionPane.showMessageDialog(null, "Cancel selected");
        }
    }
}

