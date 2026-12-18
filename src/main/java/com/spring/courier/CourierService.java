package com.spring.courier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CourierService {
    @Autowired
    CourierRepository courierRepository;

    public List<Courier> insert(List<Courier> courier) {
        return courierRepository.saveAll(courier);

    }

    public List<Courier> fetch() {
        return courierRepository.findAll();
    }

    public Courier fetchbyid(Integer id) {
        return courierRepository.findById(id).orElse(null);
    }

    public String delete(Integer id) {
        if(courierRepository.existsById(id)){
            courierRepository.deleteById(id);
            return "data deleted sucessfully";
        }
        return "id not exsit";
    }

    public Courier updatebyid(Integer id,Courier courier) {
        Courier courier1 = courierRepository.findById(id).orElse(null);
        if(courier1 != null){
            courier1.setDeliveryaddress(courier.getDeliveryaddress());
            courier1.setDeliverystatus(courier.getDeliverystatus());
            courier1.setParcelweight(courier.getParcelweight());
            courier1.setPickaddress(courier.getPickaddress());
            courier1.setRname(courier.getRname());
            courier1.setSname(courier.getSname());
            return courierRepository.save(courier1);
        }
        return null;

    }
}






