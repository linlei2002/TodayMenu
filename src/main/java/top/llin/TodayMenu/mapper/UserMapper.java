package top.llin.TodayMenu.mapper;

import org.apache.ibatis.annotations.Mapper;
import top.llin.TodayMenu.entity.User;

import java.util.List;
@Mapper
public interface UserMapper {

    User selectOne(Integer id);

    List<User> selectAll();
}
