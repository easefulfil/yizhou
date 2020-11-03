package com.mike.TCPServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.Socket;

public class TCPClient {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Socket socket = new Socket("127.0.0.1", 1502);
		final BufferedReader sbr= new BufferedReader(new InputStreamReader(socket.getInputStream()));
		PrintStream ps = new PrintStream(socket.getOutputStream());
		new Thread(new Runnable() {
			
			@Override
			public void run() {
				while(true){
					String ss=null;
					try {
						ss = sbr.readLine();
					} catch (IOException e) {
						e.printStackTrace();
					}
					System.out.println(ss);
				}
			}
		}).start();
		while (true) {
			String s = br.readLine();
			System.out.println("发送： " + s);
			ps.println(s);
		}

	}
}
