import javax.swing.*;
import java.util.HashMap;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.awt.Color;
import java.awt.Font;

public class fisching {
    static String youser = "";
    static HashMap<String, String> users = new HashMap<>();
    public static void main(String[] args) {

        JFrame login = new JFrame("log in to fisch shrine");
        login.setSize(600, 400);
        login.setLocationRelativeTo(null);
        login.setLayout(null);
        login.setResizable(false);

        JLabel l1, l2;
        JTextField t1;
        JPasswordField p1;
        JButton btn1, signupbtn;
        
        l1 = new JLabel("username");
        l1.setBounds(150, 70, 300, 30);
        login.add(l1);

        t1 = new JTextField();
        t1.setBounds(150, 100, 300, 30);
        login.add(t1);

        l2 = new JLabel("password");
        l2.setBounds(150, 140, 300, 30);
        login.add(l2);

        p1 = new JPasswordField();
        p1.setBounds(150, 170, 300, 30);
        login.add(p1);

        btn1 = new JButton("login");
        btn1.setBounds(150, 230, 140, 30);
        login.add(btn1);

        signupbtn = new JButton("sign up");
        signupbtn.setBounds(310, 230, 140, 30);
        login.add(signupbtn);

        btn1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = t1.getText();
                String pass = new String(p1.getPassword());

                if (users.containsKey(user) && users.get(user).equals(pass)) {
                    youser = user;
                    login.dispose();
                    thepage();
                } else {
                    JOptionPane.showMessageDialog(login, "invalid");
                }
            }
        });

        signupbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                login.setVisible(false); 
                signup(login); 
            }
        });

        login.setVisible(true);
    }

    static void signup(JFrame login) {
        JFrame signup = new JFrame("sign up to fisch shrine");
        signup.setSize(600, 400);
        signup.setLocationRelativeTo(null);
        signup.setLayout(null);
        signup.setResizable(false);

        JLabel l1, l2;
        JTextField t1;
        JPasswordField p1;
        JButton sbmt, cncl;

        l1 = new JLabel("create username");
        l1.setBounds(150, 70, 300, 30);
        signup.add(l1);

        t1 = new JTextField();
        t1.setBounds(150, 100, 300, 30);
        signup.add(t1);

        l2 = new JLabel("create password");
        l2.setBounds(150, 140, 300, 30);
        signup.add(l2);

        p1 = new JPasswordField();
        p1.setBounds(150, 170, 300, 30);
        signup.add(p1);

        sbmt = new JButton("sign up");
        sbmt.setBounds(150, 230, 140, 30);
        signup.add(sbmt);

        cncl = new JButton("back to login");
        cncl.setBounds(310, 230, 140, 30);
        signup.add(cncl);

        sbmt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String user = t1.getText();
                String pass = new String(p1.getPassword());

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(signup, "enter username and password");
                } else if (users.containsKey(user)) {
                    JOptionPane.showMessageDialog(signup, "username already exists");
                } else {
                    users.put(user, pass);
                    JOptionPane.showMessageDialog(signup, "you can now login");
                    signup.dispose();
                    login.setVisible(true);
                }
            }
        });

        cncl.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                signup.dispose();
                login.setVisible(true);
            }
        });

        signup.setVisible(true);
    }


    static void thepage() {
        JFrame page1 = new JFrame("your fisch shrine");
        page1.setSize(700, 500);
        page1.setLocationRelativeTo(null);
        page1.setLayout(null);
        page1.setResizable(false);

        JLabel profile, fihtitle1, fihtitle2, fihnamelabel, fihheightlabel, fihweightlabel, fihpricelabel;
        JTextField fihnamefield, fihpricefield, fihheightfield, fihweightfield;
        JButton clearbtn, addbtn;
        JScrollPane scrollp;
        JTable shrinetable;

        profile = new JLabel("welcome, " + youser);
        profile.setBounds(20, 10, 300, 30);
        page1.add(profile);

        fihtitle1 = new JLabel("the shrine");
        fihtitle1.setBounds(300, 30, 300, 30);
        fihtitle1.setFont(new Font("Arial", Font.PLAIN, 20));
        fihtitle1.setForeground(Color.RED);
        page1.add(fihtitle1);

        fihtitle2 = new JLabel("(the list of your caught fisches)");
        fihtitle2.setBounds(270, 50, 300, 30);
        fihtitle2.setFont(new Font("Arial", Font.PLAIN, 10));
        fihtitle2.setForeground(Color.GRAY);
        page1.add(fihtitle2);

        String[] columns = {"ficsh", "weight (kg)", "height (cm)", "price (₱)"};
        DefaultTableModel theshrine = new DefaultTableModel(columns, 0);

        shrinetable = new JTable(theshrine);

        scrollp = new JScrollPane(shrinetable);
        scrollp.setBounds(20, 80, 650, 250);
        page1.add(scrollp);

        fihnamelabel = new JLabel("name:");
        fihnamelabel.setBounds(20, 350, 50, 30);
        page1.add(fihnamelabel);

        fihnamefield = new JTextField();
        fihnamefield.setBounds(70, 350, 120, 30);
        page1.add(fihnamefield);

        fihweightlabel = new JLabel("weight (kg):");
        fihweightlabel.setBounds(200, 350, 80, 30);
        page1.add(fihweightlabel);

        fihweightfield = new JTextField();
        fihweightfield.setBounds(280, 350, 60, 30);
        page1.add(fihweightfield);

        fihheightlabel = new JLabel("height (cm):");
        fihheightlabel.setBounds(350, 350, 80, 30);
        page1.add(fihheightlabel);

        fihheightfield = new JTextField();
        fihheightfield.setBounds(430, 350, 60, 30);
        page1.add(fihheightfield);

        fihpricelabel = new JLabel("price (₱):");
        fihpricelabel.setBounds(500, 350, 60, 30);
        page1.add(fihpricelabel);

        fihpricefield = new JTextField();
        fihpricefield.setBounds(560, 350, 80, 30);
        page1.add(fihpricefield);

        addbtn = new JButton("add fisch");
        addbtn.setBounds(210, 400, 120, 30);
        page1.add(addbtn);

        clearbtn = new JButton("delete fisch");
        clearbtn.setBounds(370, 400, 120, 30);
        page1.add(clearbtn);

        addbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = fihnamefield.getText();
                String weight = fihweightfield.getText();
                String height = fihheightfield.getText();
                String price = fihpricefield.getText();

                if (name.isEmpty() || weight.isEmpty() || height.isEmpty() || price.isEmpty()) {
                    JOptionPane.showMessageDialog(page1, "fill in fisch first");
                } else {
                    theshrine.addRow(new Object[]{name, weight, height, price});
                    fihnamefield.setText("");
                    fihweightfield.setText("");
                    fihheightfield.setText("");
                    fihpricefield.setText("");
                }
            }
        });

        clearbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int rowCount = theshrine.getRowCount();
                if (rowCount > 0) {
                    theshrine.removeRow(rowCount - 1);
                } else {
                    JOptionPane.showMessageDialog(page1, "no fisch to remove");
                }
            }
        });

        page1.setVisible(true);
    }
}
