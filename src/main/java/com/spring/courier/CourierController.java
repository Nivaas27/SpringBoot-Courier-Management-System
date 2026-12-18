package com.spring.courier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nivaass")
public class CourierController {
    @Autowired
    CourierService courierService;
    @PostMapping("/insert")
    public List<Courier>insert(@RequestBody List<Courier> courier)
    {
        return courierService.insert(courier);
    }

    @GetMapping("/fetch")
    public List<Courier> fetch() {
        return courierService.fetch();
    }

    @GetMapping("/fetchby/{id}")
    public Courier fetchbyid(@PathVariable Integer id)
    {
        return courierService.fetchbyid(id);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id)
    {
        return courierService.delete(id);
    }
    @PutMapping("/update/{id}")
    public Courier updatebyid(@PathVariable Integer id,@RequestBody Courier courier){
        return  courierService.updatebyid(id,courier);
    }

}

