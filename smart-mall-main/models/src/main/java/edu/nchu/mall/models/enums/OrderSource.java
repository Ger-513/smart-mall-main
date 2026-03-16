package edu.nchu.mall.models.enums;

import com.baomidou.mybatisplus.annotation.IEnum;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Schema(description = "订单来源")
public enum OrderSource implements IEnum<Integer> {
    PC(0),
    APP(1);

    private final int value;

    OrderSource(int value) {
        this.value = value;
    }

    @JsonValue
    @Override
    public Integer getValue() {
        return value;
    }
}
