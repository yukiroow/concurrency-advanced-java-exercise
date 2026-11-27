package com.svi.advancedjavatraining;

import com.svi.advancedjavatraining.object.City;
import com.svi.advancedjavatraining.object.CityInfo;
import com.svi.advancedjavatraining.object.PopulationData;
import com.svi.advancedjavatraining.object.Province;
import com.svi.advancedjavatraining.utils.JSONFileReader;
import com.svi.advancedjavatraining.utils.PopulationFileWriter;
import com.svi.advancedjavatraining.utils.WebLoader;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        long startTime = System.nanoTime();

        // TODO WORK AREA
        List<Province> allProvinces;
        List<City> allCities;
        WebLoader loader = new WebLoader();
        PopulationFileWriter fileWriter = new PopulationFileWriter();

        try {
            allProvinces = loader.getProvinces();
            allCities = loader.getCities();
        } catch (IOException ioe) {
            throw new RuntimeException("Failed to load provinces/cities", ioe);
        }

        Map<String, List<City>> citiesPerProvince = allCities.stream().collect(Collectors.groupingBy(City::getProvince));

        try {
            for (Province province : allProvinces) {
                String currProvinceKey = province.getKey();
                String currProvinceName = province.getName();

                List<City> provinceCities = citiesPerProvince.get(currProvinceKey);
                for (City city : provinceCities) {
                    JSONFileReader fileReader = new JSONFileReader(currProvinceName, city.getName());
                    CityInfo cityInfo = fileReader.getData();
                    long population = cityInfo != null ? (long) cityInfo.getPopulation() : 0;

                    fileWriter.addPopulationRecord(new PopulationData(currProvinceName, city.getName(), population));
                }
            }

            fileWriter.writeToFile();
        } catch (IOException ioe) {
            throw new RuntimeException("There was a problem while processing the XLSX file.", ioe);
        }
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
