package com.klef.fsadexam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    @Autowired
    SupplierRepository repo;

    @Override
    public void run(String... args) throws Exception {

        Supplier s = new Supplier();
        s.setName("ABC Suppliers");
        s.setDescription("Electronics Supplier");
        s.setStatus("Active");
        s.setDate(new Date());

        repo.save(s);

        Supplier sup = repo.findById(1).orElse(null);

        if(sup!=null){
            sup.setName("Updated Supplier");
            sup.setStatus("Inactive");
            repo.save(sup);
        }

        System.out.println("Insert and Update Completed");
    }
}