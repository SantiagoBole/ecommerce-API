package com.santiagobole.ecommerce_api.model;

import java.math.BigDecimal;
//Patch requests as classes makes them easier to handle
public class ProductPatchRequest {


        private String name;
        private String description;
        private BigDecimal price;
        private String category;
        private Integer stock;


        //getters y setters of the values to be
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
        public String getDescription() {
            return description;
        }
        public void setDescription(String description) {
            this.description = description;
        }
        public BigDecimal getPrice() {
            return price;
        }
        public void setPrice(BigDecimal price) {
            this.price = price;
        }
        public String getCategory() {
            return category;
        }
        public void setCategory(String category) {
            this.category = category;
        }
        public Integer getStock() {
            return stock;
        }
        public void setStock(Integer stock) {
            this.stock = stock;
        }



}
