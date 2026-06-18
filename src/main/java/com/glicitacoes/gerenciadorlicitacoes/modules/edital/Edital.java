package com.glicitacoes.gerenciadorlicitacoes.modules.edital;

import com.glicitacoes.gerenciadorlicitacoes.modules.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "editais")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Edital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_pregao", nullable = false, length = 50)
    private String numeroPregao;

    @Column(nullable = false, length = 200)
    private String orgao;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String objeto;

    @Column(name = "data_pregao", nullable = false)
    private LocalDate dataPregao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private StatusEdital status = StatusEdital.PENDENTE;

    @Column(name = "pdf_url", length = 500)
    private String pdfUrl;

    @Column(name = "preco_custo_obs", columnDefinition = "TEXT")
    private String precoCustoObs;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "captado_por_id")
    private Usuario captadoPor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gerenciado_por_id")
    private Usuario gerenciadoPor;

    @Column(name = "criado_em", nullable = false, updatable = false)
    private LocalDateTime criadoEm;

    @Column(name = "atualizado_em", nullable = false)
    private LocalDateTime atualizadoEm;

    @PrePersist
    protected void aoCriar() {
        LocalDateTime agora = LocalDateTime.now();
        this.criadoEm = agora;
        this.atualizadoEm = agora;
        if (this.status == null) {
            this.status = StatusEdital.PENDENTE;
        }
    }

    @PreUpdate
    protected void aoAtualizar() {
        this.atualizadoEm = LocalDateTime.now();
    }
}