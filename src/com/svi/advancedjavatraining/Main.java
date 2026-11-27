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

        // WORK AREA
        List<Province> allProvinces;
        List<City> allCities;
        Map<String, List<City>> citiesPerProvince;
        List<Future<PopulationData>> futurePopulationData = new ArrayList<>();
        WebLoader loader = new WebLoader();
        PopulationFileWriter fileWriter = new PopulationFileWriter();
        int processThreadNum = Runtime.getRuntime().availableProcessors() * 10;
        ExecutorService loaderExecutor = Executors.newFixedThreadPool(2);
        ExecutorService processExecutor = Executors.newFixedThreadPool(processThreadNum);
        long totalPopulation = 0;

        Future<List<Province>> provincesFuture = loaderExecutor.submit(loader::getProvinces);
        Future<List<City>> citiesFuture = loaderExecutor.submit(loader::getCities);
        try {
            allProvinces = provincesFuture.get();
            allCities = citiesFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Failed to load provinces/cities", e);
        } finally {
            loaderExecutor.shutdown();
        }

        citiesPerProvince = allCities.stream().collect(Collectors.groupingBy(City::getProvince));

        for (Province province : allProvinces) {
            String currProvinceKey = province.getKey();
            String currProvinceName = province.getName();

            List<City> provinceCities = citiesPerProvince.get(currProvinceKey);
            for (City city : provinceCities) {
                futurePopulationData.add(processExecutor.submit(() -> {
                    JSONFileReader fileReader = new JSONFileReader(currProvinceName, city.getName());
                    CityInfo cityInfo = fileReader.getData();
                    long population = cityInfo != null ? (long) cityInfo.getPopulation() : 0;

                    return new PopulationData(currProvinceName, city.getName(), population);
                }));
            }
        }

        try {
            for (Future<PopulationData> populationData : futurePopulationData) {
                PopulationData currPopulationData = populationData.get();
                totalPopulation = (long) (totalPopulation + currPopulationData.getPopulation());
                fileWriter.addPopulationRecord(currPopulationData);
            }
            fileWriter.writeToFile();
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("There was a problem while reading the population data.", e);
        } catch (IOException ioe) {
            throw new RuntimeException("There was a problem while writing the XLSX file.", ioe);
        } finally {
            processExecutor.shutdown();
        }

        System.out.println("Total population: " + totalPopulation);
        // END WORK AREA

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
