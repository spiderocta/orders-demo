package dev.spiderocta.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.spiderocta.entity.DoorOrder;

@Repository
public interface DoorOrderRepository extends JpaRepository<DoorOrder, Long> {
}