package com.api.agendaveicular.domain.entity;

import java.time.LocalDate;
import java.util.UUID;

import com.api.agendaveicular.domain.enums.PrioridadeLembrete;
import com.api.agendaveicular.domain.enums.TipoLembrete;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "lembretes")
public class Lembrete {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "cliente_id", nullable = false)
	private Cliente cliente;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "veiculo_id")
	private Veiculo veiculo;

	@Column(nullable = false)
	private String titulo;

	@Column(columnDefinition = "TEXT")
	private String descricao;

	@Column(nullable = false)
	private LocalDate data;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoLembrete tipo;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PrioridadeLembrete prioridade;

	@Column(nullable = false)
	private boolean concluido;

	@Column(nullable = false)
	private LocalDate dataCriacao;

	public Lembrete() {
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Veiculo getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(Veiculo veiculo) {
		this.veiculo = veiculo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public TipoLembrete getTipo() {
		return tipo;
	}

	public void setTipo(TipoLembrete tipo) {
		this.tipo = tipo;
	}

	public PrioridadeLembrete getPrioridade() {
		return prioridade;
	}

	public void setPrioridade(PrioridadeLembrete prioridade) {
		this.prioridade = prioridade;
	}

	public boolean isConcluido() {
		return concluido;
	}

	public void setConcluido(boolean concluido) {
		this.concluido = concluido;
	}

	public LocalDate getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDate dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
}
