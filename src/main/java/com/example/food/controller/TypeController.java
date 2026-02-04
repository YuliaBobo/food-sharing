//src/main/java/com/example/food/controller/TypeController.java
package com.example.food.controller;

import com.example.food.pojo.Consult;
import com.example.food.pojo.Food;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;
import com.example.food.service.FoodService;
import com.example.food.service.TypeService;
import com.example.food.service.impl.FoodServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletRequest;
import netscape.javascript.JSObject;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.StringTokenizer;

@Controller
@RequestMapping("/type")
public class TypeController {
    @Autowired
    private TypeService typeService;
    @Autowired
    private FoodService foodService;

    @RequestMapping("/toAdmin")
    public String toAdmin(){
        return "admin/admin";
    }

    @GetMapping("/findAllType")//显示所有美食类型
    public String findAllType(@RequestParam(value = "pageNum",defaultValue = "1")Integer pageNum,
                              @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize,Model model) {
        PageHelper.startPage(pageNum, pageSize);//设置数据库分页查询的范围
        List<Type> types = typeService.findAllTypes(pageNum,pageSize);//执行service层的方法
        PageInfo<Type> pageInfo=new PageInfo<>(types);
        System.out.println(pageInfo);
        model.addAttribute("types",pageInfo);
        return "admin/showAllType";
    }

    @RequestMapping("/toAdd")//添加美食分类
    public String toAdd() {
        return "admin/addType";
    }
    @RequestMapping(value = "/addType",method = RequestMethod.POST)
    public String addType(Type type) {
        int rows = typeService.addType(type);
        if (rows > 0) {
            System.out.println("添加成功");
            return "redirect:findAllType";
        } else
            return "admin/addType";
    }

    @RequestMapping("/deleteType")
    public String deleteType(String fid){
        typeService.deleteTypeById(fid);//删除美食分类
        return "redirect:findAllType";
    }

    @RequestMapping("/findTypeById/{id}")
    public String findTypeById(@PathVariable("id")String id, Model model) {
        Type type = typeService.findTypeById(id);
        model.addAttribute("type", type);
        return "admin/updateType";
    }

    @RequestMapping("/updateType")
    public String updateType(Type type){
        int rows=typeService.updateType(type);//更新美食分类
        return "redirect:findAllType";
    }

    @GetMapping("/findTypeName")
    public List<Type> findTypeName(Model model) {
        List<Type> types = typeService.findTypeName();
        return types;
    }

    @GetMapping("/findAllFood")
    public String findAllFood(@RequestParam(value = "pageNum",defaultValue = "1")Integer pageNum,
                              @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize,Model model) {
        PageHelper.startPage(pageNum, pageSize);//设置数据库分页查询的范围（分页插件）
        List<Food> foods = typeService.findAllFoods(pageNum,pageSize);
        PageInfo<Food> pageInfo=new PageInfo<>(foods);
        model.addAttribute("foods", pageInfo);
        return "admin/showAllFood";//返回前端
    }

    @RequestMapping("/findFoodById/{id}")
    public String findFoodById(@PathVariable("id")String id, Model model) {
        List<Type> typenames = typeService.findTypeName();
        model.addAttribute("tn", typenames);
        Food food = foodService.findFoodById(id);
        model.addAttribute("food", food);
        return "admin/checkFood";
    }
    @RequestMapping("/checkFood")//审核
    public String checkFood(Food food, HttpServletRequest request){
        System.out.println(food);
        if (Objects.equals(food.getInform(), "ok") || Objects.equals(food.getInform(), "OK")){
            food.setFcheck(1);// 如果通知为"ok"或"OK"，设置审核状态为1（审核通过）
        }else {
            food.setFcheck(2);// 否则设置审核状态为2（审核未通过）
        }
        int rows=typeService.checkFood(food);// 调用service层的方法更新审核状态
        return "redirect:findAllFood";    }// 重定向到查看所有美食的页面

// 用户添加完美食信息后（表单提交后），数据会以 POST 请求的方式发送到后端的 checkFood(typecontroller里)
//后端通过 checkFood方法接收前端的表单，并根据表单中的 inform 字段判断是否通过审核。
// 审核状态保存在数据库中，通过 fcheck 字段表示。
// redirect 重定向到展示美食的页面

    @RequestMapping("/toUpdatePassword")//管理员点"修改密码"，会请求此路由
    public String toupdatePassword(){
        return "admin/updatePassword";
    }//返回 admin/updatePassword.html
    @RequestMapping("/updatePassword")
    public String updatePassword(String account,String password, String newpassword,String surepassword){//管理员账号，原密码。新密码，确认密码
      // 1. 验证原密码是否正确
        User user=typeService.findPassword(account,password);
        //执行SQL: SELECT * FROM fooduser WHERE account=? AND password=?
        //确保只有知道原密码的管理员才能修改
        if (user!=null){// 原密码验证通过
            String acc=user.getAccount();
            // 2. 检查新密码和确认密码是否一致
            if (Objects.equals(newpassword, surepassword)){
                // 3. 创建更新对象
                User user1=new User();
                user1.setPassword(surepassword);// 设置新密码
                user1.setAccount(acc);// 设置账号
                typeService.updatePassword(user1);
            }
        }
        return "redirect:/";    }//修改完成后重定向到登录页

    @GetMapping("/findAllConsult")
    public String findAllConsult(@RequestParam(value = "pageNum",defaultValue = "1")Integer pageNum,
                              @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize,Model model) {
        PageHelper.startPage(pageNum, pageSize);//设置数据库分页查询的范围
        List<Consult> consults = typeService.findAllConsults(pageNum,pageSize);//执行service层的方法
        PageInfo<Consult> pageInfo=new PageInfo<>(consults);
        System.out.println(pageInfo);
        model.addAttribute("consults",pageInfo);
        return "admin/showAllConsult";
    }
    @RequestMapping("/toAddConsult")
    public String toAddConsult() {
        return "admin/addConsult";
    }
    @RequestMapping(value = "/addConsult",method = RequestMethod.POST)
    public String addConsult(Consult consult) {
        int rows = typeService.addConsult(consult);
        if (rows > 0) {
            System.out.println("添加成功");
            return "redirect:findAllConsult";
        } else
            return "admin/addConsult";
    }

    @RequestMapping("/findConsultById/{id}")
    public String findConsultById(@PathVariable("id")String id, Model model) {
        Consult consult = typeService.findConsultById(id);
        model.addAttribute("consult", consult);
        return "admin/updateConsult";
    }

    @RequestMapping("/updateConsult")
    public String updateConsult(Consult consult){
        int rows=typeService.updateConsult(consult);
        return "redirect:findAllConsult";
    }
    @RequestMapping("/deleteConsult")
    public String deleteConsult(String id){
        typeService.deleteConsultById(id);
        return "redirect:findAllConsult";
    }

    @GetMapping("/findAllUser")
    public String findAllUser(@RequestParam(value = "pageNum",defaultValue = "1")Integer pageNum,
                                 @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize,Model model) {
        PageHelper.startPage(pageNum, pageSize);//设置数据库分页查询的范围
        User user=new User();
        user.setRoleId(1);
        List<User> users = typeService.findAllUser(pageNum,pageSize,user);//执行service层的方法
        System.out.println(users);
        PageInfo<User> pageInfo=new PageInfo<>(users);
        System.out.println(pageInfo);
        model.addAttribute("users",pageInfo);
        return "admin/showAllUser";
    }
    @RequestMapping("/userdownload")
    public ResponseEntity<byte[]> fileDownload(HttpServletRequest request, String filename) throws Exception{
        // 指定要下载的文件所在路径
        String path = "E:\\JavaWeb开发框架\\美食系统\\1\\food\\src\\main\\resources\\static\\images";
        // 创建该文件对象
        File file = new File(path+File.separator+filename);
        // 对文件名编码，防止中文文件乱码
        filename = this.getFilename(request, filename);
        // 设置响应头
        HttpHeaders headers = new HttpHeaders();
        // 通知浏览器以下载的方式打开文件
        headers.setContentDispositionFormData("attachment", filename);
        // 定义以流的形式下载返回文件数据
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        // 使用Sring MVC框架的ResponseEntity对象封装返回下载数据
        return new ResponseEntity<byte[]>(FileUtils.readFileToByteArray(file),
                headers, HttpStatus.OK);
    }

    /**
     * 根据浏览器的不同进行编码设置，返回编码后的文件名
     */
    public String getFilename(HttpServletRequest request,
                              String filename) throws Exception {
        // IE不同版本User-Agent中出现的关键词
        String[] IEBrowserKeyWords = {"MSIE", "Trident", "Edge"};
        // 获取请求头代理信息
        String userAgent = request.getHeader("User-Agent");
        for (String keyWord : IEBrowserKeyWords) {
            if (userAgent.contains(keyWord)) {
                //IE内核浏览器，统一为UTF-8编码显示
                return URLEncoder.encode(filename, StandardCharsets.UTF_8);
            }
        }
        //火狐等其它浏览器统一为ISO-8859-1编码显示
        return new String(filename.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1);
    }

    @RequestMapping("/deleteUser")
    public String deleteUser(String id){
        typeService.deleteUserById(id);//删除用户
        return "redirect:findAllUser";
    }

}
