package com.training.action;

import javax.servlet.http.HttpSession;
import com.training.model.*;
import com.training.dao.*;
import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionSupport;

public class LoginAction extends ActionSupport {

    private String username;
    private String password;

    public String execute() {

        HttpSession session = ServletActionContext.getRequest().getSession();

        UserDAO dao = new UserDAO();
        User user = dao.validateUser(username, password);

        if (user != null) {

            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRole());

            if ("ADMIN".equals(user.getRole())) {
                return "admin";
            } else if ("CUSTOMER".equals(user.getRole())) {
                return "customer";
            }
        }

        return ERROR;
    }

    // getters and setters

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}