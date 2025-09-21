package com.example.SpringShedular.Repository;

import com.example.SpringShedular.Model.BankModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Bankrepo extends JpaRepository<BankModel,Integer> {
}
