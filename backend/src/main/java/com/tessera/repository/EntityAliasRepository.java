package com.tessera.repository;

import com.tessera.entity.EntityAlias;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntityAliasRepository extends JpaRepository<EntityAlias, Long> {
}
