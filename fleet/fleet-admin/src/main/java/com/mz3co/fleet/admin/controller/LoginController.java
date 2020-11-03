package com.mz3co.fleet.admin.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.mz3co.fleet.dataaccess.dao.EmployeeMapper;
import com.mz3co.fleet.dataaccess.model.Employee;


@Deprecated
@Controller
@RequestMapping(value = "/login")
public class LoginController {
    @Autowired
    EmployeeMapper employeeMapper;

    @RequestMapping(value = "/editpsw.do")

    public
    @ResponseBody
    String delete(HttpServletRequest req) {
        String ids = req.getParameter("newpass");
        HttpSession session = req.getSession();
        Employee user = (Employee) session.getAttribute("user_login");
        user.setPassword(ids);
        employeeMapper.updateByPrimaryKeySelective(user);

        //	System.out.println(user.getPassword());

        return ids;

    }

}
