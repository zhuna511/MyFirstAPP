package com.example.myapplication2;

public class RateItem {
    private int id;
    private String cname;
    private String cval;

    public RateItem() {
        super();
        cname = "";
        cval = "";
    }

    public RateItem(String cname,String cval) {
        super();
        this.cname =cname;
        this.cval = cval;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getCname() {
        return cname;
    }

    public String getCval() {
        return cval;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public void setCval(String cval) {
        this.cval = cval;
    }
}
