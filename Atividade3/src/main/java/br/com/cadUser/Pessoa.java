package br.com.cadUser;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Named;
import javax.enterprise.context.RequestScoped;

@Named("usuarioBean")
@RequestScoped
public class Pessoa {


	private String nomeUsuario; // Propriedade para o campo de nome no formulário
	private List<String> usuariosCadastrados; // ArrayList para armazenar os nomes

	// Construtor: Inicializa o ArrayList
	public Pessoa() {
		this.usuariosCadastrados = new ArrayList<>();
	}

	// Método que será chamado ao submeter o formulário
	public void cadastrarUsuario() {
		// Verifica se o nome não é nulo e não está vazio antes de adicionar
		if (this.nomeUsuario != null && !this.nomeUsuario.trim().isEmpty()) {
			this.usuariosCadastrados.add(this.nomeUsuario.trim()); // Adiciona o nome à lista
			this.nomeUsuario = ""; // Limpa o campo do formulário após o cadastro
		}
	}

	// --- Getters e Setters ---
	public String getNomeUsuario() {
		return nomeUsuario;
	}

	public void setNomeUsuario(String nomeUsuario) {
		this.nomeUsuario = nomeUsuario;
	}

	public List<String> getUsuariosCadastrados() {
		return usuariosCadastrados;
	}

	public void setUsuariosCadastrados(List<String> usuariosCadastrados) {
		this.usuariosCadastrados = usuariosCadastrados;
	}
}

