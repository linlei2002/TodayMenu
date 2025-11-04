package top.llin.TodayMenu.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class User {
    @Schema(description ="主键id")
    private Integer id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "用户密码")
    private String password;
}
