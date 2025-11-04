package top.llin.TodayMenu.controller;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.llin.TodayMenu.service.UserService;

@RestController
@RequestMapping("/user")
@Schema(description = "用户接口")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
}
