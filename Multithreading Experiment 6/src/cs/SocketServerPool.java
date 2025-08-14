package cs;

import java.io.*;
import  java.net.*;
import  java.util.concurrent.*;

//线程类

class ServerThread implements  Runnable {
    private  Socket client;
    private  BufferedReader bufferedReader;
    private  PrintWriter printWriter;

    public  ServerThread(Socket s)throws  IOException {
        client = s;

        bufferedReader =new  BufferedReader(new  InputStreamReader(client.getInputStream()));

        printWriter =new  PrintWriter(client.getOutputStream(),true );

    }

    @Override
    public  void  run() {
        try  {
            System.out.println("C_S.Client(" + Thread.currentThread().getName() +") come in...");

            String line = bufferedReader.readLine();

            while  (!"bye".equals(line)) {
                printWriter.println("continue, C_S.Client(" + Thread.currentThread().getName() +")!");
                line = bufferedReader.readLine();
                System.out.println("C_S.Client(" + Thread.currentThread().getName() +") say: " + line);
            }
            printWriter.println("bye, C_S.Client(" + Thread.currentThread().getName() +")!");

            System.out.println("C_S.Client(" + Thread.currentThread().getName() +") exit!");
            printWriter.close();
            bufferedReader.close();
            client.close();
        }catch  (IOException e) {
        }
    }
}
/**
 * @author 53473
 */
public  class  SocketServerPool {
    private  static  final  int  SERVER_PORT =2013;

    public  static  void  main(String[] args)throws  IOException {
        ServerSocket serverSocket =new  ServerSocket(SERVER_PORT);
        ExecutorService pool = Executors.newFixedThreadPool(2);

        try  {
            while  (true ) {
                Socket socket = serverSocket.accept();
                pool.execute(new  ServerThread(socket));//当有请求时，启一个线程处理
            }
        }catch  (IOException e) {
            e.printStackTrace();
        }finally  {
            serverSocket.close();
            pool.shutdown();
        }
    }
}
