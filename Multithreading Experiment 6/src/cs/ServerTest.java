package cs;

import  javax.swing.JFrame;

/**
 * @author 53473
 */
public  class  ServerTest
{
    public  static  void  main(String[] args)
    {
        // create server
        Server application = new Server();
        application.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        application.runServer(); // run server application
    } // end main
} // end class C_S.ServerTest
