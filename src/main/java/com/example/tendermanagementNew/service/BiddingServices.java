package com.example.tendermanagementNew.service;

import com.example.tendermanagementNew.config.JwtUtility;
import com.example.tendermanagementNew.models.BiddingModel;
import com.example.tendermanagementNew.models.UserModel;
import com.example.tendermanagementNew.repository.BiddingRepository;
import com.example.tendermanagementNew.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class BiddingServices {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private BiddingRepository biddingRepository;

    @Autowired
    private JwtUtility jwtUtility;

    @Autowired
    private UserServices userServices;

    public ResponseEntity<Object> postBidding(BiddingModel biddingModel){
      try{
          String email = jwtUtility.getUserFromContext();
          UserModel user = userServices.getUserByEmail(email);

          if(!"BIDDER".equals(user.getRoleModel().getRolename())){
              return new ResponseEntity<>("Forbidden" , HttpStatus.FORBIDDEN);
          }
          biddingModel.setBiddingId(user.getId());
          biddingModel.setDateofBidding(new SimpleDateFormat("dd/MM/yyyy").format(new Date()));
          biddingRepository.save(biddingModel);
          return new ResponseEntity<>(biddingRepository.save(biddingModel) , HttpStatus.CREATED);
      }catch (Exception e){
          return new ResponseEntity<>("Bad request" , HttpStatus.BAD_REQUEST);
      }
    }

    public ResponseEntity<Object> getBidding(double bidAmount){
        List<BiddingModel> biddingModelList = biddingRepository.findByBidAmountGreaterThan(bidAmount);
        if(biddingModelList.isEmpty()){
            return new ResponseEntity<>("No data available" , HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(biddingModelList , HttpStatus.OK);
    }

    public ResponseEntity<Object> updateBidding(int id , BiddingModel biddingModel){
        try{
            // Fetch existing bidding
            BiddingModel existingBidding = biddingRepository.findById(id).orElse(null);
            if (existingBidding == null) {
                return new ResponseEntity<>("Not found", HttpStatus.BAD_REQUEST);
            }
            //get authenticated user
            String email = jwtUtility.getUserFromContext();
            UserModel user = userServices.getUserByEmail(email);
            // Only APPROVER can update
            if(!"APPROVER".equals(user.getRoleModel().getRolename())){
                return new ResponseEntity<>("You dont have permission" , HttpStatus.FORBIDDEN);
            }

            //update only the status field (as per request)
            existingBidding.setStatus(biddingModel.getStatus());
            biddingRepository.save(existingBidding);
            return new ResponseEntity<>(existingBidding, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("Bad request", HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<Object> deleteBidding(int id){
        try{
            BiddingModel bidding = biddingRepository.findById(id).orElse(null);
            if(bidding==null){
                return new ResponseEntity<>("Not found" , HttpStatus.BAD_REQUEST);
            }
            String email = jwtUtility.getUserFromContext();
            UserModel user = userServices.getUserByEmail(email);

            // Only APPROVER or creator can delete
            if("APPROVER".equals(user.getRoleModel().getRolename()) && bidding.getBiddingId()!=user.getId()){
                return new ResponseEntity<>("You don't have permission", HttpStatus.FORBIDDEN);
            }
            else{
                biddingRepository.delete(bidding);
                return new ResponseEntity<>("Deleted successfully", HttpStatus.NO_CONTENT);
            }
        }catch (Exception e){
            return new ResponseEntity<>("Bad request", HttpStatus.BAD_REQUEST);
        }
    }
}
