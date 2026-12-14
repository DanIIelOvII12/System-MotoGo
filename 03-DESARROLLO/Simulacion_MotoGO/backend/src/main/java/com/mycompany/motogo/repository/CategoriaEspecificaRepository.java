package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.CategoriaEspecifica;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CategoriaEspecifica entity.
 */
@Repository
public interface CategoriaEspecificaRepository extends JpaRepository<CategoriaEspecifica, Long> {
    default Optional<CategoriaEspecifica> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CategoriaEspecifica> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CategoriaEspecifica> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select categoriaEspecifica from CategoriaEspecifica categoriaEspecifica left join fetch categoriaEspecifica.categoriaProducto",
        countQuery = "select count(categoriaEspecifica) from CategoriaEspecifica categoriaEspecifica"
    )
    Page<CategoriaEspecifica> findAllWithToOneRelationships(Pageable pageable);

    @Query("select categoriaEspecifica from CategoriaEspecifica categoriaEspecifica left join fetch categoriaEspecifica.categoriaProducto")
    List<CategoriaEspecifica> findAllWithToOneRelationships();

    @Query(
        "select categoriaEspecifica from CategoriaEspecifica categoriaEspecifica left join fetch categoriaEspecifica.categoriaProducto where categoriaEspecifica.id =:id"
    )
    Optional<CategoriaEspecifica> findOneWithToOneRelationships(@Param("id") Long id);
}
