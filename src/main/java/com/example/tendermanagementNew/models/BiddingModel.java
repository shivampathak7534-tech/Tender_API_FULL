package com.example.tendermanagementNew.models;

import jakarta.persistence.*;

@Entity
public class BiddingModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(unique = true)
    private Integer biddingId;
    private final String projectName = "Metro Phase V 2024";
    private Double bidAmount;
    private Double yearToComplete;
    private String dateofBidding;
    private String status = "pending";

//    @OneToOne
//    @JoinColumn(name = "bidderuserid" , referencedColumnName = "userid")
    private Integer bidderId;

    public BiddingModel() {
    }

    public BiddingModel(Integer id, Integer biddingId, Double bidAmount, Double yearToComplete, String dateofBidding, String status, Integer bidderId) {
        this.id = id;
        this.biddingId = biddingId;
        this.bidAmount = bidAmount;
        this.yearToComplete = yearToComplete;
        this.dateofBidding = dateofBidding;
        this.status = status;
        this.bidderId = bidderId;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getBiddingId() {
        return biddingId;
    }

    public void setBiddingId(Integer biddingId) {
        this.biddingId = biddingId;
    }

    public String getProjectName() {
        return projectName;
    }

    public Double getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(Double bidAmount) {
        this.bidAmount = bidAmount;
    }

    public Double getYearToComplete() {
        return yearToComplete;
    }

    public void setYearToComplete(Double yearToComplete) {
        this.yearToComplete = yearToComplete;
    }

    public String getDateofBidding() {
        return dateofBidding;
    }

    public void setDateofBidding(String dateofBidding) {
        this.dateofBidding = dateofBidding;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getBidderId() {
        return bidderId;
    }

    public void setBidderId(Integer bidderId) {
        this.bidderId = bidderId;
    }

    @Override
    public String toString() {
        return "BiddingModel{" +
                "id=" + id +
                ", biddingId=" + biddingId +
                ", projectName='" + projectName + '\'' +
                ", bidAmount=" + bidAmount +
                ", yearToComplete=" + yearToComplete +
                ", dateofBidding='" + dateofBidding + '\'' +
                ", status='" + status + '\'' +
                ", bidderId=" + bidderId +
                '}';
    }
}
