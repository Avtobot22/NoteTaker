package com.app.notetaker.domain.usecase

import com.app.notetaker.data.repository.Repository

class GetNotesUseCase(private val repository: Repository) {
    suspend operator fun invoke() = repository.getNotes()
}