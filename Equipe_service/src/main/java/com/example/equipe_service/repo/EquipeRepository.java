package com.example.equipe_service.repo;

import com.example.equipe_service.entity.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe,Long> {
  /*
   @Query(select SUM(salaire)
    from player
    where player.id=equipe.id_player
    groupBy player,equipe
    )
    @Query(select SUM(buts)
    from player
    groupBy player.id
    )
   */
}
