////package cs;
////
////import java.io.*;
////import java.net.*;
////import java.util.ArrayList;
////
/////**
//// * @author 53473
//// */
////public class Server extends Thread { // 将Server继承于Thread类，实现多线程
////
////    // 网络字节输出流(输出至不同用户)
////
////    private static ArrayList<ObjectOutputStream> outputToClients;
////    // 网络字节输入流
////
////    private ObjectInputStream input;
////
////    // 服务器的ServerSocket对象
////    private static ServerSocket server;
////    // 接收连接用户的Socket对象connection
////    private Socket connection;
////
////    // 线程编号
////    private static int counter = 0;
////    // 线程名称
////    private String name;
////
////    // 构造方法
////    public Server(Socket connection, String name) {
////        this.connection = connection;
////        this.name = name;
////        try {
////            // 构建input流
////            input = new ObjectInputStream(connection.getInputStream());
////        } catch (IOException e) {
////            e.printStackTrace();
////        }
////    }
////
////
////    // 运行态方法
////    @Override
////    public void run() {
////        try {
////            // 接收用户的信息
////            String messageFromClient;
////
////            // 构建output流
////            ObjectOutputStream output = new ObjectOutputStream(connection.getOutputStream());
////            outputToClients.add(output);
////            System.out.println("IO构造完成\n");
////
////            do {
////                // 读取用户信息
////                messageFromClient = (String) input.readObject();
////                System.out.println(this.name + ":" + messageFromClient);
////
////                // 回传消息
////                output.writeObject(messageFromClient);
////                output.flush();
////
////            } while (!"登出".equals(messageFromClient));
////
////            // 只要未登出反复循环监听
////
////            // 回传登出消息
////            output.writeObject(messageFromClient);
////            output.flush();
////
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
////
////    public static void main(String[] args) {
////
////        try {
////            // 创建服务器对象
////            server = new ServerSocket(12345);
////            outputToClients = new ArrayList<ObjectOutputStream>();
////
////            // 反复循环实现不断接收用户的效果
////            while (true) {
////                // 反复等待
////                Socket connection = server.accept();
////                System.out.println("\n等待连接...\n");
////                // 编号增加
////                counter++;
////                System.out.println("Thread " + counter + ":已连接" + connection.getInetAddress().getHostName());
////                // 新增线程
////                Thread t = new Server(connection, "Thread " + counter);
////                // 使线程进入就绪态，一旦有CPU资源，将直接进入run()方法
////                t.start();
////            }
////
////        } catch (Exception e) {
////            e.printStackTrace();
////        }
////    }
////}
//
//package cs;
//import java.io.BufferedReader;
//import  java.io.BufferedWriter;
//import  java.io.IOException;
//import  java.io.InputStream;
//import  java.io.InputStreamReader;
//import  java.io.OutputStream;
//import  java.io.OutputStreamWriter;
//import  java.io.*;
//import  java.net.ServerSocket;
//import  java.net.Socket;
//import  java.util.ArrayList;
//import  javax.swing.JLabel;
//import  javax.swing.JOptionPane;
//import  javax.swing.JTextField;
///**
// * @author 53473
// */
//public  class  Server extends  Thread {
//    private  static  ArrayList<BufferedWriter> clients;
//    private  String nome;
//    private  Socket con;
//    private  InputStream in;
//    private  BufferedReader bfr;
//
//    public  Server(Socket con){
//        this .con = con;
//        try  {
//            in = con.getInputStream();
//            bfr = new  BufferedReader(new  InputStreamReader(in));
//
//        } catch  (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @Override
//    public  void  run(){
//        try {
//            String msg;
//            OutputStream ou = this .con.getOutputStream();
//            BufferedWriter bfw = new  BufferedWriter(
//                    new  OutputStreamWriter(ou));
//            clients.add(bfw);
//            nome = msg = bfr.readLine();
//
//            while (!"Logout".equalsIgnoreCase(msg) && msg != null){
//                msg = bfr.readLine();
//                sendToAll(bfw, msg);
//                System.out.println(msg);
//            }
//        }catch  (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public  void  sendToAll(BufferedWriter bwOutput, String msg) throws  IOException{
//        BufferedWriter bwS;
//        for (BufferedWriter bw : clients){
//            bwS = bw;
//            boolean isSelf = bwOutput == bwS;
//            if (!(isSelf)){
//                bw.write(nome + " -> " + msg+"\r\n");
//                bw.flush();
//            }
//        }
//    }
//
//    public  static  void  main(String []args) {
//        try {
//            JLabel lblMessage = new  JLabel("Server Port:");
//            JTextField txtPort = new  JTextField("12345");
//            Object[] texts = {
//                    lblMessage, txtPort
//            };
//            JOptionPane.showMessageDialog(null, texts);
//            try (ServerSocket server = new ServerSocket(Integer.parseInt(txtPort.getText()))) {
//                clients = new ArrayList<>();
//                JOptionPane.showMessageDialog(null, "Active Server at Port: " +
//                        txtPort.getText());
//
//                while (true) {
//                    System.out.println("Waiting for connection...");
//                    Socket con = server.accept();
//                    System.out.println("Client connected...");
//
//                    Thread t = new Server(con);
//                    t.start();
//                }
//            }
//        }catch  (Exception e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//    }
//}