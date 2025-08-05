package com.example.bai06;

import java.io.*;
import java.util.regex.Pattern;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/signin-page")
public class HelloServlet extends HttpServlet {
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String userName = request.getParameter("userName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String message = null;
        String messageUserName = null;
        String messageEmail = null;
        String messagePW = null;
        String messageCPW = null;

        boolean ckEmail = Pattern.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$",email);
        boolean ckPassword = Pattern.matches("^[a-zA-Z0-9!@#$%^&]{8,}$",password);

        boolean ck = true;
        if(userName == null || userName.isEmpty()){
            messageUserName = "Username is Required";
            ck = false;
        } else if(userName.length()<= 8){
            messageUserName = "Invalid Username";
            ck = false;
        }

        if(email == null || email.isEmpty()){
            messageEmail = "Email is Required";
            ck = false;
        } else if(!ckEmail){
            messageEmail = "Invalid Email";
            ck = false;
        }

        if(password == null || password.isEmpty()){
            messagePW = "Password is Required";
            ck = false;
        } else if(!ckPassword){
            messagePW = "Invalid Password";
            ck = false;
        }

        if(confirmPassword == null || confirmPassword.isEmpty()){
            messageCPW = "Confirm password is Required";
            ck = false;
        } else if(!confirmPassword.equals(password)){
            messageCPW = "Confirm password does not Match";
            ck = false;
        }

        if(ck){
            message = "Registered Successfully";
        }

        // Set các attribute để gửi về JSP
        request.setAttribute("message", message);
        request.setAttribute("messageUserName", messageUserName);
        request.setAttribute("messageEmail", messageEmail);
        request.setAttribute("messagePW", messagePW);
        request.setAttribute("messageCPW", messageCPW);

        // Giữ lại userName và email nếu có lỗi
        request.setAttribute("userName", userName);
        request.setAttribute("email", email);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }

    public void destroy() {
    }
}