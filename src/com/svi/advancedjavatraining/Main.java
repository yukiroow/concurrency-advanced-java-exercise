package com.svi.advancedjavatraining;

import com.svi.advancedjavatraining.object.City;
import com.svi.advancedjavatraining.object.CityInfo;
import com.svi.advancedjavatraining.object.PopulationData;
import com.svi.advancedjavatraining.object.Province;
import com.svi.advancedjavatraining.utils.JSONFileReader;
import com.svi.advancedjavatraining.utils.PopulationFileWriter;
import com.svi.advancedjavatraining.utils.WebLoader;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        long startTime = System.nanoTime();

        // TODO WORK AREA

        // TODO END WORK AREA
        long endTime = System.nanoTime();
        long totalTime = endTime - startTime;
        long millis = TimeUnit.NANOSECONDS.toMillis(totalTime);

        long seconds = TimeUnit.NANOSECONDS.toSeconds(totalTime);

        long minutes = TimeUnit.NANOSECONDS.toMinutes(totalTime);

        long hours = TimeUnit.NANOSECONDS.toHours(totalTime);

        String time = String.format("%d:%02d:%02d.%03d", hours, minutes, seconds, millis);
        System.out.println(time);
    }
}
