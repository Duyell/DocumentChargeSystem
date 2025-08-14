import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

public class FirstWindow {

    public static void main(String[] args) {
         test04();
    }

    static class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {

        }
    }

    public static void test04(){
        JLabel userNameLabel = new JLabel("用户名");
        JLabel passwordLabel = new JLabel("密码");
        userNameLabel.setBounds(100, 30, 50, 20);
        passwordLabel.setBounds(105, 70, 45, 20);


        TextField textField = new TextField();
        TextField passwordField = new TextField();
        textField.setBounds(150, 30, 100, 20);
        passwordField.setBounds(150, 70, 100, 20);
        passwordField.setText("");
        textField.setText("");
        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                System.out.println(text);
            }
        });
        textField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                System.out.println(text);
            }
        });
        JFrame frame = new JFrame("系统登录");

        JButton button1 = new JButton("登录");
        JButton button2 = new JButton("退出");
        button1.setBounds(100, 140, 60, 30);
        button2.setBounds(200, 140, 60,  30);

        ButtonListener listener = new ButtonListener();
        button1.addActionListener(listener);
        button2.addActionListener(listener);
        textField.addActionListener(listener);
        passwordField.addActionListener(listener);

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText();
                String password = passwordField.getText();
                try {
                    login(frame,text, password);
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
                System.out.println("username: " + text);
                System.out.println("password: " + password);
            }
        });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        frame.setLayout(null);

        frame.add(userNameLabel);
        frame.add(passwordLabel);
        frame.add(button1);
        frame.add(button2);
        frame.add(passwordField);
        frame.add(textField);
        frame.setSize(400, 240);
        frame.setLocation(300,200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        frame.setVisible(true);



    }

    private static void login(JFrame frame, String username, String password) throws SQLException {

        AbstractUser nowAbstractUser = DataProcessing.searchUser(username,password);
        if(nowAbstractUser == null){
            JDialog dialog = new JDialog(frame, "登录失败");
            dialog.setLayout(new FlowLayout());
            JLabel label = new JLabel("用户名或密码错误，请重新输入！");
            dialog.add(label);
            dialog.setSize(200, 100);
            dialog.setLocationRelativeTo(frame);
            dialog.setVisible(true);
            new Timer(5000, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    dialog.dispose();
                    frame.dispose();
                    test04();
                }
            }).start();
        }else{
            frame.dispose();
            createMainUi(nowAbstractUser);
        }
    }

    private static void createMainUi(AbstractUser nowAbstractUser){
        JFrame frame = new JFrame("");
        switch (nowAbstractUser.getRole()){
            case "administrator":
                frame.setTitle("系统管理员");
                break;
            case "browser":
                frame.setTitle("档案浏览人员");
                break;
            case "operator":
                frame.setTitle("档案录入人员");
                break;
            default:
                break;
        }
        frame.setLayout(new BorderLayout());
        frame.setSize(800, 600);
        JMenuBar menuBar = new JMenuBar();
        JMenu menu1 = new JMenu("用户管理");
        JMenuItem userAdd = new JMenuItem("新增用户");
        JMenuItem userDelete = new JMenuItem("删除用户");
        JMenuItem userModify = new JMenuItem("修改用户");
        JMenuItem userSearch = new JMenuItem("用户列表");
        JFrame secondFrame = new JFrame();
        createSecondUi(secondFrame);

        userAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                secondFrame.setVisible(true);

            }
        });
        userDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                secondFrame.setVisible(true);

            }
        });
        userModify.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                secondFrame.setVisible(true);

            }
        });

        menu1.add(userAdd);
        menu1.add(userDelete);
        menu1.add(userModify);
        menu1.add(userSearch);
        JMenu menu2 = new JMenu("档案管理");
        JMenuItem fileUpload = new JMenuItem("档案上传");
        JMenuItem fileDownload = new JMenuItem("档案下载");
        JMenuItem fileDelete = new JMenuItem("档案列表");
        menu2.add(fileUpload);
        menu2.add(fileDownload);
        menu2.add(fileDelete);
        JMenu menu4 = new JMenu("系统管理");

        JMenuItem userPassword = new JMenuItem("密码修改");
        JMenu menu3 = new JMenu(" 个人信息管理");
        menu3.add(userPassword);

        menuBar.add(menu1);
        menuBar.add(menu2);
        menuBar.add(menu3);
        frame.setJMenuBar(menuBar);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    private static CardLayout createSecondUi(JFrame fatherFrame){
        fatherFrame.setTitle("用户管理界面");
        JPanel mainPanel = new JPanel();
        CardLayout frame = new CardLayout();
        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.addItem("administrator");
        comboBox.addItem("operator");
        comboBox.addItem("browser");
        comboBox.setSelectedIndex(-1);
        JComboBox<String> comboBox2 = new JComboBox<>();
        comboBox2.addItem("administrator");
        comboBox2.addItem("operator");
        comboBox2.addItem("browser");
        comboBox2.setSelectedIndex(-1);
        mainPanel.setLayout(frame);
        JPanel panelAdd = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelAdd.add(new JLabel("用户名"), gbc);
        gbc.gridx = 1;
        panelAdd.add(new JTextField(20), gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelAdd.add(new JLabel("密码"), gbc);
        gbc.gridx = 1;
        panelAdd.add(new JTextField(20), gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelAdd.add(new JLabel("角色"), gbc);
        gbc.gridx = 1;
        //panelAdd.add(new JTextField(20), gbc);
        panelAdd.add(comboBox, gbc);
        JButton button = new JButton("确定");
        JButton button2 = new JButton("取消");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 30, 10, 10);
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        panelAdd.add(button, gbc);
        gbc.gridx = 1;
        panelAdd.add(button2, gbc);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int respose = JOptionPane.showConfirmDialog(fatherFrame, "是否确认添加用户？", "提示", JOptionPane.YES_NO_OPTION);

                if(respose == JOptionPane.YES_OPTION){

                    JOptionPane.showMessageDialog(fatherFrame, "添加成功！");
                }
            }
        });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fatherFrame.setVisible(false);
            }
        });
        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel panelDelete = new JPanel(new GridBagLayout());
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        panelDelete.add(new JLabel("用户名"),gbc);
        gbc.gridx = 1;
        panelDelete.add(new JTextField(20),gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(10, 30, 10, 10);
        JButton button3 = new JButton("确定");
        JButton button4 = new JButton("取消");
        panelDelete.add(button3,gbc);
        gbc.gridx = 1;
        panelDelete.add(button4,gbc);
        gbc.insets = new Insets(10, 10, 10, 10);

        JPanel panelModify = new JPanel(new GridBagLayout());
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;
        panelModify.add(new JLabel("用户名"),gbc);
        gbc.gridx = 1;
        panelModify.add(new JTextField(20),gbc);
        gbc.gridx = 0;
        gbc.gridy = 1;
        panelModify.add(new JLabel("密码"),gbc);
        gbc.gridx = 1;
        panelModify.add(new JTextField(20),gbc);
        gbc.gridx = 0;
        gbc.gridy = 2;
        panelModify.add(new JLabel("角色"),gbc);
        gbc.gridx = 1;
        panelModify.add(comboBox2,gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        panelModify.add(new JButton("确定"),gbc);

        mainPanel.add(panelAdd, "add");
        mainPanel.add(panelDelete, "delete");
        mainPanel.add(panelModify, "modify");

        JMenuBar buttonPanel = getButtonPanel(frame, mainPanel);

        fatherFrame.add(mainPanel,BorderLayout.CENTER);
        fatherFrame.add(buttonPanel,BorderLayout.NORTH);
        fatherFrame.setLocation(100,100);
        fatherFrame.setSize(400, 300);
        return frame;
    }

    private static JMenuBar getButtonPanel(CardLayout frame, JPanel mainPanel) {
        JMenuBar buttonPanel = new JMenuBar();
        JMenu addButton = new JMenu("新增用户");
        JMenu deleteButton = new JMenu("删除用户");
        JMenu modifyButton = new JMenu("修改用户");
        addButton.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                frame.show(mainPanel,"add");
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }

        });

        deleteButton.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                CardLayout c2 = (CardLayout) (mainPanel.getLayout());
                c2.show(mainPanel,"delete");
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }

        });
        modifyButton.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                frame.show(mainPanel,"modify");
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }


        });
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(modifyButton);
        return buttonPanel;
    }

    private static void createThirdUi(JFrame fatherFrame){

        fatherFrame.setTitle("文件管理界面");
        JPanel mainPanel = new JPanel();
        CardLayout frame = new CardLayout();

        mainPanel.setLayout(frame);
        JPanel panelUpload = new JPanel();
        JLabel label1 = new JLabel("档案号");
        JLabel label2 = new JLabel("档案描述");
        JLabel label3 = new JLabel("档案文件名");
        label1.setBounds(10, 10, 50, 20);
        label2.setBounds(10, 50, 50, 20);
        label3.setBounds(10, 90, 50, 20);
        JTextField textField1 = new JTextField(20);
        JTextField textField2 = new JTextField(20);
        JTextField textField3 = new JTextField(20);
        panelUpload.add(label1);

        panelUpload.add(new JTextField(20));

        panelUpload.add(new JLabel("密码"));

        panelUpload.add(new JTextField(20));

        panelUpload.add(new JLabel("角色"));


        JButton button = new JButton("确定");
        JButton button2 = new JButton("取消");

        panelUpload.add(button);

        panelUpload.add(button2);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int respose = JOptionPane.showConfirmDialog(fatherFrame, "是否确认添加用户？", "提示", JOptionPane.YES_NO_OPTION);

                if(respose == JOptionPane.YES_OPTION){

                    JOptionPane.showMessageDialog(fatherFrame, "添加成功！");
                }
            }
        });
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fatherFrame.setVisible(false);
            }
        });

        JPanel panelDownload = new JPanel(new GridBagLayout());

        panelDownload.add(new JLabel("用户名"));

        panelDownload.add(new JTextField(20));


        JButton button3 = new JButton("确定");
        JButton button4 = new JButton("取消");
        panelDownload.add(button3);

        panelDownload.add(button4);




        mainPanel.add(panelUpload, "add");
        mainPanel.add(panelDownload, "delete");


        JMenuBar buttonPanel = new JMenuBar();
        JMenu buttonUpload = new JMenu("文件上传");
        JMenu buttonDownload = new JMenu("文件下载");

        buttonUpload.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                frame.show(mainPanel,"add");
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }

        });

        buttonDownload.addMenuListener(new MenuListener() {
            @Override
            public void menuSelected(MenuEvent e) {
                frame.show(mainPanel,"delete");
            }

            @Override
            public void menuDeselected(MenuEvent e) {

            }

            @Override
            public void menuCanceled(MenuEvent e) {

            }

        });

        buttonPanel.add(buttonUpload);
        buttonPanel.add(buttonDownload);


        fatherFrame.add(mainPanel,BorderLayout.CENTER);
        fatherFrame.add(buttonPanel,BorderLayout.NORTH);
        fatherFrame.setLocation(100,100);
        fatherFrame.setSize(400, 300);

    }



}
