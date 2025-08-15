package org.example.surmacement.Sustainability_Officer;

import java.time.LocalDateTime;

/**
 * Data model for a single emission record.
 * This class is used to populate the Emission Levels TableView.
 */
public class EmissionRecord {
    private final LocalDateTime timestamp;
    private final double co2Level;
    private final double so2Level;
    private final double dustParticles;

    public EmissionRecord(LocalDateTime timestamp, double co2Level, double so2Level, double dustParticles) {
        this.timestamp = timestamp;
        this.co2Level = co2Level;
        this.so2Level = so2Level;
        this.dustParticles = dustParticles;
    }

    // Getters are required for the TableView to access the data.
    public LocalDateTime getTimestamp() { return timestamp; }
    public double getCo2Level() { return co2Level; }
    public double getSo2Level() { return so2Level; }
    public double getDustParticles() { return dustParticles; }
}
