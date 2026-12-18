
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Registration Form</title>

<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }

    body {
        font-family: 'Segoe UI', Arial, sans-serif;
        background: linear-gradient(135deg, #dbeafe, #eef2ff, #e0e7ff);
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
        padding: 30px 15px;
    }

    .container {
        width: 100%;
        max-width: 480px;
        padding: 35px 40px;
        background: #ffffff;
        border-radius: 16px;
        box-shadow: 0 12px 35px rgba(0, 0, 0, 0.12);
    }

    h2 {
        text-align: center;
        color: #1e293b;
        font-size: 27px;
        margin-bottom: 28px;
        font-weight: 700;
    }

    label {
        display: block;
        margin-top: 18px;
        margin-bottom: 8px;
        color: #334155;
        font-size: 14px;
        font-weight: 600;
    }

    input,
    select {
        width: 100%;
        padding: 12px 14px;
        border: 1px solid #cbd5e1;
        border-radius: 8px;
        outline: none;
        background: #f8fafc;
        color: #1e293b;
        font-size: 14px;
        transition: 0.3s;
    }

    input:focus,
    select:focus {
        border-color: #2563eb;
        background: #ffffff;
        box-shadow: 0 0 0 3px rgba(37, 99, 235, 0.12);
    }

    input::placeholder {
        color: #94a3b8;
    }

    input[type="checkbox"] {
        width: auto;
        margin-right: 7px;
        accent-color: #2563eb;
    }

    button {
        width: 100%;
        margin-top: 28px;
        padding: 14px;
        background: linear-gradient(135deg, #2563eb, #4f46e5);
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 16px;
        font-weight: 600;
        cursor: pointer;
        transition: 0.3s;
    }

    button:hover {
        background: linear-gradient(135deg, #1d4ed8, #4338ca);
        transform: translateY(-2px);
        box-shadow: 0 6px 15px rgba(37, 99, 235, 0.25);
    }

    button:active {
        transform: translateY(0);
    }

    @media (max-width: 500px) {
        .container {
            padding: 25px 20px;
        }

        h2 {
            font-size: 23px;
        }
    }
</style>

</head>

<body>

<div class="container">

    <h2>Student Registration Form</h2>
    
    <h3>${msg}</h3>

    <form:form action="save"  modelAttribute="student" method="post">

        <label>Student ID</label>
        <input type="number" name="id" required>

        <label>Student Name</label>
        <input type="text" name="name"
               placeholder="Enter your name" required>

        <label>Email</label>
        <input type="email" name="email"
               placeholder="Enter your email" required>

        <label>Select Course</label>

        <form:select path="course">
            <form:option value="" label="-- Select Course --"/>
            <form:options items="${courselist}"/>
        </form:select>

        <label>Select Timing</label>

        <form:checkboxes path="timing"
                         items="${timinglist}"
                         delimiter="<br/>"/>

        <button type="submit">Register Student</button>
        
        <a href="view">View student</a>

    </form:form>

</div>

</body>
</html>
