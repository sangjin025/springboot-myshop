package com.example.myShop.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ItemDto {

    private String itemName;
    private String itemDetail;
    private Integer price;
    private LocalDateTime regTime;
}