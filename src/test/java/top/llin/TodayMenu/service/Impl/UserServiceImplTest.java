package top.llin.TodayMenu.service.Impl;

import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import top.llin.TodayMenu.entity.User;
import top.llin.TodayMenu.service.UserService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
class UserServiceImplTest {
    @Resource
    private UserService userService;
    @Test
    public void selectOne(){
        User user = userService.selectOne(2);
        log.info("用户信息：{}",user);
    }

    @Test
    public void selectAll(){
        List<User> users = userService.selectAll();
        log.info("用户信息：{}",users);
    }

}