package BrowseDeals;

public class DealsBean {

    private int rid;

    private String seller;
    private String sellerContact;

    private String buyer;
    private String buyerContact;

    private double finalAmt;
    private double downPmt;

    private double totalCom;
    private double adv;
    private double bal;

    private String dtOfDeal;
    private String dtOfReg;

    private String status;

    public DealsBean(int rid, String seller, String sellerContact, String buyer, String buyerContact, double finalAmt, double downPmt, double totalCom, double adv, double bal, String dtOfDeal, String dtOfReg, String status) {
        this.rid = rid;
        this.seller = seller;
        this.sellerContact = sellerContact;
        this.buyer = buyer;
        this.buyerContact = buyerContact;
        this.finalAmt = finalAmt;
        this.downPmt = downPmt;
        this.totalCom = totalCom;
        this.adv = adv;
        this.bal = bal;
        this.dtOfDeal = dtOfDeal;
        this.dtOfReg = dtOfReg;
        this.status = status;
    }

    public int getRid() {
        return rid;
    }

    public void setRid(int rid) {
        this.rid = rid;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public String getSellerContact() {
        return sellerContact;
    }

    public void setSellerContact(String sellerContact) {
        this.sellerContact = sellerContact;
    }

    public String getBuyer() {
        return buyer;
    }

    public void setBuyer(String buyer) {
        this.buyer = buyer;
    }

    public String getBuyerContact() {
        return buyerContact;
    }

    public void setBuyerContact(String buyerContact) {
        this.buyerContact = buyerContact;
    }

    public double getFinalAmt() {
        return finalAmt;
    }

    public void setFinalAmt(double finalAmt) {
        this.finalAmt = finalAmt;
    }

    public double getDownPmt() {
        return downPmt;
    }

    public void setDownPmt(double downPmt) {
        this.downPmt = downPmt;
    }

    public double getTotalCom() {
        return totalCom;
    }

    public void setTotalCom(double totalCom) {
        this.totalCom = totalCom;
    }

    public double getAdv() {
        return adv;
    }

    public void setAdv(double adv) {
        this.adv = adv;
    }

    public double getBal() {
        return bal;
    }

    public void setBal(double bal) {
        this.bal = bal;
    }

    public String getDtOfDeal() {
        return dtOfDeal;
    }

    public void setDtOfDeal(String dtOfDeal) {
        this.dtOfDeal = dtOfDeal;
    }

    public String getDtOfReg() {
        return dtOfReg;
    }

    public void setDtOfReg(String dtOfReg) {
        this.dtOfReg = dtOfReg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



}
