package com.playerjourney.visualizer.match.model;

import lombok.Data;

@Data
public class PlayerEvent {
    private String userId;
    private String matchId;
    private String mapId;

    private float x;
    private float y;
    private float z;

    private double pixelX;
    private double pixelY;

    private String event;

    private long matchTimeMs;
    private boolean bot;
}
