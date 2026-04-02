package com.zzh.servlet;

import com.zzh.Bean.Task;
import com.zzh.Dao.TaskDao;
import com.zzh.Dao.impl.TaskDaoImpl;
import com.google.gson.Gson;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/api/query")
public class QueryServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // 1. 获取查询参数（联系方式）
        String contact = request.getParameter("contact");

        // 2. 调用DAO查询订单
        TaskDao dao = new TaskDaoImpl();
        try {
            List<Task> taskList = dao.getMyTasks(contact);
            Gson gson = new Gson();
            // 用Gson将List转为JSON，返回给前端
            String jsonData = gson.toJson(taskList);
            response.getWriter().write("{\"code\":200,\"data\":" + jsonData + "}");
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"code\":500,\"data\":[],\"msg\":\"查询异常：" + e.getMessage() + "\"}");
        }
    }

    // 兼容POST请求，避免前端跨域/请求方式错误
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        doGet(request, response);
    }
}