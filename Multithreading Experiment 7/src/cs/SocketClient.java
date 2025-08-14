//package cs;
//
//import  java.io.BufferedReader;
//import  java.io.InputStreamReader;
//import  java.io.PrintWriter;
//import  java.net.Socket;
//
///**
// * @author 53473
// */
//public  class  SocketClient {
//    public  static  void  main(String[] args) {
//        try  {
//            Socket socket =new Socket("127.0.0.1",12345);
//            socket.setSoTimeout(60000);
//
//            PrintWriter printWriter =new  PrintWriter(socket.getOutputStream(),true );
//            BufferedReader bufferedReader =new  BufferedReader(new  InputStreamReader(socket.getInputStream()));
//
//            String result ="";
//            while (!result.contains("bye")){
//                BufferedReader sysBuff =new  BufferedReader(new  InputStreamReader(System.in));
//                printWriter.println(sysBuff.readLine());
//                printWriter.flush();
//
//                result = bufferedReader.readLine();
//                System.out.println("C_S.Server say : " + result);
//            }
//
//            printWriter.close();
//            bufferedReader.close();
//            socket.close();
//        }catch  (Exception e) {
//            System.out.println("Exception:" + e);
//        }
//    }
//}
