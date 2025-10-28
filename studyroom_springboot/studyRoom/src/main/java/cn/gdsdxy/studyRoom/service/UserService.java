package cn.gdsdxy.studyRoom.service;

import cn.gdsdxy.studyRoom.entity.Seats;
import cn.gdsdxy.studyRoom.entity.User;
import cn.gdsdxy.studyRoom.repository.SeatRepository;
import cn.gdsdxy.studyRoom.repository.UserRepository;
import cn.gdsdxy.studyRoom.util.FwResult;
import cn.gdsdxy.studyRoom.util.JwtConstant;
import cn.gdsdxy.studyRoom.util.JwtUtil;
import cn.gdsdxy.studyRoom.vo.LoginVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    RedisTemplate redisTemplate;

    /**
     * 用来判断前端输入的用户名密码正确
     * @param loginVo
     * **/
    public FwResult login(LoginVo loginVo){
        //以用户名(顾客名称)进行查找，即以username列进行查找
//        Reader reader = readerMapper.selectById(loginVo.getUsername());
        //设置查询条件
        QueryWrapper<User> wrapper=new QueryWrapper<>();
        wrapper.eq("username",loginVo.getUsername());
        List<User> customers = userRepository.selectList(wrapper);

        if(customers.size()==0){//说明该用户在数据表中不存在
            return FwResult.failed("用户名不存在");

        }else{//说明该用户在数据表中存在
            //判断数据查询后的密码是不是跟前端传递过来的密码一致
            String password=loginVo.getPassword();//获取登录窗口输入的密码
            String md5Password= DigestUtils.md5DigestAsHex(password.getBytes());//对用户输入的密码进行Md5加密，得到加密后的密码
            //判断上述查询后得到的用户的密码是否跟前端输入的密码是否一致
            if(customers.get(0).getPassword().equals(md5Password)){
                String token = JwtUtil.createToken();//生成token
                Long useId=customers.get(0).getId();
                //利用redis设置token的有效时间，有效时间为20分钟
                redisTemplate.opsForValue().set(token,customers.get(0),20, TimeUnit.MINUTES);//特别注意：这里是以token作为键
                return FwResult.ok(token,"用户名密码正确");//将token和“用户名密码正确”的消息传回前端
            }else{
                return FwResult.failedMsg("密码错误");
            }
        }
    }
    /**
     * 用户注销操作
     * @return
     * ***/
    public FwResult logout(HttpServletRequest request){
        /* 获取header中的token信息 */
        String token = request.getHeader(JwtConstant.HEADER_NAME);
        redisTemplate.delete(token);
        return FwResult.okMsg("注销成功");
    }


    /**
     * 用户注册操作
     *
     * **/
    public FwResult register(User user){
        //注意：在本项目中，Customer表中的username是不能重复的
        //以用户名(顾客名称)进行查找，如果该用户名在数据表中存在，则不能注册
        //设置查询条件
        QueryWrapper<User> wrapper=new QueryWrapper<>();
        wrapper.eq("username",user.getUsername());
        List<User> users = userRepository.selectList(wrapper);
        if(users.size()==0){//说明该用户在数据表中不存在,可以进行用户注册操作（即数据添加操作）
            //先把customer对象中的密码改为密文的密码
            String username=user.getUsername();
            String password=user.getPassword();//获取登录窗口输入的密码
            String nickname=user.getNickname();
            String phone=user.getPhone();
            String email=user.getEmail();
            Date birthdate=user.getBirthdate();
            String address=user.getAddress();
            String md5Password= DigestUtils.md5DigestAsHex(password.getBytes());//对用户输入的密码进行Md5加密，得到加密后的密码
            user.setPassword(md5Password);
            user.setNickname(nickname);
            user.setPhone(phone);
            user.setUsername(username);
            user.setEmail(email);
            user.setBirthdate(birthdate);
            user.setAddress(address);


            userRepository.insert(user);

            String token = JwtUtil.createToken();//生成token
            //利用redis设置token的有效时间，有效时间为20分钟
            redisTemplate.opsForValue().set(token,user,20, TimeUnit.MINUTES);//特别注意：这里是以token作为键
            return FwResult.ok(token,"注册成功");//将token和“注册成功”的消息传回前端

        }else {//说明该用户在数据表中存在
            return FwResult.failedMsg("该用户名已经在系统中存在，请重新设置用户名");
        }
    }
}