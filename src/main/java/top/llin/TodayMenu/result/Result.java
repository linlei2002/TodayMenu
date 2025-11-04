package top.llin.TodayMenu.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import top.llin.TodayMenu.enums.ErrorCode;

@Data
@Schema(description = "返回结果")
public class Result<T> {
    @Schema(description = "返回码0表示成功,其他值表示失败")
    private Integer code = 0;

    @Schema(description = "返回信息")
    private String message = "success";

    @Schema(description = "返回数据")
    private T data;

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    public static <T> Result<T> error(){
        return error(ErrorCode.INTERNAL_SERVER_ERROR);
    }

    public static <T> Result<T> error(String message) {
        return error(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), message);
    }
    public static <T> Result<T> error(ErrorCode responseCode) {
        return error(responseCode.getCode(), responseCode.getMessage());
    }

    public static <T> Result<T> error(int code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
