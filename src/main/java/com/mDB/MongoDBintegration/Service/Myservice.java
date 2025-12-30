package com.mDB.MongoDBintegration.Service;

import com.mDB.MongoDBintegration.Dao.Repo;
import com.mDB.MongoDBintegration.Pojo.Mypojo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Myservice {
    @Autowired
    private  Repo repo;

    public  void Save_entry(Mypojo pojo){
        repo.save(pojo);
    }

    public List<Mypojo> Send_Entry(){
        return repo.findAll();
    }
}
