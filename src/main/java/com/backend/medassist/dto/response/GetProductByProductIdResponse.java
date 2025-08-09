package com.backend.medassist.dto.response;

public class GetProductByProductIdResponse {
    private String productname;
    private String uses;
    private String sideeffects;
    private String imageurl;
    private String manufacturer;

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getUses() {
        return uses;
    }

    public void setUses(String uses) {
        this.uses = uses;
    }

    public String getSideeffects() {
        return sideeffects;
    }

    public void setSideeffects(String sideeffects) {
        this.sideeffects = sideeffects;
    }

    public String getImageurl() {
        return imageurl;
    }

    public void setImageurl(String imageurl) {
        this.imageurl = imageurl;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public GetProductByProductIdResponse(String productname, String uses, String sideeffects, String imageurl, String manufacturer) {
        this.productname = productname;
        this.uses = uses;
        this.sideeffects = sideeffects;
        this.imageurl = imageurl;
        this.manufacturer = manufacturer;
    }

    public GetProductByProductIdResponse() {

    }
}
