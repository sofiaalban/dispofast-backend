package com.dispocol.dispofast.modules.inventory.infra.persistence;

import com.dispocol.dispofast.modules.inventory.domain.InventoryStock;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryStockRepository
    extends JpaRepository<InventoryStock, UUID>, JpaSpecificationExecutor<InventoryStock> {

  Optional<InventoryStock> findByProduct_Id(UUID productId);

  /** Stock disponible de todos los productos en una sola consulta. */
  @Query(
      "SELECT s.product.id AS productId, s.quantityAvailable AS quantityAvailable "
          + "FROM InventoryStock s")
  List<ProductAvailability> findAllAvailability();

  interface ProductAvailability {
    UUID getProductId();

    Integer getQuantityAvailable();
  }
}
