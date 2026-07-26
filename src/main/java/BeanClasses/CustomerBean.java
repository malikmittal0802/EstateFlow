package BeanClasses;
import javafx.scene.image.Image;


public class CustomerBean
{
    String name,mobile,type,email,address,city;
    Image pic;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Image getPic() {
        return pic;
    }

    public void setPic(Image pic) {
        this.pic = pic;
    }

    public CustomerBean(String name, String mobile, String type, String email, String address, String city, Image pic) {
        this.name = name;
        this.mobile = mobile;
        this.type = type;
        this.email = email;
        this.address = address;
        this.city = city;
        this.pic = pic;
    }
}
