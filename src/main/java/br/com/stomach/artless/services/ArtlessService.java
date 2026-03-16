package br.com.stomach.artless.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.stomach.artless.models.Artless;
import br.com.stomach.artless.repositories.ArtlessRepository;

@Service
public class ArtlessService {

	private final ArtlessRepository repository;
	
	public ArtlessService(final ArtlessRepository repository) throws Exception{
		try {
			this.repository = repository;
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}
	
	public List<Artless> findAll() throws Exception {
		try {
			return repository.findAll();
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}
	
	public List<Artless> findFramework(String framework) throws Exception {
		try {
			return repository.findArtlessCustom(framework, null, null, null);
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}
	
	public List<Artless> findName(List<String> names) throws Exception {
		try {
			return repository.findArtlessCustom(null, names, null, null);
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}
	
	public List<Artless> findRange(LocalDate date_in, LocalDate date_out) throws Exception {
		try {
			return repository.findArtlessCustom(null, null, date_in, date_out);
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}
}


