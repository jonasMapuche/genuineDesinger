package br.com.stomach.artless.models;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "artless")
public class Artless {

	@Id
	private BigInteger _id;
	
	@Field("name")
	public List<String> name;

	@Indexed
	@Field("framework")
	public String framework;

	@Field("date_in")
	public LocalDate date_in;

	@Field("date_out")
	public LocalDate date_out;

	@Field("description")
	public String description;
	
	@Field("epigraph")
	public Epigraph epigraph;
	
	public void setName(List<String> name) {
		this.name = name;
	}
	
	public List<String> getName() {
		return this.name;
	}
	
	public void setFramework(String framework) {
		this.framework = framework;
	}

	public String getFramework() {
		return this.framework;
	}

	public void setDate_in(LocalDate date_in) {
		this.date_in = date_in;
	}
	
	public LocalDate getDate_in() {
		return this.date_in;
	}
	
	public void setDate_out(LocalDate date_out) {
		this.date_out = date_out;
	}
	
	public LocalDate getDate_out() {
		return this.date_out;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getDescription() {
		return this.description;
	}
	
	public void setEpigraph(Epigraph epigraph) {
		this.epigraph = epigraph;
	}
	
	public Epigraph getEpigraph() {
		return this.epigraph;
	}
}
