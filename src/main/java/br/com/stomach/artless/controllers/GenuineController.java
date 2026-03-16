package br.com.stomach.artless.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.stomach.artless.models.Artless;
import br.com.stomach.artless.models.NameRequest;
import br.com.stomach.artless.models.RangeRequest;
import br.com.stomach.artless.services.ArtlessService;

@RestController
@RequestMapping("")
public class GenuineController {

	@Autowired
    private ArtlessService _artlessService;

    @GetMapping("/")
    public String index() throws Exception {
		try {
			return "Spring Boot Web e Mongo DB work in Eclipse!";
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @GetMapping("/all")
    public List<Artless> getAll() throws Exception {
		try {
			return this._artlessService.findAll();
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }

    @GetMapping("/framework")
    public List<Artless> getFramework(@RequestParam(name = "name", required = false, defaultValue = "América") String name) throws Exception {
		try {
			return this._artlessService.findFramework(name);
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @PostMapping("/name")
    public List<Artless> postName(@RequestBody NameRequest request) throws Exception {
		try {
			List<String> names = request.getName();
			return this._artlessService.findName(names);
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
    
    @PostMapping("/range")
    public List<Artless> postRange(@RequestBody RangeRequest request) throws Exception {
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			LocalDate date_in = LocalDate.parse(request.getDate_in(), formatter);
			LocalDate date_out = LocalDate.parse(request.getDate_out(), formatter);
			return this._artlessService.findRange(date_in, date_out);
		} catch (Exception e) {
			throw new Exception(e);
    	}
    }
}
