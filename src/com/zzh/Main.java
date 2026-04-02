package com.zzh;

import com.zzh.Bean.Task;
import com.zzh.Dao.TaskDao;
import com.zzh.Dao.impl.TaskDaoImpl;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws SQLException {

        // 创建 DAO 对象
        TaskDao taskDao = new TaskDaoImpl();

        System.out.println("===== 1. 测试【发布任务】=====");
        Task task = new Task();
        task.setTask_type("seeker");
        task.setSchool("测试大学");
        task.setTask_date("2026-04-02");
        task.setStart_time("08:00:00");
        task.setClass_period("1-2");
        task.setMy_gender("男");
        task.setRequired_gender("不限");
        task.setSubject("高数代课");
        task.setReward("30");
        task.setContact("test123");
        task.setStatus("waiting");

        boolean addResult = taskDao.addTask(task);
        System.out.println("发布结果：" + (addResult ? "成功 ✅" : "失败 ❌"));

        // ======================================================

        System.out.println("\n===== 2. 测试【查询我的订单】=====");
        List<Task> myTasks = taskDao.getMyTasks("test123");
        for (Task t : myTasks) {
            System.out.println("课程：" + t.getSubject() + " | 状态：" + t.getStatus());
        }

        // ======================================================

        System.out.println("\n===== 3. 测试【匹配订单】=====");
        Task matchTask = new Task();
        matchTask.setTask_type("seeker");
        matchTask.setSchool("测试大学");
        matchTask.setTask_date("2026-04-02");
        matchTask.setMy_gender("男");
        matchTask.setRequired_gender("不限");

        Task matched = taskDao.matchTask(matchTask);
        if (matched != null) {
            System.out.println("匹配成功 ✅ 对方联系方式：" + matched.getContact());

            System.out.println("\n===== 4. 测试【更新为已匹配】=====");
            boolean update = taskDao.updateMatched(matched.getId());
            System.out.println("更新状态：" + (update ? "成功 ✅" : "失败 ❌"));
        } else {
            System.out.println("暂无匹配 ❌");
        }

        System.out.println("\n=== 所有测试完成 ===");
    }
}