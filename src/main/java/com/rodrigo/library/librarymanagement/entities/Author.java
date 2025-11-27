package com.rodrigo.library.librarymanagement.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "tb_author")
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode
public class Author implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long id;
	
	private String name;
	
	@OneToMany(mappedBy = "author")
	private Set<Book> books = new HashSet<>();
	
	

}
