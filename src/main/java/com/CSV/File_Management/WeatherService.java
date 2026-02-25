package com.CSV.File_Management;

import java.io.*;
import java.util.*;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class WeatherService {

    private final WeatherRepository repository;

    public WeatherService(WeatherRepository repository) {
        this.repository = repository;
    }

    public void uploadData(MultipartFile file) {

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                WeatherEntity weather = new WeatherEntity();

                weather.setDatetimeUtc(data[1]);
                weather.setConds(data[2]);
                weather.setDewptm(parseDouble(data[3]));
                weather.setFog(parseInt(data[4]));
                weather.setHail(parseInt(data[5]));
                weather.setHeatindexm(parseDouble(data[6]));
                weather.setHum(parseDouble(data[7]));
                weather.setPrecipm(parseDouble(data[8]));
                weather.setPressurem(parseDouble(data[9]));
                weather.setRain(parseInt(data[10]));
                weather.setSnow(parseInt(data[11]));
                weather.setTempm(parseDouble(data[12]));
                weather.setThunder(parseInt(data[13]));
                weather.setTornado(parseInt(data[14]));
                weather.setVism(parseDouble(data[15]));
                weather.setWdird(parseDouble(data[16]));
                weather.setWdire(data[17]);
                weather.setWgustm(parseDouble(data[18]));
                weather.setWindchillm(parseDouble(data[19]));
                weather.setWspdm(parseDouble(data[20]));

                repository.save(weather);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void uploadCSV(String filepath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filepath))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                WeatherEntity weather = new WeatherEntity();

                weather.setDatetimeUtc(data[1]);
                weather.setConds(data[2]);
                weather.setDewptm(parseDouble(data[3]));
                weather.setFog(parseInt(data[4]));
                weather.setHail(parseInt(data[5]));
                weather.setHeatindexm(parseDouble(data[6]));
                weather.setHum(parseDouble(data[7]));
                weather.setPrecipm(parseDouble(data[8]));
                weather.setPressurem(parseDouble(data[9]));
                weather.setRain(parseInt(data[10]));
                weather.setSnow(parseInt(data[11]));
                weather.setTempm(parseDouble(data[12]));
                weather.setThunder(parseInt(data[13]));
                weather.setTornado(parseInt(data[14]));
                weather.setVism(parseDouble(data[15]));
                weather.setWdird(parseDouble(data[16]));
                weather.setWdire(data[17]);
                weather.setWgustm(parseDouble(data[18]));
                weather.setWindchillm(parseDouble(data[19]));
                weather.setWspdm(parseDouble(data[20]));

                repository.save(weather);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<WeatherResponseDTO> getData() {

        List<WeatherEntity> weatherList = repository.findAll();
        List<WeatherResponseDTO> responseList = new ArrayList<>();

        for (WeatherEntity weather : weatherList) {
            responseList.add(convertToDTO(weather));
        }

        return responseList;
    }

    public WeatherResponseDTO getDataById(Long id) {

        WeatherEntity weather = repository.findById(id).orElse(null);

        if (weather != null) {
            return convertToDTO(weather);
        }

        return null;
    }

    public List<WeatherResponseDTO> getByTemperature(Double temp) {

        List<WeatherEntity> list = repository.findByTempmGreaterThan(temp);

        List<WeatherResponseDTO> responseList = new ArrayList<>();

        for (WeatherEntity weather : list) {
            responseList.add(convertToDTO(weather));
        }

        return responseList;
    }

    private WeatherResponseDTO convertToDTO(WeatherEntity weather) {

        WeatherResponseDTO dto = new WeatherResponseDTO();

        dto.setDatetimeUtc(weather.getDatetimeUtc());
        dto.setConds(weather.getConds());
        dto.setTempm(weather.getTempm());
        dto.setHum(weather.getHum());
        dto.setPressurem(weather.getPressurem());
        dto.setWdird(weather.getWdird());
        dto.setWdire(weather.getWdire());
        dto.setWgustm(weather.getWgustm());
        dto.setWindchillm(weather.getWindchillm());
        dto.setWspdm(weather.getWspdm());
        return dto;
    }

    private Double parseDouble(String value) {
        try {
            if (value == null || value.trim().isEmpty() || value.equals("-9999"))
                return null;
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private Integer parseInt(String value) {
        try {
            if (value == null || value.trim().isEmpty())
                return null;
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return null;
        }
    }

    public List<WeatherResponseDTO> getByTemperatureGreaterThan(Double temp) {

        List<WeatherEntity> list = repository.findByTempmGreaterThan(temp);

        List<WeatherResponseDTO> dtoList = new ArrayList<>();

        for (WeatherEntity weather : list) {
            dtoList.add(convertToDTO(weather));
        }

        return dtoList;
    }
}