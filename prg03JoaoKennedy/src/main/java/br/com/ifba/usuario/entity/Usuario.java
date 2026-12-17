package br.com.ifba.usuario.entity;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kennedy
 */
import br.com.ifba.infrastructure.entity.PersistenceEntity;
import br.com.ifba.usuario.interfaces.Autenticavel;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import lombok.*;


@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "senha")
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@Entity
@Table(name = "usuarios")
public class Usuario extends PersistenceEntity implements Autenticavel{
    @Getter
    @Setter
    @OneToOne(cascade = CascadeType.ALL)
    private Pessoa pessoa;
    @ManyToMany
    @JoinTable(name = "usuarios_perfis",joinColumns = @JoinColumn(name = "usuario_id"),inverseJoinColumns = @JoinColumn(name = "perfil_id"))
    private List<Perfil> perfis = new ArrayList<>();
    @Getter
    @Setter
    @ManyToOne
    @JoinColumn(name = "perfil_ativo_id")
    private Perfil perfilAtivo;
    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    private Status status;
    @Getter
    @Setter
    @Column(unique = true, nullable = false)
    @EqualsAndHashCode.Include   
    private String login;
    @Getter
    @Setter
    private String senha;


    public Usuario(Pessoa pessoa,String login,String senha){
        this.pessoa = pessoa;
        this.login = login;
        this.senha = senha;
        this.perfis = new ArrayList<>();
        this.status = Status.INATIVO;
    }
    
    public Usuario(Pessoa pessoa, String login, String senha, Perfil perfilInicial) {
        this(pessoa, login, senha);
        adicionarPerfil(perfilInicial);
    }
    
    public void adicionarPerfil(Perfil perfil) {
        this.perfis.add(perfil);
        if(this.perfilAtivo == null){
            this.perfilAtivo = perfil;
        }
    }
    
    public List<Perfil> getPerfis() {
        return Collections.unmodifiableList(perfis);
    }
    
    
    public String getNivelAcesso() {
        return "PADRAO";
    }
    
    @Override
    public String autenticar(String login, String senha) {
        if (credenciaisValidas(login, senha)) {
            return mensagemDeBoasVindas(login);
        }
        return "Acesso negado";
    }
    
    protected boolean credenciaisValidas(String login, String senha) {
        return this.login.equals(login) && this.senha.equals(senha);
    }
    
    protected String mensagemDeBoasVindas(String login) {
        return "Bem-vindo, " + login;
    }
}
