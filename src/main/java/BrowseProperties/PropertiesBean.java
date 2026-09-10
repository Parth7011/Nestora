package BrowseProperties;

import javafx.scene.image.Image;

public class PropertiesBean {
    private int rid;

    private String mobile;
    private String location;

    private double size;
    private double front;
    private double rear;
    private double leftside;
    private double rightside;

    private String direction;
    private String approvedby;

    private double price;

    private String status;

    private Image pic1;
    private byte[] picBytes;

    public PropertiesBean(int rid, String mobile, String location, double size, double front, double rear, double leftside, double rightside, String direction, String approvedby, double price, String status, Image pic1, byte[] picBytes) {
        this.rid = rid;
        this.mobile = mobile;
        this.location = location;
        this.size = size;
        this.front = front;
        this.rear = rear;
        this.leftside = leftside;
        this.rightside = rightside;
        this.direction = direction;
        this.approvedby = approvedby;
        this.price = price;
        this.status = status;
        this.pic1 = pic1;
        this.picBytes = picBytes;
    }

    public int getRid() {
        return rid;
    }

    public void setRid(int rid) {
        this.rid = rid;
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

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public double getFront() {
        return front;
    }

    public void setFront(double front) {
        this.front = front;
    }

    public double getRear() {
        return rear;
    }

    public void setRear(double rear) {
        this.rear = rear;
    }

    public double getLeftside() {
        return leftside;
    }

    public void setLeftside(double leftside) {
        this.leftside = leftside;
    }

    public double getRightside() {
        return rightside;
    }

    public void setRightside(double rightside) {
        this.rightside = rightside;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getApprovedby() {
        return approvedby;
    }

    public void setApprovedby(String approvedby) {
        this.approvedby = approvedby;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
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

    public byte[] getPicBytes() {
        return picBytes;
    }

    public void setPicBytes(byte[] picBytes) {
        this.picBytes = picBytes;
    }


}
