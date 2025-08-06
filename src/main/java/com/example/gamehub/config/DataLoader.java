package com.example.gamehub.config;

import com.example.gamehub.domain.Cafe;
import com.example.gamehub.domain.Game;
import com.example.gamehub.repository.CafeRepository;
import com.example.gamehub.repository.GameRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final CafeRepository cafeRepository;
    private final GameRepository gameRepository;

    public DataLoader(CafeRepository cafeRepository, GameRepository gameRepository) {
        this.cafeRepository = cafeRepository;
        this.gameRepository = gameRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Game valorant = new Game();
        valorant.setName("Valorant");
        valorant.setGenre("FPS");
        gameRepository.save(valorant);

        Game lol = new Game();
        lol.setName("League of Legends");
        lol.setGenre("MOBA");
        gameRepository.save(lol);

        Cafe cyberArena = new Cafe();
        cyberArena.setName("Cyber Arena");
        cyberArena.setLocation("Downtown, Metro City");
        cyberArena.setTotalPcs(20);
        cyberArena.setAvailablePcs(15);
        cyberArena.setRatePerHour(50.0);
        cyberArena.setGames(Set.of(valorant, lol));
        cafeRepository.save(cyberArena);

        Cafe pixelParadise = new Cafe();
        pixelParadise.setName("Pixel Paradise");
        pixelParadise.setLocation("Uptown, City Center");
        pixelParadise.setTotalPcs(15);
        pixelParadise.setAvailablePcs(10);
        pixelParadise.setRatePerHour(60.0);
        pixelParadise.setGames(Set.of(lol));
        cafeRepository.save(pixelParadise);
    }
}
