package sakurabudget.crud.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pacientes")
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 80)
    private String nome;

    @Column(length = 1)
    private String operacao;

    // Construtor vazio (OBRIGATÓRIO)
    public Paciente() {
    }

    // Construtor com parâmetros
    public Paciente(Integer id, String nome, String operacao) {
        this.id = id;
        this.nome = nome;
        this.operacao = operacao;
    }

    // GETTERS E SETTERS

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }
}