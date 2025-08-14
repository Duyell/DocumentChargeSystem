package gui;

import cs.*;
import tool.*;
import user.*;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;



/**
 * @author 53473
 */
public class UserInfoFrame extends JFrame {

    private final JPasswordField oldPassWordText;
    private final JPasswordField newPassWordText;
    private final JPasswordField confirmPassWordText;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {

        try {
            UserInfoFrame frame = new UserInfoFrame(new Administrator("kate", "123", "User.Administrator"));
            frame.setVisible(true);
        } catch (Exception e) {
            System.out.println("用户信息面板初始化失败！");
        }


    }

    /**
     * Create the frame.
     */
    public UserInfoFrame(AbstractUser user) {
        // 传入用户参数
        // 框架
        setResizable(false);
        setTitle("个人信息管理");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 502, 384);

        // 中间容器
        JPanel contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // 用户名标签
        JLabel userNameLabel = new JLabel("用户名:");
        userNameLabel.setFont(new Font("楷体", Font.PLAIN, 18));
        userNameLabel.setBounds(100, 51, 72, 30);
        contentPane.add(userNameLabel);

        // 旧密码标签
        JLabel oldPassWordLabel = new JLabel("原密码:");
        oldPassWordLabel.setFont(new Font("楷体", Font.PLAIN, 18));
        oldPassWordLabel.setBounds(100, 93, 72, 30);
        contentPane.add(oldPassWordLabel);

        // 新密码标签
        JLabel newPassWordLabel = new JLabel("新密码:");
        newPassWordLabel.setFont(new Font("楷体", Font.PLAIN, 18));
        newPassWordLabel.setBounds(100, 135, 72, 30);
        contentPane.add(newPassWordLabel);

        // 确认密码标签
        JLabel confirmPassWordLabel = new JLabel("确认新密码:");
        confirmPassWordLabel.setFont(new Font("楷体", Font.PLAIN, 18));
        confirmPassWordLabel.setBounds(63, 178, 109, 30);
        contentPane.add(confirmPassWordLabel);

        // 角色标签
        JLabel roleLabel = new JLabel("角色:");
        roleLabel.setFont(new Font("楷体", Font.PLAIN, 18));
        roleLabel.setBounds(118, 221, 57, 30);
        contentPane.add(roleLabel);

        // 用户名文本域
        JTextField userNameText = new JTextField();
        // 自动设置文本为用户名
        userNameText.setText(user.getName());
        userNameText.setEditable(false);
        userNameText.setBounds(186, 56, 154, 24);
        contentPane.add(userNameText);
        userNameText.setColumns(10);

        // 旧密码文本域
        oldPassWordText = new JPasswordField();
        oldPassWordText.setBounds(186, 98, 154, 24);
        contentPane.add(oldPassWordText);

        // 新密码文本域
        newPassWordText = new JPasswordField();
        newPassWordText.setBounds(186, 140, 154, 24);
        contentPane.add(newPassWordText);

        // 确认密码文本域
        confirmPassWordText = new JPasswordField();
        confirmPassWordText.setBounds(186, 183, 154, 24);
        contentPane.add(confirmPassWordText);

        // 角色文本域
        JTextField roleText = new JTextField();
        // 自动设置用户身份
        roleText.setText(user.getRole());
        roleText.setEditable(false);
        roleText.setColumns(10);
        roleText.setBounds(186, 226, 154, 24);
        contentPane.add(roleText);

        // 确认按钮
        JButton confirmButton = new JButton("确认");
        confirmButton.addActionListener(e -> {
            // 修改密码事件
            changeSelfInfoActionPerformed(user, e);
        });
        confirmButton.setFont(new Font("楷体", Font.PLAIN, 18));
        confirmButton.setBounds(118, 288, 113, 27);
        contentPane.add(confirmButton);

        // 返回按钮
        JButton returnButton = new JButton("返回");
        // 返回事件
        returnButton.addActionListener(this::returnActionPerformed);
        returnButton.setFont(new Font("楷体", Font.PLAIN, 18));
        returnButton.setBounds(278, 288, 113, 27);
        contentPane.add(returnButton);
    }

    /**
     * 修改密码
     */
    private void changeSelfInfoActionPerformed(AbstractUser user, ActionEvent evt) {

        String oldPassWord = new String(oldPassWordText.getPassword());
        String newPassWord = new String(newPassWordText.getPassword());
        String confirmPassWord = new String(confirmPassWordText.getPassword());

        // 检查是否为空
        if (LoginWindow.checkString(oldPassWord)) {
            JOptionPane.showMessageDialog(null, "未输入旧密码！");
            return;
        }
        if (LoginWindow.checkString(newPassWord)) {
            JOptionPane.showMessageDialog(null, "未输入新密码！");
            return;
        }
        if (LoginWindow.checkString(confirmPassWord)) {
            JOptionPane.showMessageDialog(null, "请输入确认密码！");
            return;
        }

        // 密码匹配
        try {

            if (DataProcessing.searchUserFromDataBase(user.getName(), oldPassWord) == null) {
                JOptionPane.showMessageDialog(null, "用户名与原密码不匹配！");
                return;
            }
            if (!newPassWord.equals(confirmPassWord)) {
                JOptionPane.showMessageDialog(null, "两次输入的新密码不相同！");
                return;
            }

            // 修改密码
            if (user.changeSelfInfo(newPassWord)) {

                // 清空
                this.oldPassWordText.setText("");
                this.newPassWordText.setText("");
                this.confirmPassWordText.setText("");
                Client.sendData("change_self_info");
                JOptionPane.showMessageDialog(null, "修改成功!");

            } else {
                JOptionPane.showMessageDialog(null, "修改失败!");
            }

        } catch (HeadlessException | SQLException | IOException e) {
            JOptionPane.showMessageDialog(null, e.getLocalizedMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("数据库驱动加载失败！");
        }

    }

    /**
     * 返回
     */
    private void returnActionPerformed(ActionEvent evt) {
        this.dispose();
    }
}


