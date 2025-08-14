package gui;

import cs.*;
import tool.*;
import user.*;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * @author 53473
 */
public class UserFrame extends JFrame {

    private static final long SECOND = 2;
    /**
     * 多页面容器
     */
    private final JTabbedPane tabbedPane;

    /**
     * 增添用户页面及组件
     */
    private final JPanel addUserPanel;
    private final JTextField userNameText1;
    private final JPasswordField passWordText1;

    private final JComboBox<String> roleComboBox1;

    /**
     * 删除用户页面及组件
     */
    private final JPanel deleteUserPanel;
    private final JTable usersTable;

    /**
     * 修改用户页面及组件
     */
    private final JPanel updateUserPanel;
    private final JTextField userNameText2;
    private final JPasswordField passWordText2;

    private final JComboBox<String> roleComboBox2;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {

        try {
            UserFrame frame = new UserFrame(new Administrator("kate", "123", "User.Administrator"),0);
            frame.setVisible(true);
        } catch (Exception e) {
            System.out.println("用户界面启动失败!");
        }

    }



    /**
     * @param choice 页面选项 0 增添用户 1 删除用户 2 修改用户
     * @param user 管理员对象
     */
    public UserFrame( AbstractUser user, int choice) {
        // 传入用户及页面选项: 0 增添用户 1 删除用户 2 修改用户
        // 框架
        setResizable(false);
        setTitle("用户管理界面");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 587, 441);


        /*
          中间容器
         */
        JPanel userPanel = new JPanel();
        userPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(userPanel);
        userPanel.setLayout(null);

        // 多页面容器
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(14, 49, 553, 309);
        userPanel.add(tabbedPane);

        // 添加用户页面
        addUserPanel = new JPanel();
        // 增添选项卡
        tabbedPane.addTab("新增用户", null, addUserPanel, null);
        addUserPanel.setLayout(null);

        // 用户名标签
        JLabel userNameLabel1 = new JLabel("用户名");
        userNameLabel1.setFont(new Font("楷体", Font.PLAIN, 18));
        userNameLabel1.setBounds(114, 38, 61, 32);
        addUserPanel.add(userNameLabel1);

        // 密码标签
        JLabel passWordLabel1 = new JLabel("密码");
        passWordLabel1.setFont(new Font("楷体", Font.PLAIN, 18));
        passWordLabel1.setBounds(132, 93, 43, 32);
        addUserPanel.add(passWordLabel1);

        // 角色标签
        JLabel roleLabel1 = new JLabel("角色");
        roleLabel1.setFont(new Font("楷体", Font.PLAIN, 18));
        roleLabel1.setBounds(132, 150, 43, 32);
        addUserPanel.add(roleLabel1);

        // 用户名文本域
        userNameText1 = new JTextField();
        userNameText1.setBounds(197, 44, 181, 24);
        userNameText1.setColumns(10);
        addUserPanel.add(userNameText1);

        // 密码文本域
        passWordText1 = new JPasswordField();
        passWordText1.setBounds(197, 99, 181, 24);
        addUserPanel.add(passWordText1);

        // 角色选项栏
        roleComboBox1 = new JComboBox<>();
        roleComboBox1.setEditable(true);
        roleComboBox1.setModel(new DefaultComboBoxModel<>(new String[] {  "administrator", "browser", "operator" }));
        roleComboBox1.setSelectedIndex(-1);
        roleComboBox1.setBounds(197, 156, 181, 24);
        addUserPanel.add(roleComboBox1);

        // 增添按钮
        JButton confirmButton1 = new JButton("新增用户");
        // 增添用户事件
        confirmButton1.addActionListener(this::addUserActionPerformed);
        confirmButton1.setFont(new Font("楷体", Font.PLAIN, 18));
        confirmButton1.setBounds(132, 222, 113, 27);
        addUserPanel.add(confirmButton1);

        // 返回按钮
        JButton returnButton1 = new JButton("取消");
        // 返回事件
        returnButton1.addActionListener(this::returnActionPerformed);
        returnButton1.setFont(new Font("楷体", Font.PLAIN, 18));
        returnButton1.setBounds(329, 222, 113, 27);
        addUserPanel.add(returnButton1);

        // 删除用户页面
        deleteUserPanel = new JPanel();
        tabbedPane.addTab("删除用户", null, deleteUserPanel, null);
        deleteUserPanel.setLayout(null);

        // 删除按钮
        JButton confirmButton2 = new JButton("删除");
        confirmButton2.addActionListener(e -> {
            // 删除事件
            delUserActionPerformed(user, e);
        });
        confirmButton2.setBounds(132, 222, 113, 27);
        confirmButton2.setFont(new Font("楷体", Font.PLAIN, 18));
        deleteUserPanel.add(confirmButton2);

        // 返回按钮
        JButton returnButton2 = new JButton("取消");
        // 返回事件
        returnButton2.addActionListener(this::returnActionPerformed);
        returnButton2.setBounds(329, 222, 113, 27);
        returnButton2.setFont(new Font("楷体", Font.PLAIN, 18));
        deleteUserPanel.add(returnButton2);

        // 可下拉容器域
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(62, 37, 432, 159);
        deleteUserPanel.add(scrollPane);

        // 用户列表
        usersTable = new JTable();
        // 构造表格
        constructUserTable();
        // 加入可下拉区域
        scrollPane.setViewportView(usersTable);

        // 修改用户页面
        updateUserPanel = new JPanel();
        updateUserPanel.setLayout(null);
        tabbedPane.addTab("修改用户", null, updateUserPanel, null);

        // 用户名标签
        JLabel userNameLabel2 = new JLabel("用户名");
        userNameLabel2.setFont(new Font("楷体", Font.PLAIN, 18));
        userNameLabel2.setBounds(114, 38, 61, 32);
        updateUserPanel.add(userNameLabel2);

        // 密码标签
        JLabel passWordLabel2 = new JLabel("密码");
        passWordLabel2.setFont(new Font("楷体", Font.PLAIN, 18));
        passWordLabel2.setBounds(132, 93, 43, 32);
        updateUserPanel.add(passWordLabel2);

        // 角色标签
        JLabel roleLabel2 = new JLabel("角色");
        roleLabel2.setFont(new Font("楷体", Font.PLAIN, 18));
        roleLabel2.setBounds(132, 150, 43, 32);
        updateUserPanel.add(roleLabel2);

        // 用户名文本域
        userNameText2 = new JTextField();
        userNameText2.setColumns(10);
        userNameText2.setBounds(197, 44, 181, 24);
        updateUserPanel.add(userNameText2);

        // 密码文本域
        passWordText2 = new JPasswordField();
        passWordText2.setBounds(197, 99, 181, 24);
        updateUserPanel.add(passWordText2);

        // 角色选项栏
        roleComboBox2 = new JComboBox<>();
        roleComboBox2.setModel(new DefaultComboBoxModel<>(new String[] {  "administrator", "browser", "operator" }));
        roleComboBox2.setEditable(true);
        roleComboBox2.setSelectedIndex(-1);
        roleComboBox2.setBounds(197, 156, 181, 24);
        updateUserPanel.add(roleComboBox2);

        // 修改按钮
        JButton confirmButton3 = new JButton("修改");
        confirmButton3.addActionListener(e -> {
            // 修改用户事件
            updateUserActionPerformed(user, e);
        });
        confirmButton3.setFont(new Font("楷体", Font.PLAIN, 18));
        confirmButton3.setBounds(132, 222, 113, 27);
        updateUserPanel.add(confirmButton3);

        // 返回按钮
        JButton returnButton3 = new JButton("取消");
        // 返回事件
        returnButton3.addActionListener(this::returnActionPerformed);
        returnButton3.setFont(new Font("楷体", Font.PLAIN, 18));
        returnButton3.setBounds(329, 222, 113, 27);
        updateUserPanel.add(returnButton3);

        // 设置页面
        setPanel(choice);
    }


    private void constructUserTable() {
        // 表头数据
        String[] columnNames = { "用户名", "密码", "角色" };
        List<String[]> userList;
        // 获取数据库中的用户信息列表
        userList = DataProcessing.listUserFrame();
        // 将List转换为二维数组，以符合表格模型要求
        String[][] rowData = new String[userList.size()][3];
        for (int i = 0; i < userList.size(); i++) {
            rowData[i] = userList.get(i);
        }

        // 构造表格
        usersTable.setModel(new DefaultTableModel(rowData, columnNames) {
            final boolean[] columnEditable = new boolean[] { false, false, false };

            @Override
            public boolean isCellEditable(int row, int column) {
                return columnEditable[column];
            }
        });
    }

    /**
     * 增添
     */
    private void addUserActionPerformed(ActionEvent evt) {

        // 获取选项内容
        String username = this.userNameText1.getText();
        String password = new String(this.passWordText1.getPassword());
        String role = (String) this.roleComboBox1.getSelectedItem();

        if (LoginWindow.checkString(username)) {
            JOptionPane.showMessageDialog(null, "未输入用户名！");
            return;
        }
        if (LoginWindow.checkString(password)) {
            JOptionPane.showMessageDialog(null, "未输入密码！");
            return;
        }
        if (LoginWindow.checkString(role)) {
            JOptionPane.showMessageDialog(null, "未选择身份！");
            return;
        }

        try {
            AbstractUser user;
            switch (role) {
                case "administrator":
                    user = new Administrator(username, password, role);
                    break;
                case "browser":
                    user = new Browser(username, password, role);
                    break;
                case "operator":
                    user = new Operator(username, password, role);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "未知身份！");
                    return;
            }
            if (DataProcessing.insertUserInfo(user)) {
                constructUserTable(); // 更新表格数据
                JOptionPane.showMessageDialog(null, "添加成功！");
                Client.sendData("add_user");
                // 发送消息通知客户端
            } else {
                JOptionPane.showMessageDialog(null, "添加失败！用户名已存在！");
            }

        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("未找到数据库驱动！");
        } catch (SQLException e) {
            System.out.println("SQL操作异常！");
        }

    }

    /**
     *
     * @param user 管理员对象
     * @param evt 事件
     */
    private void delUserActionPerformed(AbstractUser user, ActionEvent evt) {

        // 获取所选行序号,若未选择其值为-1
        int selectedRow = usersTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "未选择用户！");
        } else {

            // 获取所选行的用户名
            String username = (String) usersTable.getValueAt(selectedRow, 0);
            // 若选择空行
            if (LoginWindow.checkString(username)) {
                return;
            }
            // 选择自身用户的情况
            if (LoginWindow.checkString(user.getName())) {
                JOptionPane.showMessageDialog(null, "不能删除自身用户！");
                return;
            }

            // 显示确认界面: 信息, 标题, 选项个数
            int value = JOptionPane.showConfirmDialog(null, "确定要删除用户吗？", "用户删除确认界面", JOptionPane.OK_CANCEL_OPTION);
            // Yes=0 No=1
            if (value == 0) {

                try {

                    if (DataProcessing.deleteUserByUsername(username)) {
                        constructUserTable(); // 更新表格数据
                        Client.sendData("del_user");
                        JOptionPane.showMessageDialog(null, "删除成功！");
                    } else {
                        JOptionPane.showMessageDialog(null, "删除失败！");
                    }

                } catch (ClassNotFoundException e) {
                    System.out.println("未找到数据库驱动！");
                }

            }
        }
    }

    /**
     *
     * @param user 管理员对象
     * @param evt 事件
     */
    private void updateUserActionPerformed(AbstractUser user, ActionEvent evt) {

        String username = this.userNameText2.getText();
        String password = new String(this.passWordText2.getPassword());
        String role = (String) this.roleComboBox2.getSelectedItem();

        if (LoginWindow.checkString(username)) {
            JOptionPane.showMessageDialog(null, "未输入用户名！");
            return;
        }
        if (LoginWindow.checkString(password)) {
            JOptionPane.showMessageDialog(null, "未输入密码！");
            return;
        }
        if (LoginWindow.checkString(role)) {
            JOptionPane.showMessageDialog(null, "未选择身份！");
            return;
        }

        try {

            if (DataProcessing.searchUserFromDataBase(username) == null) {
                JOptionPane.showMessageDialog(null, "不存在该用户！");
            } else {

                // 显示确认界面：信息，标题，选项个数
                int value = JOptionPane.showConfirmDialog(null, "确定要修改信息吗？", "信息修改确认界面", JOptionPane.OK_CANCEL_OPTION);

                // Yes=0 No=1
                if (value == 0) {
                    if (DataProcessing.updateUserFromDatabase(username, password, role)) {
                        constructUserTable(); // 更新表格数据
                        Client.sendData("update_user");
                        JOptionPane.showMessageDialog(null, "修改成功！");
                    } else {
                        JOptionPane.showMessageDialog(null, "修改失败！");
                    }
                }
            }

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("未找到数据库驱动！");
        }
    }

    /**
     * 设置页面
     */
    private void setPanel(int value) {
        if (value == 0) {
            tabbedPane.setSelectedComponent(addUserPanel);
        } else if (value == 1) {
            tabbedPane.setSelectedComponent(deleteUserPanel);
        } else if (value == SECOND) {
            tabbedPane.setSelectedComponent(updateUserPanel);
        }
    }

    /**
     * 返回
     */
    private void returnActionPerformed(ActionEvent evt) {
        this.dispose();
    }

}

