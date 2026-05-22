import javax.sound.sampled.Line;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.datatransfer.*;
import java.awt.event.*;
import java.io.IOException;

public class UserInterface implements ActionListener, MouseListener {
    private Color richBlack = new Color(0x0D1B2A);
    private Color oxfordBlue = new Color(0x1B263B);
    private Color yinMnBlue = new Color(0x415A77);
    private Color silverLakeBlue = new Color(0x778DA9);

    private JTabbedPane tabbedPane;

    private PasswordGenerator generator;
    private JTextArea passwordDisplay;
    private JFrame frame;
    private JPanel panel;
    private JLabel strengthCheck;
    private JTextField textField;
    private JCheckBox checkBox;
    private JCheckBox checkBox2;
    private JCheckBox checkBox3;
    private JButton button;
    private JButton copyToClip;
    private JProgressBar strengthRating;
    private Transferable transferable;
    private String newPassword;

    // Varaibles to check user password strength
    private JTextField userPasswordField;
    private JButton checkStrengthButton;
    private JPanel checkPanelInterface;
    private JLabel passwordStrength;
    private JProgressBar passwordRating;

    public UserInterface(){
        generator = new PasswordGenerator();
        frame = new JFrame();

        // Setup frame
        //frame.add(panel,BorderLayout.CENTER);
        //frame.setJMenuBar(menuBar);
        frame.setSize(300, 300);
        frame.setResizable(false);//prevent frame from being resized
        frame.setUndecorated(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setTitle("Password Generator");

        setUpTabbedInterface();

        frame.pack();
        frame.setVisible(true);
    }

    private void setUpTabbedInterface(){
        tabbedPane = new JTabbedPane(SwingConstants.TOP);

        JPanel generatePanel = createGeneratePanel();
        JPanel checkPanel = createCheckPanel();

        tabbedPane.add("Generate", generatePanel);
        tabbedPane.add("Check", checkPanel);

        frame.add(tabbedPane);
    }

    public JPanel createGeneratePanel(){
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");

        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.setAlignmentY(300);

        Border border = BorderFactory.createLineBorder(new Color(0x0d1b2a), 2);
        copyToClip = new JButton("Copy Password");
        copyToClip.setBackground(new Color(0x415A77));
        copyToClip.setForeground(Color.WHITE);
        copyToClip.addActionListener(this);
        copyToClip.setVisible(false);
        //copyToClip.setBorderPainted(false);
        copyToClip.setBorder(border);
        //copyToClip.addMouseListener((MouseListener) this);

        button = new JButton("Generate Password");
        button.addActionListener(this);
        button.addMouseListener((MouseListener) this);
        //button.setSize(20, 20);
        button.setBackground(new Color(0x415A77));
        button.setForeground(Color.WHITE);
        //button.setBorderPainted(false);
        button.setBorder(border);
        //button.setMargin(new Insets(5, 0, 5, 0));

        passwordDisplay = new JTextArea(2, 30);
        passwordDisplay.setEditable(false);
        passwordDisplay.setWrapStyleWord(true);
        passwordDisplay.setLineWrap(true);
        passwordDisplay.setForeground(oxfordBlue);

        strengthRating = new JProgressBar();
        strengthRating.setBackground(new Color(0x0d1b2a));
        strengthRating.setBorderPainted(false);
        strengthRating.setValue(0);
        //strengthRating.setForeground(new Color(0x70e7a3));

        Border textFieldBorder = BorderFactory.createLineBorder(new Color(0x415A77), 2);
        textField = new JTextField("Length");
        textField.setBounds(100, 100, 0, 0);
        textField.setForeground(Color.GRAY);
        textField.setBorder(textFieldBorder);
        //textField.setMargin(new Insets(50, 50, 50, 50));

        //Adds the focusListener
        textField.addFocusListener(new FocusListener()   {
            @Override
            public void focusGained(FocusEvent e){
                if (textField.getText().equals("Length")){
                    textField.setText("");
                    textField.setForeground(new Color(0x84A98C));
                }
            }

            @Override
            public void focusLost(FocusEvent e){
                if(textField.getText().isEmpty()){
                    textField.setText("Length");
                    textField.setForeground(Color.GRAY);
                }
            }
        });

        // Checks if user wants uppercase letters
        checkBox = new JCheckBox("Include uppercase?");
        checkBox.setBackground(new Color(0x778DA9));
        checkBox.setForeground(new Color(0x0D1B2A));

        // Checks if user wants numbers
        checkBox2 = new JCheckBox("Include numbers?");
        checkBox2.setBackground(new Color(0x778DA9));
        checkBox2.setForeground(new Color(0x0D1B2A));

        // Checks if user wants special characters
        checkBox3 = new JCheckBox("Include special characters?");
        checkBox3.setBackground(new Color(0x778DA9));
        checkBox3.setForeground(new Color(0x0D1B2A));


        //Color transparentRichBlack = new Color(0x000D1B2A, true);
        strengthCheck = new JLabel("");
        panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(350, 300, 300, 300));
        panel.setLayout(new GridLayout(0, 1));
        //panel.setOpaque(true);
        panel.setBackground(silverLakeBlue);
        //panel.add(menuBar);
        panel.add(textField);
        panel.add(checkBox);
        panel.add(checkBox2);
        panel.add(checkBox3);
        panel.add(passwordDisplay);
        panel.add(button);
        panel.add(copyToClip);
        panel.add(strengthCheck);
        panel.add(strengthRating);

        passwordDisplay.setBackground(panel.getBackground());

        return panel;
    }

    public JPanel createCheckPanel(){
        Border passwordFieldBorder = BorderFactory.createLineBorder(yinMnBlue, 2);
        userPasswordField = new JTextField("Enter your password");
        userPasswordField.setBounds(100, 100, 0, 0);
        userPasswordField.setForeground(Color.GRAY);
        userPasswordField.setBorder(passwordFieldBorder);
        //Adds the focusListener
        userPasswordField.addFocusListener(new FocusListener()   {
            @Override
            public void focusGained(FocusEvent e){
                if (userPasswordField.getText().equals("Enter your password")){
                    userPasswordField.setText("");
                    userPasswordField.setForeground(silverLakeBlue);
                }
            }

            @Override
            public void focusLost(FocusEvent e){
                if(userPasswordField.getText().isEmpty()){
                    userPasswordField.setText("Enter your password");
                    userPasswordField.setForeground(Color.GRAY);
                }
            }
        });

        // Creates the button to check if the password is strong or weak
        checkStrengthButton = new JButton("Check Password");
        checkStrengthButton.addActionListener(this);
        checkStrengthButton.addMouseListener((MouseListener) this);
        checkStrengthButton.setBackground(new Color(0x415A77));
        checkStrengthButton.setForeground(Color.WHITE);

        passwordStrength = new JLabel("");

        passwordRating = new JProgressBar();
        passwordRating.setBackground(new Color(0x0d1b2a));
        passwordRating.setBorderPainted(false);
        passwordRating.setValue(0);

        checkPanelInterface = new JPanel();
        checkPanelInterface.setBorder(BorderFactory.createEmptyBorder(350, 300, 300, 300));
        checkPanelInterface.setLayout(new GridLayout(0, 1));
        checkPanelInterface.setBackground(silverLakeBlue);
        checkPanelInterface.add(userPasswordField);
        checkPanelInterface.add(checkStrengthButton);
        checkPanelInterface.add(passwordStrength);
        checkPanelInterface.add(passwordRating);

        checkPanelInterface.add(new JLabel("")); // spacer
        checkPanelInterface.add(new JLabel("")); // spacer
        checkPanelInterface.add(new JLabel("")); // spacer
        checkPanelInterface.add(new JLabel("")); // spacer
        checkPanelInterface.add(new JLabel(""));


        return checkPanelInterface;
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==button){
            int length=0;

            try{
                length = Integer.parseInt(textField.getText());
            }catch(NumberFormatException nfe){
                JOptionPane.showMessageDialog(null,"Must Enter Number");
                //copyToClip.setVisible(false);
            }

            boolean includeUpper = checkBox.isSelected();
            boolean includeNumbers = checkBox2.isSelected();
            boolean includeSpecial = checkBox3.isSelected();

            generator.setCharacterPool(includeUpper, includeNumbers, includeSpecial);
            newPassword = generator.generatePassword(length, includeUpper, includeNumbers, includeSpecial);
            passwordDisplay.setText("Password Generated: " + newPassword);

            copyToClip.setVisible(true);

            if(generator.isStrong(newPassword, includeUpper, includeNumbers, includeSpecial)){
                strengthCheck.setText("Strong Password");
                strengthRating.setValue(100);
                strengthRating.setForeground(new Color(0x70e7a3));
            }else{
                strengthCheck.setText("Weak Password");
                strengthRating.setValue(25);
                strengthRating.setForeground(new Color(0xe77070));
            }
        }

        if(e.getSource()==copyToClip){
            if(newPassword != null && !newPassword.isEmpty()){
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                StringSelection stringSelection = new StringSelection(newPassword);
                clipboard.setContents(stringSelection, stringSelection);
                JOptionPane.showMessageDialog(null, "Password Copied");
            }
        }else{
            //JOptionPane.showMessageDialog(null, "No password generated yet!");
        }

        if(e.getSource()==checkStrengthButton){
            String userPassword = userPasswordField.getText();

            boolean isPasswordStrong = generator.isStrong(userPassword, true, true, true);

            if(isPasswordStrong){
                passwordStrength.setText("Strong Password");
                passwordRating.setValue(100);
                passwordRating.setForeground(new Color(0x70e7a3));
            }else{
                passwordStrength.setText("Weak Password");
                passwordRating.setValue(25);
                passwordRating.setForeground(new Color(0xe77070));
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e){
        button.setBackground(new Color(0x1B263B));
    }
    @Override
    public void mouseEntered(MouseEvent e){
        if(e.getSource() == button){
            button.setBackground(new Color(0x1B263B));
            button.setForeground(Color.WHITE);
        }else if (e.getSource() == copyToClip){
            copyToClip.setBackground(new Color(0x1B263B));
            //copyToClip.setForeground(Color.WHITE);
        }else if (e.getSource() == checkStrengthButton){
            checkStrengthButton.setBackground(new Color(0x1B263B));
            checkStrengthButton.setForeground(Color.WHITE);
        }
    }
    @Override
    public void mouseExited(MouseEvent e){
        if(e.getSource() == button){
            button.setBackground(new Color(0x415A77));
            button.setForeground(Color.WHITE);
        }else if (e.getSource() == copyToClip){
            copyToClip.setBackground(new Color(0x415A77));
            //copyToClip.setForeground(Color.WHITE);
        }else if(e.getSource() == checkStrengthButton){
            checkStrengthButton.setBackground(new Color(0x415A77));
            checkStrengthButton.setForeground(Color.WHITE);
        }
    }
    @Override
    public void mousePressed(MouseEvent e){
        if(e.getSource() == button){
            button.setBackground(new Color(0x1B263B));
            button.setForeground(Color.WHITE);
        }else if (e.getSource() == copyToClip){
            copyToClip.setBackground(new Color(0x1B263B));
            //copyToClip.setForeground(Color.WHITE);
        }else if(e.getSource() == checkStrengthButton){
            checkStrengthButton.setBackground(new Color(0x1B263B));
            checkStrengthButton.setForeground(Color.WHITE);
        }
    }
    @Override
    public void mouseReleased(MouseEvent e){

    }
}
