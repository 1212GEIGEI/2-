package com.zzh.servlet;

import com.zzh.Bean.Task;
import com.zzh.Dao.TaskDao;
import com.zzh.Dao.impl.TaskDaoImpl;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/match")
public class MatchServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // ========== 新增：解决手机访问跨域 ==========
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
// ========================================.
        response.setContentType("application/json;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        // 1. 接收匹配参数
        String task_type = request.getParameter("task_type");
        String school = request.getParameter("school");
        String task_date = request.getParameter("task_date");
        String start_time = request.getParameter("start_time");
        String my_gender = request.getParameter("my_gender");
        String required_gender = request.getParameter("required_gender");

        // 2. 封装查询条件Task
        Task queryTask = new Task();
        queryTask.setTask_type(task_type);
        queryTask.setSchool(school);
        queryTask.setTask_date(task_date);
        queryTask.setStart_time(start_time);
        queryTask.setMy_gender(my_gender);
        queryTask.setRequired_gender(required_gender);

        // 3. 调用DAO执行匹配
        TaskDao dao = new TaskDaoImpl();
        try {
            Task matchedTask = dao.matchTask(queryTask);
            if (matchedTask != null) {
                // 匹配成功，更新订单状态为已匹配
                dao.updateMatched(matchedTask.getId());
                response.getWriter().write("{\"code\":200,\"contact\":\"" + matchedTask.getContact() + "\",\"msg\":\"匹配成功\"}");
            } else {
                response.getWriter().write("{\"code\":404,\"msg\":\"暂无符合条件的匹配\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("{\"code\":500,\"msg\":\"匹配异常：" + e.getMessage() + "\"}");
        }
    }
}