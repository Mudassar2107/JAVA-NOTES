// a java program to demonstrate working of
// synchonized
import java.io.*;
import java.util.*;

// a class used to send a message
class Sender
{
	public void send(String msg)
	{
		System.out.println("Sending\t"    + msg );
		try
		{
			Thread.sleep(1000);
		}
		catch (Exception x)
		{
			System.out.println("Thread interrupted.");
		}
		System.out.println("\n" + msg + "Sent");
	}
}

// class for send a message using Threads
class ThreadSend extends Thread
{
	private String msg;
	Sender sender;
	
	// recieves a message obj and a string
	// message to be sent
	ThreadSend(String m, Sender obj)
	{
		msg = m;
		sender = obj;
	}
	
	public void run()
	{
		// only one thread can send a message
		// at a time.
		synchronized(sender)
		{
			// synchonizing the send obj
			sender.send(msg);
		}
	}
}

class T4
{
	public static void main(String[] args)
	{
		Sender snd = new Sender();
		ThreadSend s1 = new ThreadSend( " Hi " , snd );
		ThreadSend s2 = new ThreadSend( " Bye " , snd );
		
		// start two threads of ThreadSend type
		s1.start();
		s2.start();
		
		// wait for threads to end
		try
		{
			s1.join();
			s2.join();
		}
		catch(Exception x)
		{
			System.out.println("Interrupted");
		}
	}
}