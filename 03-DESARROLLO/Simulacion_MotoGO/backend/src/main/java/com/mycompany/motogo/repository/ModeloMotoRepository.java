package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.ModeloMoto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ModeloMoto entity.
 */
@Repository
public interface ModeloMotoRepository extends JpaRepository<ModeloMoto, Long> {
    default Optional<ModeloMoto> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ModeloMoto> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ModeloMoto> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select modeloMoto from ModeloMoto modeloMoto left join fetch modeloMoto.marcaMoto",
        countQuery = "select count(modeloMoto) from ModeloMoto modeloMoto"
    )
    Page<ModeloMoto> findAllWithToOneRelationships(Pageable pageable);

    @Query("select modeloMoto from ModeloMoto modeloMoto left join fetch modeloMoto.marcaMoto")
    List<ModeloMoto> findAllWithToOneRelationships();

    @Query("select modeloMoto from ModeloMoto modeloMoto left join fetch modeloMoto.marcaMoto where modeloMoto.id =:id")
    Optional<ModeloMoto> findOneWithToOneRelationships(@Param("id") Long id);
}
