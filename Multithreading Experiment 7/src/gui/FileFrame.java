package gui;

import cs.*;
import tool.*;
import user.*;

import java.io.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 * @author 53473
 */
public class FileFrame extends JFrame {


    private static final String OPERA = "operator";
    /**
     * 多页面容器
     */
    private final JTabbedPane tabbedPane;

    /**
     * 上传文件页面及组件
     */
    private final JPanel uploadPanel;
    private final JTextField fileIdText;
    private final JTextArea fileDescriptionText;
    private final JTextField filePathText;
    private final JButton uploadButton;
    private final JButton openFileButton;

    /**
     * 下载文件页面及组件
     */
    private final JPanel downloadPanel;
    private final JTable filesTable;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            FileFrame frame = new FileFrame(new Administrator("jack", "123", "operator"), 0);
            frame.setVisible(true);
        } catch (Exception e) {
            System.out.println("文件界面初始化失败");
        }
    }

    /**
     * Create the frame.
     */
    public FileFrame(AbstractUser user, int choice) {
        // 传入用户及页面选项: 0上传文件 1下载文件
        // 框架
        setTitle("文件管理界面");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 580);

        // 中间容器
        // 中间容器
        JPanel filePanel = new JPanel();
        filePanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(filePanel);
        filePanel.setLayout(null);

        // 多页面容器
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(38, 35, 713, 469);
        filePanel.add(tabbedPane);

        // 上传页面
        uploadPanel = new JPanel();
        tabbedPane.addTab("文件上传", null, uploadPanel, null);
        uploadPanel.setLayout(null);

        // 档案号标签
        JLabel fileIdLabel = new JLabel("档案号");
        fileIdLabel.setFont(new Font("楷体", Font.PLAIN, 20));
        fileIdLabel.setBounds(125, 33, 60, 36);
        uploadPanel.add(fileIdLabel);

        // 文件描述标签
        JLabel fileDescriptionLabel = new JLabel("档案描述");
        fileDescriptionLabel.setFont(new Font("楷体", Font.PLAIN, 20));
        fileDescriptionLabel.setBounds(105, 90, 80, 36);
        uploadPanel.add(fileDescriptionLabel);

        // 文件名标签
        JLabel fileNameLabel = new JLabel("档案文件名");
        fileNameLabel.setFont(new Font("楷体", Font.PLAIN, 20));
        fileNameLabel.setBounds(85, 314, 100, 36);
        uploadPanel.add(fileNameLabel);

        // 档案号文本域
        fileIdText = new JTextField();
        fileIdText.setBounds(215, 40, 272, 27);
        uploadPanel.add(fileIdText);
        fileIdText.setColumns(10);

        // 文件描述文本域
        fileDescriptionText = new JTextArea();
        fileDescriptionText.setBounds(215, 96, 272, 199);
        uploadPanel.add(fileDescriptionText);
        fileDescriptionText.setColumns(10);

        // 文件名文本域
        filePathText = new JTextField();
        filePathText.setColumns(10);
        filePathText.setBounds(215, 321, 272, 27);
        uploadPanel.add(filePathText);

        // 上传按钮
        uploadButton = new JButton("上传");
        uploadButton.addActionListener(e -> {
            // 上传文件事件

            try {
                uploadActionPerformed(user);
            } catch (IOException ex) {
                System.out.println("用户身份转换失败");
            } catch (SQLException ex) {
                System.out.println("文件上传失败");
            } catch (ClassNotFoundException ex) {
                System.out.println("数据库驱动加载失败");
            }
        });
        uploadButton.setBounds(215, 380, 95, 27);
        uploadButton.setFont(new Font("楷体", Font.PLAIN, 20));
        uploadPanel.add(uploadButton);

        // 返回按钮
        JButton returnButton1 = new JButton("返回");
        returnButton1.setBounds(395, 380, 95, 27);
        // 返回事件
        returnButton1.addActionListener(this::returnActionPerformed);

        // 打开按钮
        openFileButton = new JButton("打开");
        // 打开文件事件
        openFileButton.addActionListener(this::openFileActionPerformed);
        openFileButton.setFont(new Font("楷体", Font.PLAIN, 18));
        openFileButton.setBounds(532, 320, 95, 27);
        uploadPanel.add(openFileButton);
        returnButton1.setFont(new Font("楷体", Font.PLAIN, 20));
        uploadPanel.add(returnButton1);

        // 下载页面
        downloadPanel = new JPanel();
        tabbedPane.addTab("文件下载", null, downloadPanel, null);
        tabbedPane.setEnabledAt(1, true);
        downloadPanel.setLayout(null);

        // 下载按钮
        JButton downloadButton = getDownloadButton(user);
        downloadPanel.add(downloadButton);

        // 返回按钮
        JButton returnButton2 = new JButton("返回");
        // 返回事件
        returnButton2.addActionListener(this::returnActionPerformed);
        returnButton2.setFont(new Font("楷体", Font.PLAIN, 20));
        returnButton2.setBounds(395, 380, 95, 27);
        downloadPanel.add(returnButton2);

        // 可下拉容器
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(35, 32, 637, 322);
        downloadPanel.add(scrollPane);

        // 下载文件列表
        filesTable = new JTable();
        // 构造表格
        constructFileTable();
        // 加入可下拉区域
        scrollPane.setViewportView(filesTable);

        // 设置权限及页面
        setPane(user, choice);
    }

    private JButton getDownloadButton(AbstractUser user) {
        JButton downloadButton = new JButton("下载");
        downloadButton.addActionListener(e -> {
            // 下载文件事件
            try {
                downloadActionPerformed(user);
            } catch (SQLException | IOException ex) {
                System.out.println("文件下载失败");
            } catch (ClassNotFoundException ex) {
                System.out.println("数据库驱动加载失败");
            }
        });
        downloadButton.setFont(new Font("楷体", Font.PLAIN, 20));
        downloadButton.setBounds(215, 380, 95, 27);
        return downloadButton;
    }


    private void constructFileTable() {
        // 表头数据
        String[] columnNames = { "id", "创建者", "时间","描述","文件名" };
        List<String[]> docList;
        // 获取数据库中的用户信息列表
        docList = DataProcessing.listDocFrame();
        // 将List转换为二维数组，以符合表格模型要求
        String[][] rowData = new String[docList.size()][5];
        for (int i = 0; i < docList.size(); i++) {
            rowData[i] = docList.get(i);
        }

        // 构造表格
        filesTable.setModel(new DefaultTableModel(rowData, columnNames) {
            final boolean[] columnEditable = new boolean[] { false, false, false,false, false };

            @Override
            public boolean isCellEditable(int row, int column) {
                return columnEditable[column];
            }
        });
    }

    /**
     * 打开文件
     */
    private void openFileActionPerformed(ActionEvent evt) {

        // 弹出文件选择框
        FileDialog openFileDialog = new FileDialog(this, "选择上传文件");
        openFileDialog.setVisible(true);

        // 获取文件路径
        String filepath = openFileDialog.getDirectory() + openFileDialog.getFile();
        filePathText.setText(filepath);

    }

    /**
     * 上传文件
     */
    private void uploadActionPerformed(AbstractUser user) throws IOException, SQLException, ClassNotFoundException {

        String filePath = filePathText.getText();
        File file = new File(filePath);
        String fileId = fileIdText.getText();
        String fileDescription = fileDescriptionText.getText();

        if (!file.exists()) {
            JOptionPane.showMessageDialog(null,"源文件不存在!");
            return;
        }
        if(DataProcessing.searchDocumentById(fileId)!=null){
            JOptionPane.showMessageDialog(null,"档案号已存在!");
            return;
        }
        if (LoginWindow.checkString(filePath)) {
            JOptionPane.showMessageDialog(null, "未选择文件！");
            return;
        }
        if (LoginWindow.checkString(fileId)) {
            JOptionPane.showMessageDialog(null, "未输入档案号！");
            return;
        }
        if (LoginWindow.checkString(fileDescription)) {
            JOptionPane.showMessageDialog(null, "未输入文件描述！");
            return;
        }
        String fileName = filePath.substring(filePath.lastIndexOf("\\") + 1);
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        Document doc = new Document(fileId, user.getName(),timestamp, fileDescription, fileName);
        Client.sendMessage("file_name:" +fileName+" "+"uploading..."+"\n");
        if (user.uploadFileExtra(doc,filePath,file)) {
            constructFileTable(); // 更新表格数据
            Client.sendMessage("file_name:" +fileName+"\n"+"uploaded..."+"\nsuccessful!");
            JOptionPane.showMessageDialog(null, "上传成功！");

        } else {
            JOptionPane.showMessageDialog(null, "上传失败！");
        }

    }

    /**
     * 下载文件
     */
    private void downloadActionPerformed(AbstractUser user) throws SQLException, IOException, ClassNotFoundException {

        // 获取所选行序号, 若未选择其值为-1
        int selectedRow = filesTable.getSelectedRow();

        if (selectedRow == -1) {
            // 未选择文件
            JOptionPane.showMessageDialog(null, "未选择文件！");
        } else {

            // 获取档案号
            String fileId = (String) filesTable.getValueAt(selectedRow, 0);
            // 若选择空行
            if (LoginWindow.checkString(fileId)) {
                return;
            }

            // 显示确认界面: 信息, 标题, 选项个数
            int value = JOptionPane.showConfirmDialog(null, "确定要下载文件吗？", "文件下载确认界面", JOptionPane.OK_CANCEL_OPTION);
            // Yes=0 No=1
            if (value == 0) {

                if (user.downloadFile(fileId)) {
                    Client.sendMessage("download_file"+ "\n" +"file_id:" +fileId+"\n"+"downloading..."+"\nsuccessful!");
                    JOptionPane.showMessageDialog(null, "下载成功！");
                } else {
                    JOptionPane.showMessageDialog(null, "下载失败！");
                }

            }
        }
    }

    /**
     * 设置页面
     */
    private void setPane(AbstractUser user, int choice) {

        if (!user.getRole().equalsIgnoreCase(OPERA)) {
            fileIdText.setEditable(false);
            fileDescriptionText.setEditable(false);
            filePathText.setEditable(false);
            uploadButton.setEnabled(false);
            openFileButton.setEnabled(false);
        }

        if (choice == 0) {
            tabbedPane.setSelectedComponent(uploadPanel);
        } else if (choice == 1) {
            tabbedPane.setSelectedComponent(downloadPanel);
        }

    }

    /**
     * 返回
     */
    private void returnActionPerformed(ActionEvent evt) {
        this.dispose();
    }
}

