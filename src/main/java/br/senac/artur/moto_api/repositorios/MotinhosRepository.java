package br.senac.artur.moto_api.repositorios;

import br.senac.artur.moto_api.entidades.Motinhos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MotinhosRepository extends JpaRepository<Motinhos, Long> {
}
