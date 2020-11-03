package com.tf56.iloop.tms.web.utils;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class InitServlet extends HttpServlet{

    public void init(ServletConfig config) throws ServletException {
       InputStream is= null;
        ServletContext sc = config.getServletContext();
        try {
          //  Properties prop = new Properties();
             is = sc.getResourceAsStream("/WEB-INF/classes/JdbcMail.properties");
          // inputStream = new FileInputStream("JdbcMail.properties");
            Constant.PROP.load(is);
        }catch (Exception e){
            e.printStackTrace();
        }finally {

            try {
                if (is != null)
               is.close();
            }catch (Exception e){
                e.printStackTrace();
            }

        }
    }
}
