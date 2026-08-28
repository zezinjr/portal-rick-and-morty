package com.example.portalrm.repository

import com.example.portalrm.data.local.dao.CharacterDao
import com.example.portalrm.data.local.entity.CharacterEntity
import kotlinx.coroutines.flow.Flow

class CharacterRepository(
    private val dao: CharacterDao
) {
    fun getCharacters(): Flow<List<CharacterEntity>> = dao.getAll()
    suspend fun getCharacterById(id: Int): CharacterEntity? = dao.getById(id)
}
