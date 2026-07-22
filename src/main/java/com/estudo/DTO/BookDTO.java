package com.estudo.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {
	
	private Long id;
    private String title;
    private Double price;
    private AuthorDTO authorDTO;
}
