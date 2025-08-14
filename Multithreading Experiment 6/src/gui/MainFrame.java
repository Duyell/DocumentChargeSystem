package gui;

import cs.*;
import user.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * @author 53473
 */
public class MainFrame extends JFrame {

    public static String ADMIN = "administrator";
    public static String BRO = "browser";
    public static String OPERA = "operator";
    private final JButton addUserButton;
    private final JButton deleteUserButton;
    private final JButton updateUserButton;
    private final JButton uploadFileButton;
    private final JButton downloadFileButton;
    private final JButton changeSelfInfoButton;
    private final JButton exitButton;

    public MainFrame(AbstractUser user) {
        // 传入角色参数
        // 框架
        //设置窗口大小不可调整
        setResizable(false);
        // 根据角色设置标题
        setTitleRoleFrame(user.getRole());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1171, 699);

        // 中间容器
        JPanel mainPanel = new JPanel();
        mainPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(mainPanel);
        mainPanel.setLayout(null);

        // 菜单栏
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBounds(0, 0, 1165, 33);
        mainPanel.add(menuBar);

        // 用户管理下拉菜单
        JMenu userManagerMenu = new JMenu("用户管理");
        userManagerMenu.setFont(new Font("楷体", Font.PLAIN, 18));
        menuBar.add(userManagerMenu);

        // 增添用户按钮
        addUserButton = new JButton("增加用户");
        addUserButton.addActionListener(e -> {
            // 增添用户事件
            addUserActionPerformed(user, e);
        });
        addUserButton.setFont(new Font("楷体", Font.PLAIN, 16));
        userManagerMenu.add(addUserButton);

        // 删除用户按钮
        deleteUserButton = new JButton("删除用户");
        deleteUserButton.addActionListener(e -> {
            // 删除用户事件
            delUserActionPerformed(user, e);
        });
        deleteUserButton.setFont(new Font("楷体", Font.PLAIN, 16));
        userManagerMenu.add(deleteUserButton);

        // 修改用户按钮
        updateUserButton = new JButton("修改用户");
        updateUserButton.addActionListener(e -> {
            // 修改用户事件
            updateUserActionPerformed(user, e);
        });
        updateUserButton.setFont(new Font("楷体", Font.PLAIN, 16));
        userManagerMenu.add(updateUserButton);

        // 档案管理下拉菜单
        JMenu fileManagerMenu = new JMenu("档案管理");
        fileManagerMenu.setFont(new Font("楷体", Font.PLAIN, 18));
        menuBar.add(fileManagerMenu);

        // 上传文件按钮
        uploadFileButton = new JButton("文件上传");
        uploadFileButton.addActionListener(e -> {
            // 上传文件事件
            uploadFileActionPerformed(user, e);
        });
        uploadFileButton.setFont(new Font("楷体", Font.PLAIN, 16));
        fileManagerMenu.add(uploadFileButton);

        // 下载文件按钮
        downloadFileButton = new JButton("文件下载");
        downloadFileButton.addActionListener(e -> {
            // 下载文件事件
            downloadFileActionPerformed(user, e);
        });
        downloadFileButton.setFont(new Font("楷体", Font.PLAIN, 16));
        fileManagerMenu.add(downloadFileButton);

        // 个人信息管理下拉菜单
        JMenu selfInfoMenu = new JMenu("个人信息管理");
        selfInfoMenu.setFont(new Font("楷体", Font.PLAIN, 18));
        menuBar.add(selfInfoMenu);

        // 修改密码按钮
        changeSelfInfoButton = new JButton("修改密码");
        changeSelfInfoButton.addActionListener(e -> {
            // 修改密码事件
            changeSelfActionPerformed(user, e);
        });
        changeSelfInfoButton.setFont(new Font("楷体", Font.PLAIN, 16));
        selfInfoMenu.add(changeSelfInfoButton);

        // 返回下拉菜单
        JMenu othersMenu = new JMenu("返回");
        othersMenu.setFont(new Font("楷体", Font.PLAIN, 18));
        menuBar.add(othersMenu);

        // 返回按钮
        exitButton = new JButton("返回");
        // 返回事件
        exitButton.addActionListener(this::returnActionPerformed);
        exitButton.setFont(new Font("楷体", Font.PLAIN, 16));
        othersMenu.add(exitButton);

        // 设置各按钮权限
        setRights(user.getRole());
    }

    /**
     * 增添用户
     */
    private void addUserActionPerformed(AbstractUser user, ActionEvent evt) {
        // 选项编号 0
        UserFrame userframe = new UserFrame( user, 0);
        userframe.setVisible(true);

    }

    /**
     * 删除用户
     */
    private void delUserActionPerformed(AbstractUser user, ActionEvent evt) {
        // 选项编号 1
        UserFrame userframe = new UserFrame(user, 1);
        userframe.setVisible(true);

    }

    /**
     * 修改用户
     */
    private void updateUserActionPerformed(AbstractUser user, ActionEvent evt) {
        // 选项编号 2
        UserFrame userframe = new UserFrame(user, 2);
        userframe.setVisible(true);

    }

    /**
     * 上传文件
     */
    private void uploadFileActionPerformed(AbstractUser user, ActionEvent evt) {
        // 选项编号0
        FileFrame fileframe = new FileFrame(user, 0);
        fileframe.setVisible(true);

    }

    /**
     * 下载文件
     */
    private void downloadFileActionPerformed(AbstractUser user, ActionEvent evt) {
        // 选项编号1
        FileFrame fileframe = new FileFrame(user, 1);
        fileframe.setVisible(true);

    }

    /**
     * 修改密码
     */
    private void changeSelfActionPerformed(AbstractUser user, ActionEvent evt) {
        UserInfoFrame userInfoFrame = new UserInfoFrame(user);
        userInfoFrame.setVisible(true);

    }


    public void setTitleRoleFrame(String role) {
        if (role.equalsIgnoreCase(ADMIN)) {
            setTitle("档案管理员界面");
        } else if (role.equalsIgnoreCase(BRO)) {
            setTitle("档案浏览员界面");
        } else if (role.equalsIgnoreCase(OPERA)) {
            setTitle("档案录入员界面");
        }
    }

    /**
     * 设置用户权限
     */
    private void setRights(String role) {

        if (role.equalsIgnoreCase(ADMIN)) {

            addUserButton.setEnabled(true);
            deleteUserButton.setEnabled(true);
            updateUserButton.setEnabled(true);
            downloadFileButton.setEnabled(true);
            uploadFileButton.setEnabled(false);
            changeSelfInfoButton.setEnabled(true);
            exitButton.setEnabled(true);

        } else if (role.equalsIgnoreCase(BRO)) {

            addUserButton.setEnabled(false);
            deleteUserButton.setEnabled(false);
            updateUserButton.setEnabled(false);
            downloadFileButton.setEnabled(true);
            uploadFileButton.setEnabled(false);
            changeSelfInfoButton.setEnabled(true);
            exitButton.setEnabled(true);

        } else if (role.equalsIgnoreCase(OPERA)) {

            addUserButton.setEnabled(false);
            deleteUserButton.setEnabled(false);
            updateUserButton.setEnabled(false);
            downloadFileButton.setEnabled(true);
            uploadFileButton.setEnabled(true);
            changeSelfInfoButton.setEnabled(true);
            exitButton.setEnabled(true);
        }
    }

    /**
     * 退出
     */
    private void returnActionPerformed(ActionEvent evt) {
        //Tool.DataProcessing.disconnectFromDataBase();
        try{
            Client.sendData("return");
            Client.closeConnection();
        } finally {
            this.dispose();
            LoginWindow loginFrame = new LoginWindow();
            loginFrame.setVisible(true);
        }

    }

}
