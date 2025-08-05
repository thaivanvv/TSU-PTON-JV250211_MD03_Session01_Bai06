<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Logn In</title>
    <style>
        form{
            padding: 15px;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-content: center;
            width: 250px;
            border: 1px solid black;
        }
        h1{
            text-align: center;
            line-height: 37px;
            letter-spacing: 5px;
        }
        .sc{
            color: #1cff4e;
            text-align: center;
            line-height: 15px;
        }
        p{
            color:red;
            text-align: center;
            line-height: 15px;c
        }
        input{
            padding: 10px;
            border-radius: 5px;
            margin-bottom: 10px;
        }
        button{
            background-color:rgb(8, 159, 8);
            border: none;
            height: 30px;
            border-radius: 5px;
            color: white;
        }
    </style>
</head>
<body>
<form action="signin-page" method="post">
    <h1>Log In</h1>
    <p class="sc">${message}</p>
    <input name="userName" type="text" placeholder="Ten Dang Nhap">
    <p>${messageUserName}</p>
    <input name="email" type="password" placeholder="Email">
    <p>${messageEmail}</p>
    <input name="password" type="password" placeholder="Password">
    <p>${messagePW}</p>
    <input name="confirmPassword" type="password" placeholder="Confirm Password">
    <p>${messageCPW}</p>
    <button>SignIn</button>
</form>
</body>
</html>