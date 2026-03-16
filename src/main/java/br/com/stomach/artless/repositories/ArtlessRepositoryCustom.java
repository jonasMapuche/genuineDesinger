package br.com.stomach.artless.repositories;

import java.time.LocalDate;
import java.util.List;

import br.com.stomach.artless.models.Artless;

public interface ArtlessRepositoryCustom {

	List<Artless> findArtlessCustom (String framework, List<String> name, LocalDate date_in, LocalDate date_out) throws Exception;

}
