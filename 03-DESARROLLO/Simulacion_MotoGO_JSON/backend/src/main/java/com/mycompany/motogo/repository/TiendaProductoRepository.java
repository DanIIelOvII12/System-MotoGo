package com.mycompany.motogo.repository;

import com.mycompany.motogo.domain.TiendaProducto;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TiendaProducto entity.
 */
@Repository
public interface TiendaProductoRepository extends JpaRepository<TiendaProducto, Long> {
    default Optional<TiendaProducto> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TiendaProducto> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TiendaProducto> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select tiendaProducto from TiendaProducto tiendaProducto left join fetch tiendaProducto.tienda left join fetch tiendaProducto.producto",
        countQuery = "select count(tiendaProducto) from TiendaProducto tiendaProducto"
    )
    Page<TiendaProducto> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select tiendaProducto from TiendaProducto tiendaProducto left join fetch tiendaProducto.tienda left join fetch tiendaProducto.producto"
    )
    List<TiendaProducto> findAllWithToOneRelationships();

    @Query(
        "select tiendaProducto from TiendaProducto tiendaProducto left join fetch tiendaProducto.tienda left join fetch tiendaProducto.producto where tiendaProducto.id =:id"
    )
    Optional<TiendaProducto> findOneWithToOneRelationships(@Param("id") Long id);
}
