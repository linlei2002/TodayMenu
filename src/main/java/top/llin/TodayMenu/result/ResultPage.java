package top.llin.TodayMenu.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "分页结果")
public class ResultPage<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "总记录数")
    private int total;

    @Schema(description = "列表数据")
    private List<T> list;

    /**
     * 分页
     * @param total 总记录数
     * @param list  列表数据
     */
    public ResultPage(int total, List<T> list) {
        this.total = total;
        this.list = list;
    }

}
