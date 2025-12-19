package com.example.day1.repository;

import com.example.day1.entity.JounralEntry;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JounralEntryRepository extends MongoRepository <JounralEntry,String> {



}
