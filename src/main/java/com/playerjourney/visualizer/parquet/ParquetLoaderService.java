package com.playerjourney.visualizer.parquet;

import com.playerjourney.visualizer.match.model.PlayerEvent;
import org.apache.avro.generic.GenericRecord;
import org.apache.parquet.avro.AvroParquetReader;
import org.apache.parquet.hadoop.ParquetReader;
import org.apache.parquet.io.InputFile;
import org.apache.parquet.io.LocalInputFile;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@Service
public class ParquetLoaderService {

    public List<PlayerEvent> readFile(String filePath) {

        List<PlayerEvent> events = new ArrayList<>();

        try {
            InputFile inputFile = new LocalInputFile(Paths.get(filePath));

            ParquetReader<GenericRecord> reader =
                    AvroParquetReader.<GenericRecord>builder(inputFile)
                            .build();

            GenericRecord record;

            boolean firstRecord = true;

            while ((record = reader.read()) != null) {

                if (firstRecord) {
                    System.out.println("TS VALUE = " + record.get("ts"));
                    firstRecord = false;
                }

                PlayerEvent event = new PlayerEvent();

                event.setUserId(getString(record, "user_id"));
                event.setMatchId(getString(record, "match_id"));
                event.setMapId(getString(record, "map_id"));

                event.setX(getFloat(record, "x"));
                event.setY(getFloat(record, "y"));
                event.setZ(getFloat(record, "z"));

                event.setEvent(getString(record, "event"));

                event.setMatchTimeMs(getLong(record, "ts"));

                // Human = UUID
                // Bot = numeric id
                String userId = event.getUserId();

                event.setBot(
                        userId != null &&
                                !userId.contains("-")
                );

                events.add(event);
            }

            reader.close();

        } catch (IOException e) {
            throw new RuntimeException("Failed to read parquet file: " + filePath, e);
        }

        return events;
    }

    private String getString(GenericRecord record, String fieldName) {
        Object value = record.get(fieldName);

        if (value == null) {
            return null;
        }

        if (value instanceof java.nio.ByteBuffer buffer) {

            byte[] bytes = new byte[buffer.remaining()];
            buffer.get(bytes);

            return new String(bytes);
        }

        return value.toString();
    }

    private float getFloat(GenericRecord record, String fieldName) {

        Object value = record.get(fieldName);

        if (value == null) {
            return 0f;
        }

        return ((Number) value).floatValue();
    }

    private long getLong(GenericRecord record, String fieldName) {

        Object value = record.get(fieldName);

        if (value == null) {
            return 0L;
        }

        return ((Number) value).longValue();
    }
}