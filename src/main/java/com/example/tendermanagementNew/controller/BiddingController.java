package com.example.tendermanagementNew.controller;

import com.example.tendermanagementNew.models.BiddingModel;
import com.example.tendermanagementNew.service.BiddingServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bidding")
public class BiddingController {
    @Autowired
    private BiddingServices biddingServices;

    @PostMapping("/add")
    public ResponseEntity<Object> postBidding( @RequestBody  BiddingModel biddingModel){
        return biddingServices.postBidding(biddingModel);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> getBidding(@RequestParam double bidAmount){
        return biddingServices.getBidding(bidAmount);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Object> updateBidding(@PathVariable int id , @RequestBody BiddingModel biddingModel){
        return biddingServices.updateBidding(id , biddingModel);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteBidding(@PathVariable int id){
        return biddingServices.deleteBidding(id);
    }
}
