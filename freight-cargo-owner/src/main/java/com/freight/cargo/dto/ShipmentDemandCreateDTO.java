package com.freight.cargo.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ShipmentDemandCreateDTO {

    @NotNull(message = "货主ID不能为空")
    private Long cargoOwnerId;

    @NotNull(message = "货物类型不能为空")
    private Integer cargoType;

    @NotBlank(message = "货物名称不能为空")
    private String cargoName;

    @NotNull(message = "总重量不能为空")
    @DecimalMin(value = "0.01", message = "总重量必须大于0")
    private BigDecimal totalWeight;

    @NotNull(message = "总体积不能为空")
    @DecimalMin(value = "0.01", message = "总体积必须大于0")
    private BigDecimal totalVolume;

    @Min(value = 1, message = "件数至少为1")
    private Integer packageCount;

    @Valid
    private List<CargoItemDTO> cargoItems;

    @NotBlank(message = "装货地址不能为空")
    private String loadingAddress;

    private String loadingProvince;
    private String loadingCity;
    private String loadingDistrict;

    @NotNull(message = "装货纬度不能为空")
    private BigDecimal loadingLat;

    @NotNull(message = "装货经度不能为空")
    private BigDecimal loadingLon;

    private String loadingContact;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "装货联系电话格式错误")
    private String loadingPhone;

    @NotNull(message = "装货开始时间不能为空")
    private LocalDateTime loadingTimeStart;

    private LocalDateTime loadingTimeEnd;

    @NotBlank(message = "卸货地址不能为空")
    private String unloadingAddress;

    private String unloadingProvince;
    private String unloadingCity;
    private String unloadingDistrict;

    @NotNull(message = "卸货纬度不能为空")
    private BigDecimal unloadingLat;

    @NotNull(message = "卸货经度不能为空")
    private BigDecimal unloadingLon;

    private String unloadingContact;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "卸货联系电话格式错误")
    private String unloadingPhone;

    @NotNull(message = "送达时效不能为空")
    private LocalDateTime deliveryDeadline;

    private Integer expectedVehicleType;

    @Min(value = 1, message = "车辆数量至少为1")
    private Integer vehicleCount = 1;

    private BigDecimal budgetPrice;

    private String priceType;

    private Boolean insuranceRequired;

    private BigDecimal insuredAmount;

    private String remark;

    @Data
    public static class CargoItemDTO {
        private String cargoName;
        private Integer cargoType;
        private BigDecimal weight;
        private BigDecimal volume;
        private Integer quantity;
        private String unit;
        private BigDecimal declaredValue;
        private String packaging;
        private String specifications;
        private String remark;
    }
}
