package com.bootcamp.core.core.dto;

public class MagentoProduct {

    private String sku;
    private String name;
    private Double price;
    private String type;
    private String description;
    private Boolean bootcamp_highlight;
    private String tech_stack;
    private String image_url;

    public MagentoProduct() {}

    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Boolean getBootcamp_highlight() { return bootcamp_highlight; }
    public void setBootcamp_highlight(Boolean bootcamp_highlight) { this.bootcamp_highlight = bootcamp_highlight; }

    public String getTech_stack() { return tech_stack; }
    public void setTech_stack(String tech_stack) { this.tech_stack = tech_stack; }

    public String getImage_url() { return image_url; }
    public void setImage_url(String image_url) { this.image_url = image_url; }
}