package com.senai.alunolista.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.alunolista.entities.Aluno;

@RestController
@RequestMapping("/Aluno")
public class AlunoController {
	
	private List<Aluno> aluninho = new ArrayList<>();
	
	public AlunoController() {
	aluninho.add(new Aluno("Maria", 18, "A2015"));
	aluninho.add(new Aluno("Murilo", 16, "TOYOTA"));
	}
	
	@GetMapping
	public List<Aluno> listaAluno(){
		return aluninho;
	}
	
	@PostMapping
	public List<Aluno> criarAluno(@RequestBody Aluno aluno) {
		aluninho.add(aluno);
		
		return aluninho;
		
	}
	
}








