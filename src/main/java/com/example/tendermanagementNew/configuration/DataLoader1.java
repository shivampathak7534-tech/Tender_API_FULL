package com.example.tendermanagementNew.configuration;

import com.example.tendermanagementNew.models.RoleModel;
import com.example.tendermanagementNew.models.UserModel;
import com.example.tendermanagementNew.repository.RoleRepository;
import com.example.tendermanagementNew.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader1 implements ApplicationRunner {
    @Autowired
    RoleRepository roleRepository;
    @Autowired
    UserRepository userRepo;

    @Override
    public void run(ApplicationArguments args) throws Exception{
//        roleRepository.save((new RoleModel("BIDDER")));
//        roleRepository.save((new RoleModel("APPROVER")));
        RoleModel bidderRole = roleRepository.save(new RoleModel("BIDDER"));
        RoleModel approverRole = roleRepository.save(new RoleModel("APPROVER"));

//        userRepo.save(new UserModel(1 , "bidder1" , "companyOne" , "bidderemail@gmail.com" , "bidder123$" , new RoleModel(1)));
        // Save user with the RoleModel object
        UserModel bidderUser = new UserModel(
                null, // JPA will auto-generate ID
                "bidder1",
                "companyOne",
                "bidderemail@gmail.com",
                "bidder123$",
                bidderRole // pass the managed entity
        );
        UserModel bidderUser2 = new UserModel(
                null, // JPA will auto-generate ID
                "bidder2",
                "companyTwo",
                "bidderemail2@gmail.com",
                "bidder789$",
                bidderRole // pass the managed entity
        );
        UserModel bidderUser3 = new UserModel(
                null, // JPA will auto-generate ID
                "defaultCompany",
                "defaultCompany",
                "approval@gmail.com",
                "approver123$",
                approverRole // pass the managed entity
        );
        userRepo.save(bidderUser);
        userRepo.save(bidderUser2);
        userRepo.save(bidderUser3);
    }
}
