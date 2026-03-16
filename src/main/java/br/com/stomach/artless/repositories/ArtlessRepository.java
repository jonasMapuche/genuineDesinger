package br.com.stomach.artless.repositories;

import java.math.BigInteger;

import org.springframework.data.mongodb.repository.MongoRepository;
import br.com.stomach.artless.models.Artless;

public interface ArtlessRepository extends MongoRepository<Artless, BigInteger>, ArtlessRepositoryCustom {

}
