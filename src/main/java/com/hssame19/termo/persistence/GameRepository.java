package com.hssame19.termo.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import java.util.Optional;

public interface GameRepository extends JpaRepository<GameEntity, String> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<GameEntity> findWithLockById(String id);
}
