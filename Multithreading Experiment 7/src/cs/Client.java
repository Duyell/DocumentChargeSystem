package cs;

import java.io.*;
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
public class Client extends JFrame {
    /**
     * enters information from user
     */
    private static final JTextField ENTER_FIELD = new JTextField();
    /**
     * display information to user
     */
    private static final JTextArea DISPLAY_AREA = new  JTextArea();
    /**
     * output stream to server
     */
    private static ObjectOutputStream output;
    /**
     * input stream from server
     */
    private static ObjectInputStream input;
    /**
     * message from server
     */
    private static String message = "";
    /**
     * socket to communicate with server
     */
    private static Socket client;

    /**
     * initialize chatServer and set up GUI
     */
    public Client( String host )
    {
        super ( "C_S.Client" );
        /* set server to which this client connects */
        /**
         * host server for this application
         */
        // create enterField

        ENTER_FIELD.setEditable( false );
        // send message to server
// end method actionPerformed
        ENTER_FIELD.addActionListener(
                event -> {
                    sendMessage( event.getActionCommand() );
                    ENTER_FIELD.setText( "" );
                } // end anonymous inner class
        ); // end call to addActionListener

        add(ENTER_FIELD, BorderLayout.NORTH );
        // create displayArea

        add( new  JScrollPane(DISPLAY_AREA), BorderLayout.CENTER );
        // set size of window
        setSize( 300, 150 );
        setVisible( true  );
    } // end C_S.Client constructor

    /**
     * connect to server and process messages from server
     */
    public static void  runClient()
    {
        try  // connect to server, get streams, process connection
        {
            connectToServer(); // create a Socket to make connection
            getStreams(); // get the input and output streams
            processConnection(); // process connection
        } // end try
        catch  ( EOFException eofException )
        {
            displayMessage( "\nC_S.Client terminated connection" );
        } // end catch
        catch  ( IOException ioException )
        {
            System.out.println("输入输出流有误");
        } // end catch
        finally
        {
            closeConnection(); // close connection
        } // end finally
    } // end method runClient

    /**
     * connect to server
     */
    public static void  connectToServer() throws  IOException
    {

        System.out.println( "Connecting to " + "127.0.0.1" );

        // create Socket to make connection to server
        // client = new  Socket( InetAddress.getByName( chatServer ), 12345 );
        //client = new  Socket( "10.76.75.228", 12345 );

        client = new  Socket( "127.0.0.1", 12345 );
        System.out.println( "Connected to " + client.getInetAddress().getHostName() );
        //client.setSoTimeout( 60000 );
        // display connection information
        //displayMessage( "Connected to: " +
               // client.getInetAddress().getHostName() );
    } // end method connectToServer

    /**
     * get streams to send and receive data
     */
    public static void  getStreams() throws  IOException
    {
        // set up output stream for objects
        output = new ObjectOutputStream( client.getOutputStream() );
        output.flush(); // flush output buffer to send header information
        System.out.println( "Got output stream" );
        // set up input stream for objects
        input = new  ObjectInputStream( client.getInputStream() );
        System.out.println( "Got I/O streams" );
        //displayMessage( "\nGot I/O streams\n" );
    } // end method getStreams

    /**
     * process connection with server
     */
    public static void  processConnection() throws  IOException
    {
        // enable enterField so client user can send messages
        setTextFieldEditable( true  );

        do  // process messages sent from server
        {
            try  // read message and display it
            {
                // read new message
                message = ( String ) input.readObject();
                // display message
                displayMessage( "\n" + message );
            } // end try
            catch  ( ClassNotFoundException classNotFoundException )
            {
                displayMessage( "\nUnknown object type received" );
            } // end catch

        } while  ( !"SERVER>>> TERMINATE".equals(message) );
    } // end method processConnection

    /**
     * close streams and socket
     */
    public static void  closeConnection()
    {
        displayMessage( "\nClosing connection" );
        setTextFieldEditable( false  );

        try
        {
            output.close(); // close output stream
            input.close(); // close input stream
            client.close(); // close socket
        } // end try
        catch  ( IOException e )
        {
            displayMessage("连接服务器失败: " + e.getMessage());
        } // end catch
    } // end method closeConnection

    /**
     * send message to server
     */
    public static void  sendMessage(String message)
    {
        try  // send object to server
        {
            output.writeObject( message );
            output.flush(); // flush data to output
            //displayMessage( "\nCLIENT>>> " + message );
        } // end try
        catch  ( IOException ioException )
        {
            DISPLAY_AREA.append( "\nError writing object" );
        } // end catch
    } // end method sendData

    /**
     * manipulates displayArea in the event-dispatch thread
     */
    public static void  displayMessage(final String messageToDisplay)
    {
        // updates displayArea
// end method run
        SwingUtilities.invokeLater(
                () -> DISPLAY_AREA.append( messageToDisplay )
                // end anonymous inner class
        ); // end call to SwingUtilities.invokeLater
    } // end method displayMessage

    /**
     * manipulates enterField in the event-dispatch thread
     */
    public static void  setTextFieldEditable( final  boolean  editable )
    {
        // sets enterField's edit ability
// end method run
        SwingUtilities.invokeLater(
                () -> ENTER_FIELD.setEditable( editable )
                // end anonymous inner class
        ); // end call to SwingUtilities.invokeLater
    } // end method setTextFieldEditable

    public static void receiveMessage() throws IOException, ClassNotFoundException {
        message = ( String ) input.readObject();
        System.out.println("SERVER>>> "+message);
    }

    public static void sendFile(String filePath) throws IOException {
        output.writeObject("upload_file");
        output.flush();
        String fileName = filePath.substring(filePath.lastIndexOf("\\") + 1);
        output.writeObject(fileName);
        output.flush();
        FileInputStream fis = new FileInputStream(filePath);
        byte[] buffer = new byte[1024];
        int bytesRead;
        while ((bytesRead = fis.read(buffer))!= -1) {
            output.write(buffer, 0, bytesRead);
        }
        fis.close();
        output.flush();
    }
} // end class C_S.Client