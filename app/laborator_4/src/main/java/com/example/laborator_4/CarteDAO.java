package com.example.laborator_4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface CarteDAO {

    @Insert
    void insert(Carte carte);

    @Query("SELECT * FROM carti")
    List<Carte> getAllCarti();

    @Query("SELECT * FROM carti WHERE titlu = :titluCautat LIMIT 1")
    Carte getCarteByTitlu(String titluCautat);

    @Update
    void update(Carte carte);

    @Delete
    void delete(Carte carte);

    @Query("DELETE FROM carti WHERE an_publicare < :anLimita")
    void deleteCartiVechi(int anLimita);
}