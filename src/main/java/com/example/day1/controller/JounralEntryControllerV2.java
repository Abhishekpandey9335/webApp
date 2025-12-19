
package com.example.day1.controller;
import java.util.*;
import com.example.day1.entity.JounralEntry;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jounral")
public class JounralEntryControllerV2 {


    @GetMapping
    public List<JounralEntry> getAll(){
        return null;
    }



    @PostMapping
    public void createEntry(@RequestBody JounralEntry myEntry){

        return ;
    }
    @GetMapping("/id/{myId}")
    public JounralEntry getJounralEntryById(@PathVariable Long myId) {
        return null;
    }

    @DeleteMapping ("/id/{myId}")
    public JounralEntry deleteJounralEntryById(@PathVariable Long myId) {
        return null;
    }
    @PutMapping("/id/{id}")
    public JounralEntry updateJounralById(@PathVariable Long id , @RequestBody JounralEntry myEntry){
        return null;
    }


}