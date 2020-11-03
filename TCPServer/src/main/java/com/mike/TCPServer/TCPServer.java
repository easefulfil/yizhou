package com.mike.TCPServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.alibaba.fastjson.JSON;
import com.mike.model.VehicleGps;
import com.mike.utils.Global;
import com.mike.utils.JsonObject;


public class TCPServer implements Runnable {
	private ServerSocket server = null;
	static {
		ApplicationContext ctx=new ClassPathXmlApplicationContext("application.xml");
	}
	

	public static void main(String[] args) throws Exception {
		new Thread(new TCPServer()).start();
	}

	@Override
	public void run() {
		startServer();
	}

	public void startServer() {
		try {
			server = new ServerSocket(1502);
		} catch (IOException e1) {
			e1.printStackTrace();
			throw new RuntimeException("服务器启动失败，查看端口是否被占用");
		}
		try {
			while (true) {
				final Socket socket = server.accept();
				System.out.println("线程连接...........");
				new Thread(new Runnable() {

					public void run() {
						InputStream br = null;
						PrintStream ps = null;
						PrintStream fos = null;

						try {
							br = socket.getInputStream();
							ps = new PrintStream(socket.getOutputStream());
						//	fos = new PrintStream(new File("C:/Users/Administrator/Desktop/cdgps.txt"));
						} catch (IOException e) {
							e.printStackTrace();
						}
						String line = "";
						String rest = "";
						String json = "";
						while (true) {
							
							
							try {
								byte[] buff = new byte[2024];
								int len = br.read(buff);	
								line = new String(buff, 0, len, "gbk");
								line = line.trim();
								rest = rest + line;
								System.out.println(rest);
								int ids = rest.indexOf("}}");
								while(ids > -1){
									json = rest.substring(0,ids+2);
									json.trim();
									rest = rest.substring(ids+2);
									ids =rest.indexOf("}}");
									JsonObject jsonObject = JSON.parseObject(json,JsonObject.class);
									if(null==jsonObject) {break;}
									String cmd = jsonObject.getCmd();
									switch (Integer.parseInt(cmd)) {
									case 1000:
										// System.out.println("用户登录应答：{\"header\":{\"cmd\":\"8000\"},\"body\":{\"cmd\":\"1000\",\"result\":\"success\" }}");
										ps.println("{\"header\":{\"cmd\":\"8000\"},\"body\":{\"cmd\":\"1000\",\"result\":\"success\" }}");
										ps.flush();
										break;
									case 1002:
										// System.out.println("客户端心跳应答：{\"header\":{\"cmd\":\"1002\"},\"body\":{\"result\":\"success\" }}");
										ps.println("{\"header\":{\"cmd\":\"1002\"},\"body\":{\"result\":\"success\" }}");
										ps.flush();
										break;
									case 1007:
										Map<String,String> map = jsonObject.getBody();
									//	fos.println(line);
										VehicleGps vehicleGps = new VehicleGps(map);
										Global.VehicleGpsMap.put(vehicleGps.getCode(), vehicleGps);
										break;
									}
								}
							

							} catch (IOException e) {
								e.printStackTrace();
								break;
							}

						}
						System.out.println("线程断开...........");
					}
				}).start();

			}
		} catch (Exception e2) {
			throw new RuntimeException("服务器运行异常");
		}
	}

}
