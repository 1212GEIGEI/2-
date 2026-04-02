package com.zzh.servlet;

import com.zzh.Bean.Task;
import com.zzh.Dao.TaskDao;
import com.zzh.Dao.impl.TaskDaoImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/publish")
public class PublishServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 统一设置响应编码，解决中文乱码
        response.setContentType("application/json;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // 1. 接收前端表单参数
        String task_type = request.getParameter("task_type");
        String school = request.getParameter("school");
        String task_date = request.getParameter("task_date");
        String start_time = request.getParameter("start_time");
        String class_period = request.getParameter("class_period");
        String my_gender = request.getParameter("my_gender");
        String required_gender = request.getParameter("required_gender");
        String subject = request.getParameter("subject");
        String reward = request.getParameter("reward");
        String contact = request.getParameter("contact");

        // 2. 封装Task实体对象
        Task task = new Task();
        task.setTask_type(task_type);
        task.setSchool(school);
        task.setTask_date(task_date);
        task.setStart_time(start_time);
        task.setClass_period(class_period);
        task.setMy_gender(my_gender);
        task.setRequired_gender(required_gender);
        task.setSubject(subject);
        task.setReward(reward);
        task.setContact(contact);
        task.setStatus("waiting"); // 默认待匹配状态

        // 3. 调用DAO执行插入
        TaskDao dao = new TaskDaoImpl();
        try {
            boolean success = dao.addTask(task);
            if (success) {
                response.getWriter().write("{\"code\":200,\"msg\":\"发布成功\"}");
            } else {
                response.getWriter().write("{\"code\":500,\"msg\":\"发布失败，请重试\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"code\":500,\"msg\":\"服务器异常：" + e.getMessage() + "\"}");
        }
    }
}