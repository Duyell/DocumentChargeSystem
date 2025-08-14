package gui;

import user.*;
import cs.*;
import tool.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * @author 53473
 */
public class LoginWindow extends JFrame {
    private final JTextField textField;
    private final JPasswordField passwordField;

    public static void main(String[] args) {
        try {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.setVisible(true);
        } catch (Exception e) {
            System.out.println("界面初始化失败！");
        }
    }

    public LoginWindow() {
        setTitle("系统登录");
        setResizable(false);
        setLocation(400,240);
        setSize(400, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(panel);

        JLabel userNameLabel = new JLabel();
        userNameLabel.setText("用户名");
        userNameLabel.setBounds(100, 30, 50, 20);

        JLabel passwordLabel = new JLabel();
        passwordLabel.setText("密码");
        passwordLabel.setBounds(105, 70, 45, 20);

        textField = new JTextField();
        textField.setBounds(150, 30, 100, 20);
        textField.setText("");

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 70, 100, 20);
        passwordField.setText("");

        JButton buttonLogin = new JButton();
        buttonLogin.setText("登录");
        buttonLogin.setBounds(100, 140, 60, 30);
        buttonLogin.addActionListener(this::loginWindowActionPerformed);

        JButton buttonCancel = new JButton();
        buttonCancel.setText("退出");
        buttonCancel.setBounds(200, 140, 60,  30);
        buttonCancel.addActionListener(e -> System.exit(0));


        textField.addActionListener(e -> {
            String text = textField.getText();
            System.out.println(text);
        });

        passwordField.addActionListener(e -> {
            String password = new String(passwordField.getPassword());
            System.out.println(password);
        });



        panel.setLayout(null);
        panel.add(userNameLabel);
        panel.add(passwordLabel);
        panel.add(textField);
        panel.add(passwordField);
        panel.add(buttonLogin);
        panel.add(buttonCancel);

    }

    private synchronized void loginWindowActionPerformed(ActionEvent e) {

        String username = this.textField.getText();
        String password = new String(this.passwordField.getPassword());
        if (checkString(username)) {
            JOptionPane.showMessageDialog(null, "未输入用户名！");
            return;
        }
        if (checkString(password)) {
            JOptionPane.showMessageDialog(null, "未输入密码！");
            return;
        }

        try {

            if (DataProcessing.searchUserFromDataBase(username, password) == null) {
                JOptionPane.showMessageDialog(null, "用户名或密码错误，请重新输入！");
            } else {

                Client.connectToServer();
                Client.getStreams();
                Client.sendMessage("login:" +username);
                Client.receiveMessage();

                // 导入用户
                AbstractUser user = DataProcessing.searchUserFromDataBase(username, password);
                // 令当前界面消失
                this.dispose();
                // 跳转至主界面,新建对象并传入用户参数
                MainFrame mainframe = null;
                if (user != null) {
                    mainframe = new MainFrame(user);
                }
                if (mainframe != null) {
                    mainframe.setVisible(true);
                }
            }

        } catch (HeadlessException | SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getLocalizedMessage());
        } catch(NullPointerException ex){
            System.out.println("主界面生成失败");
        } catch (ClassNotFoundException ex) {
            System.out.println("数据库连接失败");
        } catch (IOException ex) {
            System.out.println("网络连接失败");
        }

    }

    public static boolean checkString(String str){
        return str == null || str.trim().isEmpty();
    }

}
