package com.zzh.Dao.impl;

import com.zzh.Bean.Task;
import com.zzh.Dao.TaskDao;
import com.zzh.Util.DruidUtils;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class TaskDaoImpl implements TaskDao {
    @Override
    public boolean addTask(Task task) throws SQLException {
        String sql = "INSERT INTO tasks(" +
                "task_type, school, task_date, start_time, class_period, " +
                "my_gender, required_gender, subject, reward, contact, status) " +
                "VALUES(?,?,?,?,?,?,?,?,?,?,?)";

        QueryRunner queryRunner = new QueryRunner(DruidUtils.getDataSource());

        int update = queryRunner.update(sql,
                task.getTask_type(),
                task.getSchool(),
                task.getTask_date(),
                task.getStart_time(),
                task.getClass_period(),
                task.getMy_gender(),
                task.getRequired_gender(),
                task.getSubject(),
                task.getReward(),
                task.getContact(),
                task.getStatus()
        );
        return update > 0;
    }

    @Override
    public Task matchTask(Task task) throws SQLException {
        String targetType = task.getTask_type().equals("seeker") ? "provider" : "seeker";

        String sql = "SELECT * FROM tasks " +
                "WHERE school=? " +
                "AND task_type=? " +
                "AND task_date=? " +
                "AND status='waiting'";

        QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());
        List<Task> list = qr.query(sql,
                new BeanListHandler<>(Task.class),
                task.getSchool(),
                targetType,
                task.getTask_date()
        );

        for (Task t : list) {
            boolean ok1 = task.getRequired_gender().equals("不限") ||
                    task.getRequired_gender().equals(t.getMy_gender());

            boolean ok2 = t.getRequired_gender().equals("不限") ||
                    t.getRequired_gender().equals(task.getMy_gender());

            if (ok1 && ok2) {
                return t;
            }
        }
        return null;
    }

    @Override
    public boolean updateMatched(int id) throws SQLException {
        String sql = "UPDATE tasks SET status='matched' WHERE id=? AND status='waiting'";
        QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());
        int rows = qr.update(sql, id);
        return rows > 0;
    }

    @Override
    public List<Task> getMyTasks(String contact) throws SQLException {
        String sql = "SELECT * FROM tasks WHERE contact=? ORDER BY created_at DESC";
        QueryRunner qr = new QueryRunner(DruidUtils.getDataSource());
        return qr.query(sql, new BeanListHandler<>(Task.class), contact);
    }
}