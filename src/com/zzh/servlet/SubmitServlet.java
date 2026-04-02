package com.zzh.servlet;

import com.zzh.Bean.Task;
import com.zzh.Dao.impl.TaskDaoImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet("/submit")
public class SubmitServlet extends HttpServlet {

    private final TaskDaoImpl taskDao = new TaskDaoImpl();

    // 【核心修复】处理OPTIONS预检请求，解决跨域
    @Override
    protected void doOptions(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 【核心修复】跨域头，手机/本地都能访问
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");

        // 编码设置
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // 接收前端参数（完全对应前端formData）
        String taskType = request.getParameter("task_type");
        String school = request.getParameter("school");
        String taskDate = request.getParameter("task_date");
        String startTime = request.getParameter("start_time");
        String classPeriod = request.getParameter("class_period");
        String myGender = request.getParameter("my_gender");
        String requiredGender = request.getParameter("required_gender");
        String subject = request.getParameter("subject");
        String reward = request.getParameter("reward");
        String contact = request.getParameter("contact");

        // 非空校验
        if (school == null || school.trim().isEmpty() || contact == null || contact.trim().isEmpty()
                || taskDate == null || taskDate.trim().isEmpty() || startTime == null || startTime.trim().isEmpty()) {
            out.print("{\"code\":400,\"msg\":\"必填项不能为空！\"}");
            return;
        }

        // 封装Task对象
        Task task = new Task();
        task.setTask_type(taskType);
        task.setSchool(school);
        task.setTask_date(taskDate);
        task.setStart_time(startTime);
        task.setClass_period(classPeriod);
        task.setMy_gender(myGender);
        task.setRequired_gender(requiredGender);
        task.setSubject(subject);
        task.setReward(reward);
        task.setContact(contact);
        task.setStatus("waiting");

        try {
            // 插入数据库
            boolean success = taskDao.addTask(task);
            if (success) {
                out.print("{\"code\":200,\"msg\":\"提交成功！等待匹配~\"}");
            } else {
                out.print("{\"code\":500,\"msg\":\"数据插入失败！\"}");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            out.print("{\"code\":500,\"msg\":\"数据库错误：" + e.getMessage().replace("\"", "'") + "\"}");
        }
    }
}