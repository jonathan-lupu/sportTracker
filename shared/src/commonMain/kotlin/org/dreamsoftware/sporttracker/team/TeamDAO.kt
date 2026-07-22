package org.dreamsoftware.sporttracker.team

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TeamDAO {
    @Insert
    suspend fun insert(item: TeamEntity)

    @Query("SELECT count(*) FROM " + TeamEntity.TABLE_NAME)
    suspend fun count(): Int

    @Query("SELECT * FROM " + TeamEntity.TABLE_NAME)
    fun getAllAsFlow(): Flow<List<TeamEntity>>

    @Query("SELECT COUNT(*) FROM " + TeamEntity.TABLE_NAME)
    suspend fun getTeamCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveTeamsFromApi(teams: List<TeamEntity>)
}
