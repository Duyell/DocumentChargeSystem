package cs;

import java.io.*;
import  java.net.ServerSocket;
import  java.net.Socket;
import  java.awt.BorderLayout;
import  javax.swing.JFrame;
import  javax.swing.JScrollPane;
import  javax.swing.JTextArea;
import  javax.swing.JTextField;
import  javax.swing.SwingUtilities;

/**
 * @author 53473
 */
public  class  Server extends  JFrame
{
    private final JTextField enterField = new  JTextField();
    private final JTextArea displayArea = new  JTextArea();
    private  ObjectOutputStream output;
    private  ObjectInputStream input;
    private  ServerSocket server;
    private  Socket connection;
    private  int  counter = 1;

    /**
     * set up GUI
     */
    public  Server()
    {
        super ( "C_S.Server" );
        // create enterField

        enterField.setEditable( false  );
        // send message to client
// end method actionPerformed
        enterField.addActionListener(
                event -> {
                    sendData( event.getActionCommand() );
                    enterField.setText( "" );
                } // end anonymous inner class
        ); // end call to addActionListener

        add( enterField, BorderLayout.NORTH );
        // create displayArea

        add( new  JScrollPane( displayArea ), BorderLayout.CENTER );
        // set size of window
        setSize( 300, 150 );
        // show window
        setVisible( true  );
    } // end C_S.Server constructor

    /**
     * set up and run server
     */
    public  void  runServer()
    {
        try  // set up server to receive connections; process connections
        {
            // create ServerSocket
            server = new  ServerSocket( 12345, 100 );

            while  ( true  )
            {
                try
                {
                    waitForConnection(); // wait for a connection
                    getStreams(); // get input & output streams
                    processConnection(); // process connection
                } // end try
                catch  ( EOFException eofException )
                {
                    displayMessage( "\nC_S.Server terminated connection" );
                } // end catch
                finally
                {
                    closeConnection(); // close connection
                    counter++;
                } // end finally
            } // end while
        } // end try
        catch  ( IOException ioException )
        {
            System.out.println("输入输出流有误");
        } // end catch
    } // end method runServer

    /**
     * wait for connection to arrive, then display connection info
     */
    private  void  waitForConnection() throws  IOException
    {
        displayMessage( "Waiting for connection\n" );
        System.out.println("waiting for connection...");
        // allow server to accept connection
        connection = server.accept();
        displayMessage( "Connection " + counter + " received from: " +
                connection.getInetAddress().getHostName() );
        System.out.println("connection received from: " + connection.getInetAddress().getHostName());
    } // end method waitForConnection

    /**
     * get streams to send and receive data
     */
    private  void  getStreams() throws  IOException
    {
// set up output stream for objects
        output = new  ObjectOutputStream( connection.getOutputStream() );
        output.flush(); // flush output buffer to send header information

// set up input stream for objects
        input = new  ObjectInputStream( connection.getInputStream() );

        displayMessage( "\nGot I/O streams\n" );
    } // end method getStreams

    /**
     * process connection with client
     */
    private  void  processConnection() throws  IOException
    {
        String message = "Connection successful";
        // send connection successful message
        sendData( message );

        // enable enterField so server user can send messages
        setTextFieldEditable( true  );

        do  // process messages sent from client
        {
            try  // read message and display it
            {
                // read new message from client
                message = ( String ) input.readObject();
                // display message
                String uploadKey = "upload_file";
                if(uploadKey.equals(message)){
                    String fileName = (String) input.readObject();
                    String saveFilePath = "D:\\OOPMutilation\\upload\\"+fileName;
                    //String saveFilePath = "D:\\cheng\\"+fileName;
                    receiveFile(saveFilePath);
                }else{
                    displayMessage( "\n" + message );
                    System.out.println("message received: "+ message);
                    output.flush();
                }

            } // end try
            catch  ( ClassNotFoundException classNotFoundException )
            {
                displayMessage( "\nUnknown object type received" );
            } // end catch

        } while  ( !"quit".equals(message) );

        output.writeObject( "SERVER>>> QUIT" );
        output.flush();
    } // end method processConnection

    /**
     * close streams and socket
     */
    private  void  closeConnection()
    {
        displayMessage( "\nTerminating connection\n" );
        // disable enterField
        setTextFieldEditable( false  );

        try
        {
            output.close(); // close output stream
            input.close(); // close input stream
            connection.close(); // close socket
        } // end try
        catch  ( IOException ioException )
        {
            System.out.println("close connection");
        } // end catch
    } // end method closeConnection

    // send message to client

    private void sendData( String message )
    {
        try  // send object to client
        {
            output.writeObject(  message );
            output.flush(); // flush output to client
            displayMessage( "\nSERVER>>> " + message );
        } // end try
        catch  ( IOException ioException )
        {
            displayArea.append( "\nError writing object" );
        } // end catch
    } // end method sendData

    // manipulates displayArea in the event-dispatch thread

    private  void  displayMessage( final String messageToDisplay )
    {
        // updates displayArea
// end method run
        SwingUtilities.invokeLater(
                () -> {
                    displayArea.append( messageToDisplay ); // append message
                } // end anonymous inner class
        ); // end call to SwingUtilities.invokeLater
    } // end method displayMessage

    // manipulates enterField in the event-dispatch thread

    private  void  setTextFieldEditable( final  boolean  editable )
    {
        // sets enterField's edit ability
// end method run
        SwingUtilities.invokeLater(
                () -> enterField.setEditable( editable )
                // end inner class
        ); // end call to SwingUtilities.invokeLater
    } // end method setTextFieldEditable

    private void receiveFile(String saveFilePath) throws IOException {
        byte[] buffer = new byte[1024];
        int bytesRead;
        FileOutputStream fos = new FileOutputStream(saveFilePath);
        while ((bytesRead = input.read(buffer))!= -1) {
            fos.write(buffer, 0, bytesRead);
        }
        fos.close();
        displayMessage("\n文件上传成功并保存至：" + saveFilePath);
    }
} // end class C_S.Server
