package br.ufpb.dcx.dsc.repositorios.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "tb_user") // Proteção contra palavra reservada no banco
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    private String nome;
    private String email;

    // Relacionamento OneToOne com Photo (O User guarda a FK)
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "photo_id", referencedColumnName = "photo_id")
    private Photo photo;

    // Relacionamento ManyToMany com Organização
    @ManyToMany
    @JoinTable(
            name = "user_organizacao", // Nome da tabela associativa que será criada
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "org_id")
    )
    private List<Organizacao> organizacoes;

    public User() {}

    // Getters e Setters (Omitidos aqui por brevidade, mas gere-os na IDE)
    public Long getUser_id() { return user_id; }
    public void setUser_id(Long user_id) { this.user_id = user_id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Photo getPhoto() { return photo; }
    public void setPhoto(Photo photo) { this.photo = photo; }
    public List<Organizacao> getOrganizacoes() { return organizacoes; }
    public void setOrganizacoes(List<Organizacao> organizacoes) { this.organizacoes = organizacoes; }
}