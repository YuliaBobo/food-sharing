//src/main/java/com/example/food/controller/UserController.java
package com.example.food.controller;

import com.example.food.pojo.Food;
import com.example.food.pojo.Type;
import com.example.food.pojo.User;
import com.example.food.service.FoodService;
import com.example.food.service.TypeService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private FoodService foodService;
    @Autowired
    private TypeService typeService;

    @RequestMapping("/toUser")
    public String toUser(){
        return "user/user";
    }//用户登录成功后跳转到用户专属主页

    @RequestMapping ("/findAllFood")
    public String findAllFood(@RequestParam(value = "pageNum",defaultValue = "1")Integer pageNum,
                              @RequestParam(value = "pageSize",defaultValue = "5")Integer pageSize,String account,Model model) {
        PageHelper.startPage(pageNum, pageSize);//启动分页查询，在查询数据库时动态地加上 LIMIT 语句进行分页
        List<Food> foods = foodService.findAllFoods(pageNum,pageSize,account);
        System.out.println(foods);
        PageInfo<Food> pageInfo=new PageInfo<>(foods);//封装分页数据
        model.addAttribute("foods", pageInfo);//将分页后的数据传递到前端
        return "user/showAllFood"; //return "user/showAllFood": 返回 Thymeleaf 视图
    }
    // 使用 MyBatis 执行查询操作。查询结果通过 PageInfo 封装，


    @RequestMapping("/download")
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

    //用户通过前端表单填写美食信息并上传图片,数据会以 POST 请求的形式提交到后端。
    //后端接收表单数据，保存美食信息，包括图片，将图片存储在指定路径。
    //后端将数据存入数据库

    @RequestMapping("/toAdd")//处理显示添加美食信息页面的请求。
    public String toAdd(Model model) {
        List<Type> typenames = typeService.findTypeName();//调用 TypeService 服务层的 findTypeName() 方法
        model.addAttribute("tn", typenames);//将从服务层获取到的美食类型数据 typenames 添加到 Model 对象中
        return "user/addFood";
    }
    @RequestMapping(value = "/addFood",method = RequestMethod.POST)
    public String addFood(Food food, MultipartFile img1) {
        String imgFilename="";
        //设置上传文件的保存地址目录
        String path="E:\\JavaWeb开发框架\\美食系统\\1\\food\\src\\main\\resources\\static\\images";
        File filePath = new File(path);
        // 如果保存文件的地址不存在，就先创建目录
        if (!filePath.exists()) {//检查保存路径是否存在，不存在则创建目录（file类的方法）
            filePath.mkdirs();
        }
        System.out.println(img1);
        if (!img1.isEmpty()){//判断是否有上传的文件
            imgFilename = img1.getOriginalFilename();//获取上传文件的原始文件名
//            String newFilename2 = UUID.randomUUID() + "_"+imgFilename;
            try {
                // 使用MultipartFile接口的方法完成文件上传到指定位置
                img1.transferTo(new File(path +File.separator + imgFilename));//文件保存到指定路径
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        food.setImg(imgFilename);
        food.setInform(null);
        food.setFcheck(0);//初始状态：未审核
        System.out.println(food);
        int rows = foodService.addFood(food);//将美食信息保存到数据库。
        if (rows > 0) {
            System.out.println("添加成功");
            String url="redirect:findAllFood?account="+food.getAccount();
            return url;
        } else
            return "user/addFood";
    }

    @RequestMapping("/findFoodById/{id}")
    public String findFoodById(@PathVariable("id")String id, Model model) {
        List<Type> typenames = typeService.findTypeName();
        model.addAttribute("tn", typenames);
        Food food = foodService.findFoodById(id);
        model.addAttribute("food", food);
        return "user/updateFood";
    }
    @RequestMapping("/updateFood")
    public String updateFood(Food food,MultipartFile img1,Model model){
        String imgFilename1="";
        //设置上传文件的保存地址目录
        String path="E:\\JavaWeb开发框架\\美食系统\\1\\food\\src\\main\\resources\\static\\images";
        File filePath = new File(path);
        // 如果保存文件的地址不存在，就先创建目录
        if (!filePath.exists()) {
            filePath.mkdirs();
        }
        System.out.println(img1);
        if (!img1.isEmpty()){
            imgFilename1 = img1.getOriginalFilename();
//            String newFilename2 = UUID.randomUUID() + "_"+imgFilename;
            try {
                // 使用MultipartFile接口的方法完成文件上传到指定位置
                img1.transferTo(new File(path +File.separator + imgFilename1));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        food.setImg(imgFilename1);//设置上传图片的文件名（在数据库中存储文件名）
        String url="redirect:findAllFood?account="+food.getAccount();
        int rows=foodService.updateFood(food);
        return url;
    }

    @RequestMapping("/deleteFood")
    public String deleteFood(String id,Model model){
        String url="redirect:findAllFood?account="+foodService.findFoodById(id).getAccount();
        foodService.deleteFoodById(id);
        return url;
    }
    @GetMapping("/findUser")
    public String findAllUser(String account,Model model) {
        User user=foodService.findAllUser(account);
        System.out.println(user);
        model.addAttribute("users", user);
        return "user/showUser";
    }
    @GetMapping("/findUserByAcc")
    public String findAllUserByAcc(String account,Model model) {
        User user=foodService.findAllUser(account);
        System.out.println(user);
        model.addAttribute("users", user);
        return "user/updateUser";
    }

    @RequestMapping("/updateUserByAcc")
    public String updateUser(User user,Model model){
        int rows=foodService.updateUser(user);
        String url="redirect:findUser?account="+user.getAccount();
        return url;
    }

    @RequestMapping("/toUpdatePassword")
    public String toupdatePassword(){
        return "user/updatePassword";
    }
    @RequestMapping("/updatePassword")
    public String updatePassword(String account,String password, String newpassword,String surepassword){
        User user=foodService.findPassword(account,password);
        if (user!=null){
            String acc=user.getAccount();
            if (Objects.equals(newpassword, surepassword)){
                User user1=new User();
                user1.  setPassword(surepassword);
                user1.setAccount(acc);
                foodService.updatePassword(user1);
            }
        }
        return "redirect:/";    }

}
