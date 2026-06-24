package com.playerjourney.visualizer.match;

import com.playerjourney.visualizer.match.model.PlayerEvent;
import com.playerjourney.visualizer.parquet.ParquetLoaderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MatchController {
    private final ParquetLoaderService parquetLoaderService;

    @GetMapping("/test")
    public List<PlayerEvent> test(){
        return parquetLoaderService.readFile(
                "C:/Users/Win11/Downloads/player_data/player_data/February_10/0b260629-9386-49d6-a66b-91ccbd3a4abc_3002eeae-28b4-40ca-8089-2ce1ec603642.nakama-0"
        );
    }

}
