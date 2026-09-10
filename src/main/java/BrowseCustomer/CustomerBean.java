package BrowseCustomer;

import javafx.scene.image.Image;

public class CustomerBean {

    private String cname;
    private String mobile;
    private String address;
    private String city;
    private String email;
    private String ctype;
    private String doe;
    private Image pic, acard;
    private byte[] picBytes;
    private byte[] acardBytes;

    public CustomerBean(String cname, String mobile, String address, String city, String email, String ctype, String doe, Image pic, Image acard, byte[] picBytes, byte[] acardBytes) {
        this.cname = cname;
        this.mobile = mobile;
        this.address = address;
        this.city = city;
        this.email = email;
        this.ctype = ctype;
        this.doe = doe;
        this.pic = pic;
        this.acard = acard;
        this.picBytes = picBytes;
        this.acardBytes = acardBytes;
    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCtype() {
        return ctype;
    }

    public void setCtype(String ctype) {
        this.ctype = ctype;
    }

    public String getDoe() {
        return doe;
    }

    public void setDoe(String doe) {
        this.doe = doe;
    }

    public Image getPic() {
        return pic;
    }

    public void setPic(Image pic) {
        this.pic = pic;
    }

    public Image getAcard() {
        return acard;
    }

    public void setAcard(Image acard) {
        this.acard = acard;
    }

    public byte[] getPicBytes() {
        return picBytes;
    }

    public void setPicBytes(byte[] picBytes) {
        this.picBytes = picBytes;
    }

    public byte[] getAcardBytes() {
        return acardBytes;
    }

    public void setAcardBytes(byte[] acardBytes) {
        this.acardBytes = acardBytes;
    }
}
