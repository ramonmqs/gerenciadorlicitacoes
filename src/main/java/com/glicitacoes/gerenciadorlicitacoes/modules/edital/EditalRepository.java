package com.glicitacoes.gerenciadorlicitacoes.modules.edital;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EditalRepository extends JpaRepository<Edital, Long> {

    Page<Edital> findByStatus(StatusEdital status, Pageable pageable);
}