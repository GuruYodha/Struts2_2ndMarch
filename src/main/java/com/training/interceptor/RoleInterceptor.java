package com.training.interceptor;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

public class RoleInterceptor extends AbstractInterceptor {

    private String requiredRole;

    public void setRequiredRole(String requiredRole) {
        this.requiredRole = requiredRole;
    }

    @Override
    public String intercept(ActionInvocation invocation) throws Exception {

        HttpSession session = ServletActionContext
                .getRequest()
                .getSession(false);

        // No session → block
        if (session == null) {
            return "unauthorized";
        }

        String role = (String) session.getAttribute("role");

        // No role or mismatch → block
        if (role == null || requiredRole == null || !requiredRole.equals(role)) {
            return "unauthorized";
        }

        // Allow action
        return invocation.invoke();
    }
}