package com.zzh.Dao;

import com.zzh.Bean.Task;

import java.sql.SQLException;
import java.util.List;

public interface TaskDao {
    // 发布任务
    boolean addTask(Task task) throws SQLException;

    // 匹配任务
    Task matchTask(Task task) throws SQLException;

    // 更新为已匹配
    boolean updateMatched(int id) throws SQLException;

    // 根据联系方式查询我的订单
    List<Task> getMyTasks(String contact)throws SQLException;
}