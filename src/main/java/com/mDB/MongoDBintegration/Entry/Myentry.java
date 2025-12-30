    package com.mDB.MongoDBintegration.Entry;
    import java.util.List;

    import com.mDB.MongoDBintegration.Pojo.Mypojo;
    import com.mDB.MongoDBintegration.Service.Myservice;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("Sample")
    public class Myentry {

        @Autowired
        private Myservice service;

        @PostMapping("send")
        public boolean senddata(@RequestBody Mypojo pojo){
            service.Save_entry(pojo);
            return true;
        }

        @GetMapping("get")
        public List<Mypojo> getdata(){
            return service.Send_Entry();
        }


    }
