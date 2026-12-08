package model;

public class Custom {
    private String id;
    private String cusname;
    private String address;
    private String tel;
    private String fax;

    public Custom(String id, String cusname, String address, String tel, String fax) {
        this.id = id;
        this.cusname = cusname;
        this.address = address;
        this.tel = tel;
        this.fax = fax;
    }

    // Các hàm Getter
    public String getId() { return id; }
    public String getCusname() { return cusname; }
    public String getAddress() { return address; }
    public String getTel() { return tel; }
    public String getFax() { return fax; }

    @Override
    public String toString() {
        return id + " | " + cusname + " | " + address + " | " + tel + " | " + fax;
    }
}
