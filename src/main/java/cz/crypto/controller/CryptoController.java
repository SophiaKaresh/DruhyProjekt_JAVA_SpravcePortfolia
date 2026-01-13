package cz.crypto.controller;

import cz.crypto.model.Crypto;
import cz.crypto.service.CryptoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class CryptoController {

    private final CryptoService cryptoService;

    public CryptoController(CryptoService cryptoService){
        this.cryptoService = cryptoService;
    }

    @PostMapping("/cryptos")
    public void addCrypto(@RequestBody Crypto crypto){
        cryptoService.addCrypto(crypto);
    }

    @GetMapping("/cryptos")
    public List<Crypto> getAllCryptos(
            @RequestParam(required = false) String sort
    ) {
        if ("name".equals(sort)) {
            return cryptoService.sortByName();
        }
        if ("price".equals(sort)) {
            return cryptoService.sortByPrice();
        }
        if ("quantity".equals(sort)) {
            return cryptoService.sortByQuantity();
        }
        return cryptoService.getAllCryptos();
    }

    @GetMapping("/cryptos/{id}")
    public Crypto getCryptoById(@PathVariable Integer id){
        return cryptoService.getCryptoById(id);
    }

    @PutMapping("/cryptos/{id}")
    public void updateCrypto(@PathVariable Integer id,@RequestBody Crypto crypto){
        cryptoService.updateCrypto(id,crypto);
    }

    @GetMapping("/portfolio-value")
    public Double getPortfolioValue(){
        return cryptoService.getPortfolioValue();
    }

}
