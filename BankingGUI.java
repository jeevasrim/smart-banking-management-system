import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankingGUI extends JFrame implements ActionListener {

    JTextField txtAccNo;
    JTextField txtName;
    JTextField txtBalance;

    JButton btnCreate;
    JButton btnDeposit;
    JButton btnWithdraw;
    JButton btnTransfer;
    JButton btnSearch;
    JButton btnTotal;
    JButton btnExit;
    JButton btnClear;

    JTextArea output;

    JLabel footer;

    JLabel status;

    Bank bank = new Bank();

    public BankingGUI() {

        setTitle("🏦 Smart Banking System");
        setSize(900,800);
        setLayout(null);
        setResizable(false);
        getContentPane().setBackground(new Color(240,248,255));
        
        JLabel title = new JLabel("🏦 SMART BANKING SYSTEM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(25, 70, 160));
        title.setBounds(150,15,500,40);
        add(title);

       JLabel subTitle = new JLabel("Your Trusted Banking Partner");
       subTitle.setFont(new Font("Segoe UI", Font.ITALIC,18));
       subTitle.setForeground(new Color(120,120,120));
       subTitle.setHorizontalAlignment(SwingConstants.CENTER);
       subTitle.setBounds(170,55,420,30);
       add(subTitle);

        JLabel l1 = new JLabel("Account Number");
        l1.setBounds(120,120,170,30);
        add(l1);
        l1.setFont(new Font("Segoe UI", Font.BOLD,15));

        txtAccNo = new JTextField();
        txtAccNo.setBounds(300,120,250,35);
        add(txtAccNo);
        txtAccNo.setBorder(BorderFactory.createLineBorder(
        new Color(30,144,255),2));
        txtAccNo.setFont(new Font("Segoe UI",Font.PLAIN,16));
        txtAccNo.setBackground(Color.WHITE);

        JLabel l2 = new JLabel("Account Holder");
        l2.setBounds(120,180,170,30);
        add(l2);
        l2.setFont(new Font("Segoe UI", Font.BOLD,15));

        txtName = new JTextField();
        txtName.setBounds(300,180,250,35);        
        add(txtName);
        txtName.setBorder(BorderFactory.createLineBorder(
        new Color(30,144,255),2));
        txtName.setFont(new Font("Segoe UI",Font.PLAIN,16));
        txtName.setBackground(Color.WHITE);

        JLabel l3 = new JLabel("Amount / Balance");
        l3.setBounds(120,240,170,30);
        add(l3);
        l3.setFont(new Font("Segoe UI", Font.BOLD,15));

        txtBalance = new JTextField();
        txtBalance.setBounds(300,240,250,35);
        add(txtBalance);
        txtBalance.setBorder(BorderFactory.createLineBorder(
        new Color(30,144,255),2));
        txtBalance.setFont(new Font("Segoe UI",Font.PLAIN,16));
        txtBalance.setBackground(Color.WHITE);

        btnCreate = new JButton("Create");
        btnDeposit = new JButton("Deposit");
        btnWithdraw = new JButton("Withdraw");
        btnTransfer = new JButton("Transfer");
        btnSearch = new JButton("Search");
        btnTotal = new JButton("Total Accounts");
        btnExit = new JButton("Exit");
        btnClear = new JButton("Clear");

        btnCreate.setBounds(70,330,140,45);
        btnDeposit.setBounds(230,330,140,45);
        btnWithdraw.setBounds(390,330,150,45);
        btnTransfer.setBounds(70,400,140,45);
        btnSearch.setBounds(230,400,140,45);
        btnTotal.setBounds(390,400,170,45);
        btnClear.setBounds(590,400,120,45);
        btnExit.setBounds(300,470,140,45);

        add(btnCreate);
        add(btnDeposit);
        add(btnWithdraw);
        add(btnTransfer);
        add(btnSearch);
        add(btnTotal);
        add(btnExit);
        add(btnClear);

        btnCreate.addActionListener(this);
        btnDeposit.addActionListener(this);
        btnWithdraw.addActionListener(this);
        btnTransfer.addActionListener(this);
        btnSearch.addActionListener(this);
        btnTotal.addActionListener(this);
        btnExit.addActionListener(this);
        btnClear.addActionListener(this);

        styleButton(btnCreate,new Color(46,204,113));
        styleButton(btnDeposit,new Color(52,152,219));
        styleButton(btnWithdraw,new Color(243,156,18));
        styleButton(btnTransfer,new Color(155,89,182));
        styleButton(btnSearch,new Color(26,188,156));
        styleButton(btnTotal,new Color(52,73,94));
        styleButton(btnExit,new Color(231,76,60));
        styleButton(btnClear,new Color(127,140,141));

        output = new JTextArea();
        output.setEditable(false);
        output.setBackground(new Color(248,249,250));
        output.setForeground(new Color(40,40,40));
        output.setFont(new Font("Consolas",Font.PLAIN,15));
        output.setBorder(BorderFactory.createEmptyBorder(
        10,10,10,10));

        JScrollPane pane = new JScrollPane(output);
        pane.setBounds(60,540,750,180);
        pane.setBorder(BorderFactory.createLineBorder(
        new Color(0,102,204),2));
        add(pane);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            if (e.getSource() == btnCreate) {

                int acc = Integer.parseInt(txtAccNo.getText());
                String name = txtName.getText();
                double bal = Double.parseDouble(txtBalance.getText());

                bank.createAccount(acc, name, bal);

                output.append("Account Created Successfully\n");
            }

            if (e.getSource() == btnDeposit) {

                int acc = Integer.parseInt(txtAccNo.getText());
                double amt = Double.parseDouble(txtBalance.getText());

                if(bank.deposit(acc, amt))
                    output.append("Deposit Successful\n");
                else
                    output.append("Account Not Found\n");
            }

            if (e.getSource() == btnWithdraw) {

                int acc = Integer.parseInt(txtAccNo.getText());
                double amt = Double.parseDouble(txtBalance.getText());

                if(bank.withdraw(acc, amt))
                    output.append("Withdrawal Successful\n");
                else
                    output.append("Insufficient Balance or Account Not Found\n");
            }

            if (e.getSource() == btnTransfer) {

                String to = JOptionPane.showInputDialog("Enter Receiver Account Number");

                String amt = JOptionPane.showInputDialog("Enter Amount");

                int fromAcc = Integer.parseInt(txtAccNo.getText());

                if(bank.transfer(fromAcc,Integer.parseInt(to),Double.parseDouble(amt)))
                    output.append("Transfer Successful\n");
                else
                    output.append("Transfer Failed\n");
            }

            if (e.getSource() == btnSearch) {

                int acc = Integer.parseInt(txtAccNo.getText());

                Account a = bank.searchAccount(acc);

                if(a!=null){

                    output.append("\n");
                    output.append("Account Number : "+a.getAccountNumber()+"\n");
                    output.append("Account Holder : "+a.getAccountHolderName()+"\n");
                    output.append("Balance : "+a.getBalance()+"\n\n");

                }else{

                    output.append("Account Not Found\n");
                }
            }

            if (e.getSource() == btnTotal) {

                output.append("Total Accounts : "+bank.totalAccounts()+"\n");
            }

            if (e.getSource() == btnExit) {

                System.exit(0);

            }
            if(e.getSource()==btnClear){

                txtAccNo.setText("");

                txtName.setText("");

                txtBalance.setText("");

                txtAccNo.requestFocus();

                status.setText("Fields Cleared");

        }

        }
        catch(Exception ex){

            JOptionPane.showMessageDialog(this,"Please enter valid details.");
        }

    }
    private void styleButton(JButton button, Color color) {

    button.setBackground(color);
    button.setForeground(Color.WHITE);

    button.setFocusPainted(false);

    button.setFont(new Font("Segoe UI", Font.BOLD,14));

    button.setCursor(new Cursor(Cursor.HAND_CURSOR));

}

    public static void main(String[] args) {

        new BankingGUI();

    }

}