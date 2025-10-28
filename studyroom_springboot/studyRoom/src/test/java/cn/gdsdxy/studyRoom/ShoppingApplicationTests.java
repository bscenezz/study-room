package cn.gdsdxy.studyRoom;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.DigestUtils;

@SpringBootTest
class ShoppingApplicationTests {

    @Test
    void createMd5Password(){//通过MD5方法加密密码
        String password="123123";
        String md5Password= DigestUtils.md5DigestAsHex(password.getBytes());
        System.out.println(md5Password);
    }

}
