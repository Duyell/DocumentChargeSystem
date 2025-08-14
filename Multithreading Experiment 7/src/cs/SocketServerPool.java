package cs;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.*;

class ServerThread implements Runnable {
    private final Socket client;
    private final ObjectInputStream input;
    private final ObjectOutputStream output;
    private static final String UPLOAD_FILE = "upload_file";
    private static final String RETURN = "return";

    public ServerThread(Socket s) throws IOException {
        client = s;
        input = new ObjectInputStream(client.getInputStream());
        output = new ObjectOutputStream(client.getOutputStream());

    }

    @Override
    public void run() {
        try {
            System.out.println("C_S.Client(" + Thread.currentThread().getName() + ") come in...");
            String message;
            do {
                message = (String) input.readObject();
                if (UPLOAD_FILE.equals(message)) {
                    String fileName = (String) input.readObject();
                    String savePath = "D:\\OOPMutilation\\upload\\"+fileName;
                    receiveFile(savePath);
                }
                System.out.println("C_S.Client(" + Thread.currentThread().getName() + ") say: " + message);
                if (!RETURN.equals(message)) {
                    output.writeObject("continue, C_S.Client(" + Thread.currentThread().getName() + ")!");
                }
            } while (!RETURN.equals(message));
            output.writeObject("bye, C_S.Client(" + Thread.currentThread().getName() + ")!");
            System.out.println("C_S.Client(" + Thread.currentThread().getName() + ") exit!");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("C_S.Client(" + Thread.currentThread().getName() + ") error!");
        } finally {
            try {
                if (output!= null) {
                    output.close();
                }
                if (input!= null) {
                    input.close();
                }
                if (client!= null) {
                    client.close();
                }
            } catch (IOException ex) {
                System.out.println("C_S.Client(" + Thread.currentThread().getName() + ") close error!");
            }
        }
    }

    private void receiveFile(String savePath) {
        byte[] buffer = new byte[1024];
        int len;
        try {
            FileOutputStream fos = new FileOutputStream(savePath);
            while ((len = input.read(buffer)) != -1) {
                fos.write(buffer, 0, len);
            }
            fos.close();
            System.out.println("File saved to " + savePath);
        } catch (IOException e) {
            System.out.println("文件上传出错!");
        }
    }
}

/**
 * @author 53473
 */
public class SocketServerPool {
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) throws IOException {
        // 核心线程数
        int corePoolSize = 2;
        // 最大线程数
        int maximumPoolSize = 4;
        // 线程空闲时间，超过此时间，线程会被回收
        long keepAliveTime = 50000;
        // 线程空闲时间单位
        TimeUnit unit = TimeUnit.MILLISECONDS;
        //任务队列，容量为10
        BlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<>(10);
        //线程工厂，用于创建线程
        ThreadFactory threadFactory = Executors.defaultThreadFactory();
        //拒绝策略，当线程池满了，且任务队列已满，则使用该策略处理新任务
        RejectedExecutionHandler handler = new ThreadPoolExecutor.AbortPolicy();


        try (ServerSocket serverSocket = new ServerSocket(SERVER_PORT);
             //ExecutorService pool= Executors.newFixedThreadPool(2))
             ExecutorService pool = new ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, handler))
        {
            while (true) {
                Socket socket = serverSocket.accept();
                pool.execute(new ServerThread(socket));
            }
        } catch (IOException e) {
            System.out.println("ServerSocket closed!");
        }
    }
}