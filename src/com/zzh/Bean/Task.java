package com.zzh.Bean;

/**
 * @Author 杜光博
 * @Date 2026-04-01 16:20
 * @PackageName:com.zzh.Bean
 * @ClassName: Task
 * @Description: TODO
 * @Version 1.0
 */
public class Task {
    private Integer id;          // INT PRIMARY KEY AUTO_INCREMENT
    private String task_type;    // VARCHAR(20)   -- seeker / provider
    private String school;      // VARCHAR(100)
    private String task_date;   // VARCHAR(50)
    private String start_time;  // VARCHAR(50)
    private String class_period;// VARCHAR(50)
    private String my_gender;   // VARCHAR(10)
    private String required_gender; // VARCHAR(10)
    private String subject;     // VARCHAR(255)
    private String reward;      // VARCHAR(50)
    private String contact;     // VARCHAR(100) NOT NULL
    private String status;      // VARCHAR(20) DEFAULT 'waiting'
    private String created_at;  // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    public Task(Integer id, String task_type, String task_date, String school, String start_time, String class_period, String created_at, String status, String contact, String reward, String subject, String required_gender, String my_gender) {
        this.id = id;
        this.task_type = task_type;
        this.task_date = task_date;
        this.school = school;
        this.start_time = start_time;
        this.class_period = class_period;
        this.created_at = created_at;
        this.status = status;
        this.contact = contact;
        this.reward = reward;
        this.subject = subject;
        this.required_gender = required_gender;
        this.my_gender = my_gender;
    }

    public Task() {
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", task_type='" + task_type + '\'' +
                ", school='" + school + '\'' +
                ", task_date='" + task_date + '\'' +
                ", start_time='" + start_time + '\'' +
                ", class_period='" + class_period + '\'' +
                ", my_gender='" + my_gender + '\'' +
                ", required_gender='" + required_gender + '\'' +
                ", subject='" + subject + '\'' +
                ", reward='" + reward + '\'' +
                ", contact='" + contact + '\'' +
                ", status='" + status + '\'' +
                ", created_at='" + created_at + '\'' +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTask_type() {
        return task_type;
    }

    public void setTask_type(String task_type) {
        this.task_type = task_type;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public String getTask_date() {
        return task_date;
    }

    public void setTask_date(String task_date) {
        this.task_date = task_date;
    }

    public String getStart_time() {
        return start_time;
    }

    public void setStart_time(String start_time) {
        this.start_time = start_time;
    }

    public String getClass_period() {
        return class_period;
    }

    public void setClass_period(String class_period) {
        this.class_period = class_period;
    }

    public String getMy_gender() {
        return my_gender;
    }

    public void setMy_gender(String my_gender) {
        this.my_gender = my_gender;
    }

    public String getRequired_gender() {
        return required_gender;
    }

    public void setRequired_gender(String required_gender) {
        this.required_gender = required_gender;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getReward() {
        return reward;
    }

    public void setReward(String reward) {
        this.reward = reward;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
