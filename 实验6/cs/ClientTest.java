package cs;

import  javax.swing.JFrame;

/**
 * @author 53473
 */
public  class  ClientTest
{
    public  static  void  main(String[] args)
    {
        Client application; // declare client application

            // if no command line args
        if  ( args.length == 0 ) {
            // connect to localhost
            application = new  Client( "127.0.0.1" );
        } else {
            // use args to connect
            application = new  Client( args[ 0 ] );
        }

        application.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        Client.runClient();

        // run client application
    } // end main
} // end class C_S.ClientTest
