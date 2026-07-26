package BeanClasses;

import javafx.scene.image.Image;

public class PropertyBean {
    String pid,name,mobile,location,area,city,size,facing,propertyType,constructionType,approvedBy,expectedPrice,status;
    Image pic1;

    public PropertyBean(String pid, String name, String mobile, String location, String area, String city, String size, String facing, String propertyType, String constructionType, String approvedBy, String expectedPrice, String status, Image pic1) {
        this.pid = pid;
        this.name = name;
        this.mobile = mobile;
        this.location = location;
        this.area = area;
        this.city = city;
        this.size = size;
        this.facing = facing;
        this.propertyType = propertyType;
        this.constructionType = constructionType;
        this.approvedBy = approvedBy;
        this.expectedPrice = expectedPrice;
        this.status = status;
        this.pic1 = pic1;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getFacing() {
        return facing;
    }

    public void setFacing(String facing) {
        this.facing = facing;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getConstructionType() {
        return constructionType;
    }

    public void setConstructionType(String constructionType) {
        this.constructionType = constructionType;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getExpectedPrice() {
        return expectedPrice;
    }

    public void setExpectedPrice(String expectedPrice) {
        this.expectedPrice = expectedPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Image getPic1() {
        return pic1;
    }

    public void setPic1(Image pic1) {
        this.pic1 = pic1;
    }
}
