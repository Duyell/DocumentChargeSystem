//package cs;
//
//import java.io.*;
//import  java.net.*;
//
///**
// * @author 53473
// */
//public  class  SocketServer extends  ServerSocket {
//    private  static  final  int  SERVER_PORT =12345;
//
//    public  SocketServer() throws  IOException {
//        super (SERVER_PORT);
//
//        try  {
//            while  (true ) {
//                Socket socket = accept();
//                new CreateServerThread(socket);
//                //当有请求时，启一个线程处理
//            }
//        }catch  (IOException ignored) {
//            //忽略异常
//        }finally  {
//            close();
//        }
//    }
//
//    //线程类
//
//    static class  CreateServerThread extends  Thread {
//        private  Socket client;
//        private  BufferedReader bufferedReader;
//        private  PrintWriter printWriter;
//
//        public  CreateServerThread(Socket s) throws  IOException {
//            client = s;
//
//            bufferedReader =new  BufferedReader(new  InputStreamReader(client.getInputStream()));
//
//            printWriter =new  PrintWriter(client.getOutputStream(),true );
//            System.out.println("C_S.Client(" + getName() +") come in...");
//            printWriter.write("Welcome to server, C_S.Client(" + getName() +")!\n");
//            printWriter.flush();
//            start();
//        }
//
//        @Override
//        public  void  run() {
//            try  {
//                String line = bufferedReader.readLine();
//                System.out.println("程序正在运行中~~");
//                while  (!"bye".equals(line)) {
//                    printWriter.println("continue, C_S.Client(" + getName() +")!");
//                    line = bufferedReader.readLine();
//                    System.out.println("C_S.Client(" + getName() +") say: " + line);
//                }
//                printWriter.println("bye, C_S.Client(" + getName() +")!");
//
//                System.out.println("C_S.Client(" + getName() +") exit!");
//                printWriter.close();
//                bufferedReader.close();
//                client.close();
//            }catch  (IOException e) {
//            }
//        }
//    }
//
//    public  static  void  main(String[] args)throws  IOException {
//        try(final  SocketServer ignored = new  SocketServer()){
//            System.out.println("Server is running...");
//        }
//
//    }
//}