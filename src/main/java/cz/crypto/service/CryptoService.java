package cz.crypto.service;

import cz.crypto.model.Crypto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class CryptoService {

    private final List<Crypto> portfolio = new ArrayList<>();


    public void addCrypto(Crypto newCrypto){
        portfolio.add(newCrypto);
    }

    public List<Crypto> getAllCryptos(){
        return new ArrayList<>(portfolio);
    }

    public List<Crypto> sortByName(){
        return portfolio.stream()
                .sorted(Comparator.comparing(Crypto::getName))
                .toList();
    }

    public List<Crypto> sortByPrice(){
        return portfolio.stream()
                .sorted(Comparator.comparing(Crypto::getPrice))
                .toList();
    }

    public List<Crypto> sortByQuantity(){
        return portfolio.stream()
                .sorted(Comparator.comparing(Crypto::getQuantity))
                .toList();
    }

    public Crypto getCryptoById(Integer id){
        return portfolio.stream()
                .filter(c->c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void updateCrypto(Integer id, Crypto updatedCrypto){
        for(Crypto crypto : portfolio){
            if(crypto.getId().equals(id)){
                crypto.setName(updatedCrypto.getName());
                crypto.setSymbol(updatedCrypto.getSymbol());
                crypto.setPrice(updatedCrypto.getPrice());
                crypto.setQuantity(updatedCrypto.getQuantity());
                return;
            }
        }
    }

    public Double getPortfolioValue(){
        return portfolio.stream()
                .mapToDouble(c->c.getPrice() * c.getQuantity())
                .sum();
    }
}
