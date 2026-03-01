package ie.atu.sem2lab3.service;

import org.springframework.stereotype.Service;

@Service
public class ConvertingService {
    public double zloty(double price){
        return price * 4.22;
    }

    public double pound(double price){
        return price * 0.87;
    }
}
