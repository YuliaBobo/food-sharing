package com.example.food.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

@Service
public class DumpSQLService {
    @Value("${spring.mail.username}")
    private String from;

    @Autowired
    private SendEmailService sendEmailService;

    /**
     * 数据库备份
     *
     * @param host
     * @param port
     * @param username
     * @param password
     * @param dbName
     * @param currentDate
     * @throws Exception
     */

    public void dataBaseDump(String host, String port, String username, String password, String dbName, String currentDate) throws Exception {
//定义备份路径文件夹
        String path = "e:/JavaWeb开发框架/第30讲 Spring Boot任务管理(1)/databases/";
        File dir = new File(path);
//如果该文件夹不存在，就自己创建
        if (!dir.exists()) {
            dir.mkdir();
        }

//创建当前备份数据库的.sql文件，名称后面加上当前时间
        File datafile = new File(path + dbName + currentDate + ".sql");


//如果.sql文件已经存在，则结束程序并输出提示信息
        if (datafile.exists()) {
            System.out.println(dbName + "_" + currentDate + "文件名已存在，请更换");
            return;
        }
        //拼接备份的cmd命令
        String cmd = "cmd /c mysqldump -h" + host + " -P" + port + " -u " + username + " -p" + password + " " + dbName + " food" + " > " + datafile;

        Process exec = Runtime.getRuntime().exec(cmd);
//备份成功，发送邮件
        sendEmailService.sendSimpleEmail(from, "3409373712@qq.com", currentDate + "数据备份", dbName + "备份数据库成功！");
//输出备份成功提醒
        System.out.println("数据库备份成功！");
    }

    @Scheduled(cron = "0 * * * * *")
    public void dump() throws Exception {
        String currentDate = (new SimpleDateFormat("yyyy-MM-dd_hh_mm_ss")).format(new Date());
        dataBaseDump("localhost", "3306", "root", "040301", "javaweb", currentDate);
    }
}