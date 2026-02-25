package com.CSV.File_Management;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    // Upload CSV via API
    @PostMapping("/upload")
    public String uploadData(@RequestParam("file") MultipartFile file) {
        service.uploadData(file);
        return "Weather CSV Uploaded Successfully";
    }

    // Upload CSV via file path
    @PostMapping("/upload-from-path")
    public String uploadCSV() {
        service.uploadCSV("D:\\Downloads\\testset.csv");
        return "Weather CSV uploaded successfully";
    }

    // Get all data
    @GetMapping("/all")
    public List<WeatherResponseDTO> getData() {
        return service.getData();
    }

    // Get by id
    @GetMapping("/{id}")
    public WeatherResponseDTO getDataById(@PathVariable Long id) {
        return service.getDataById(id);
    }

    // Example filter → by temperature greater than
    @GetMapping("/by-temp")
    public List<WeatherResponseDTO> getByTemperature(@RequestParam Double temp) {
        return service.getByTemperature(temp);
    }
    @GetMapping("/filter/temp-greater")
    public List<WeatherResponseDTO> getTempGreater(@RequestParam Double temp) {
        return service.getByTemperatureGreaterThan(temp);
    }
   
    
}