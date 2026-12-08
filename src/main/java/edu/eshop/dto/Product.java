package edu.eshop.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Product {
    private Integer id;
    private String title;
    private String brand;
    private String color;
    private Double price;
    private Integer qty;
}
