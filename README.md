# Java Concurrency Exercise

## About

This repository contains my multithreaded implementation of the activity specification for the Java Concurrency module.

This project is written with `Java JDK 11.0.33` and built using `Maven`.

## Getting Started

1. Clone Repository

```shell
git clone https://github.com/yukiroow/concurrency-advanced-java-exercise.git
```

2. Load the maven project

```shell
mvn clean install
```

3. Compile files

```shell
mvn compile
```

4. Load the Input files

```shell
mvn exec:java -Dexec.mainClass="com.svi.advancedjavatraining.Splitter"
```

5. Execute the project

```shell
mvn exec:java -Dexec.mainClass="com.svi.advancedjavatraining.Main"
```

## Runtime Results

### Hardware Configuration

CPU: *Intel Core i5-8500T*

Memory: *16 GB (8x2) DDR4 2667Mhz*

Disk: *240GB NVMe*

### Result 1: Console Runtime

Total Runtime: **2.2750 seconds**
![CMD Runtime](./img/mvn-cmd.png)

### Result 2: IDE Runtime (IntelliJ)

Total Runtime: **3.3940 seconds**
![IntelliJ Runtime](./img/intelliJ.png)

## Original Specification

### Description

The exercise is a combination of loading data from a `WebService` (JSON) and `File` (JSON).

The Goal of this activity is to implement the fastest way to load the information from the source data, and all
the loaded data must be consolidated to a single XLSX file.

### Workable Area

The implementation must be done only within the indicated `// WORK AREA` located in the main class (`Main.java`).

### Procedure

1. Using `WebLoader.java`, load all the provincial and city data.
2. Match the Cities to their corresponding Province data (`key`).
3. Match the Population data using the Province name as folder, and City as the filename (Use `JSONFileReader.java`).
4. Add the sum of all loaded population data and display in the end.
5. Write all the loaded data to an Excel file (`.xlsx`) using the `PopulationFileWriter.java` class.

### Notes

1. Note all cities have populations, default must be `0`.
2. Not all cities have population records (respective population file); It will return as null, default must be `0`.
3. The `Splitter.java` file is used to regenerate the input files (`Input/*`).
4. You must use the Future class (`java.lang.concurrent`);
