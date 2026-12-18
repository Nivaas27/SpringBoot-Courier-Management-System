package com.spring.courier;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Courier {
    @Id
    private Integer trackingid ;
    private String  sname;
    private String  rname;
    private String  pickaddress;
    private String  deliveryaddress;
    private Integer parcelweight;
    private String  deliverystatus;
    public Courier(){

    }

    public Courier(Integer trackingid,String sname,String rname,String pickaddress,String deliveryaddress,Integer parcelweight,String deliverystatus){
        this.trackingid = trackingid;
        this.sname = sname;
        this.rname=rname;
        this.pickaddress=pickaddress;
        this.deliveryaddress=deliveryaddress;
        this.parcelweight=parcelweight;
        this.deliverystatus=deliverystatus;

    }

    public Integer getTrackingid() {
        return trackingid;
    }

    public void setTrackingid(Integer trackingid) {
        this.trackingid = trackingid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getRname() {
        return rname;
    }

    public void setRname(String rname) {
        this.rname = rname;
    }

    public String getPickaddress() {
        return pickaddress;
    }

    public void setPickaddress(String pickaddress) {
        this.pickaddress = pickaddress;
    }

    public String getDeliveryaddress() {
        return deliveryaddress;
    }

    public void setDeliveryaddress(String deliveryaddress) {
        this.deliveryaddress = deliveryaddress;
    }

    public Integer getParcelweight() {
        return parcelweight;
    }

    public void setParcelweight(Integer parcelweight) {
        this.parcelweight = parcelweight;
    }

    public String getDeliverystatus() {
        return deliverystatus;
    }

    public void setDeliverystatus(String deliverystatus) {
        this.deliverystatus = deliverystatus;
    }
}
