package com.mDB.MongoDBintegration.Dao;

import com.mDB.MongoDBintegration.Pojo.Mypojo;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo  extends MongoRepository<Mypojo, Integer> {
}
