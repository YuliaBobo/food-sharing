//src/main/java/com/example/food/controller/LoginController.java

package com.example.food.controller;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;
import com.example.food.service.LoginService;
import com.example.food.service.impl.LoginServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class LoginController {
    @Autowired
    private LoginService loginService;

    @RequestMapping("/")
    public String tologin() {
        return "login";
    }//login.html 提交表单到 /loginCheck
    @RequestMapping(value = "/loginCheck",method = RequestMethod.POST)
    public String login(User user, HttpServletRequest request, HttpSession session) {
        System.out.println("11");
        User user1 = loginService.login(user);//调用 loginService.login(user) 方法进行登录验证
        System.out.println(user1);
        if (user1 != null) { //如果返回的 user1 != null，表示登录成功：
            session.setAttribute("name1", user1.getAccount());//将用户的账号信息存入 Session 中
            if (user1.getRoleId() == 0) { //判断用户角色（roleId）
                System.out.println("22");
                return "redirect:type/toAdmin";//roleId == 0 → 管理员 → 重定向到 /type/toAdmin
            } else if (user1.getRoleId() == 1) {
                return "redirect:user/toUser"; //roleId == 1 → 普通用户 → 重定向到 /user/toUser
            }
        } else {
            System.out.println("33");
            request.setAttribute("msg", "用户名或密码错误，请重新登录！");//如果返回为 null，说明用户名或密码错误：
        }
        return "login"; //设置提示信息：request.setAttribute("msg", "用户名或密码错误，请重新登录！")
        //返回登录页面 "login"
    }//数据库验证（LoginMapper）


    @RequestMapping("/register")//register.html 提交表单到 /registerCheck
    public String toregister() {
        return "register";
    }
    @RequestMapping(value = "/registerCheck",method = RequestMethod.POST)
    public String register(User user) {
        int rows=loginService.register(user);// 插入数据库
        return "login";// 返回登录页
    }
}


