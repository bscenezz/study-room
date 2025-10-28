package cn.gdsdxy.studyRoom.controller;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.User;
import cn.gdsdxy.studyRoom.entity.VSeats;
import cn.gdsdxy.studyRoom.service.SeatService;
import cn.gdsdxy.studyRoom.service.UserService;
import cn.gdsdxy.studyRoom.service.VSeatsService;
import cn.gdsdxy.studyRoom.util.FwResult;
import cn.gdsdxy.studyRoom.vo.LoginVo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/api/login")
    @Operation(summary = "用户登录",description = "需要提供登录的用户名和密码")
    public FwResult login(@RequestBody LoginVo loginVo){
        System.out.println(loginVo);
        return userService.login(loginVo);
    }
    @PostMapping("/api/logout")
    @Operation(summary = "用户注销")
    public FwResult logout(HttpServletRequest request){
        return  userService.logout(request);
    }
    @PostMapping("/api/register")
    @Operation(summary = "用户注册")
    public FwResult register(@RequestBody User user){
        return   userService.register(user);
    }


}