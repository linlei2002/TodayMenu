package top.llin.TodayMenu.service;

import org.w3c.dom.stylesheets.LinkStyle;
import top.llin.TodayMenu.entity.User;

import java.util.List;

public interface UserService {

    User selectOne(Integer id);

    List<User> selectAll();
}
