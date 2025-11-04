package top.llin.TodayMenu.service.Impl;

import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import top.llin.TodayMenu.entity.User;
import top.llin.TodayMenu.mapper.UserMapper;
import top.llin.TodayMenu.service.UserService;

import java.util.List;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
    @Resource
    private UserMapper usermapper;


    @Override
    public User selectOne(Integer id) {
        return usermapper.selectOne(id);
    }

    @Override
    public List selectAll() {
        return usermapper.selectAll();
    }
}
