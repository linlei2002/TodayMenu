package top.llin.TodayMenu.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTException;
import cn.hutool.jwt.JWTUtil;
import cn.hutool.jwt.JWTValidator;
import org.springframework.beans.factory.annotation.Value;

import java.util.HashMap;
import java.util.Map;

public class JwtUtils {

    @Value("${token.secret}")
    private static String secret;

    public static String generationToken(String username, String phone) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", username);
        payload.put("phone", phone);

        payload.put("iss", "server"); // 颁发者 (Issuer)
        payload.put("sub", username);             // 主题 (Subject)
        payload.put("exp", DateUtil.offsetMinute(DateUtil.date(), 30).getTime()); // 过期时间 (30分钟后)

        return JWTUtil.createToken(payload, secret.getBytes());
    }

    public static boolean verify(String token) throws JWTException {
        JWT jwt = JWTUtil.parseToken(token);
        if (!jwt.setKey(secret.getBytes()).verify()){
            throw new JWTException("token验证失败");
        }

        try {
            JWTValidator.of(jwt).validateDate();
        } catch (JWTException e){
            throw new JWTException("token已过期");
        }
        return true;
    }

}
