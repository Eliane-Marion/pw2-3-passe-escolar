package br.com.etechas.pw2_3_passe_escolar.models;

import br.com.etechas.pw2_3_passe_escolar.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Carteirinha")
public class SolicitacaoCarteirinha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @Column(name = "Nome_estudante")
    private String nomeEstudante;

    @Column(name = "Matricula")
    private String matricula;

    @Column(name = "Linha_onibus")
    private String linhaOnibus;

    @Column(name = "Data_solicitacao")
    private LocalDate dataSolicitacao;

    @Column(name = "Data_retirada_prevista")
    private LocalDate dataRetiradaPrevista;

    @Column(name = "Status")
    @Enumerated(EnumType.STRING)
    private Status status;
}
