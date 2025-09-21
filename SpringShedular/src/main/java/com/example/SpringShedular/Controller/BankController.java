package com.example.SpringShedular.Controller;

import com.example.SpringShedular.Model.BankModel;
import com.example.SpringShedular.Repository.Bankrepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class BankController {


    @Autowired
    Bankrepo bankrepo;

    @Transactional
    @Scheduled(fixedRate = 10000)
    public void heartBeat() {
        LocalDateTime now = LocalDateTime.now();
        BankModel bankModel = new BankModel();
        bankModel.setStartDate(now);
        bankModel.setName("Steve_kalix");
        bankModel.setEmail("stevekalix123@gmail.com");
        bankModel.setPassword("stevekalix123");

        try {
            bankModel.setStatus("Active");
            bankModel.setEndDate(now);
        } catch (Exception e) {
            bankModel.setStatus("Inactive");
            bankModel.setEndDate(now);
        }
        bankrepo.save(bankModel);
        System.out.println(bankModel.getEmail() +"__"+bankModel.getPassword()+"__"+bankModel.getStartDate()+"__"+bankModel.getEndDate()+"__"+bankModel.getStatus()+"__"+bankModel.getName()+"__"+bankModel.getId());
    }

}
