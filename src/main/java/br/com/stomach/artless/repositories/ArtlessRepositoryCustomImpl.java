package br.com.stomach.artless.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import br.com.stomach.artless.models.Artless;

@Repository
public class ArtlessRepositoryCustomImpl implements ArtlessRepositoryCustom {

	@Autowired
    private MongoTemplate mongoTemplate;
	
	@Override
	public List<Artless> findArtlessCustom(String framework, List<String> name, LocalDate date_in, LocalDate date_out) throws Exception {
		try {
			Query query = new Query();
	        if (framework != null) {
	            query.addCriteria(Criteria.where("framework").is(framework));
	        }

	        if (name != null) {
		        query.addCriteria(Criteria.where("name").in(name));
	        }

	        if (date_in != null) {
	        	query.addCriteria(Criteria.where("date_in").gte(date_in));
	        }
	        
	        if (date_out != null) {
	        	query.addCriteria(Criteria.where("date_out").lte(date_out));
	        }

	        return mongoTemplate.find(query, Artless.class);
		} catch (Exception e) {
			throw new Exception(e);
    	}
	}

}
