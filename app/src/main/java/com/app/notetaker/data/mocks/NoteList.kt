package com.app.notetaker.data.mocks

import com.app.notetaker.domain.models.NoteItem
import com.app.notetaker.presentation.models.NoteItemUi
import java.util.Date

val mockNotes = listOf(
    NoteItem(
        id = 1,
        title = "Встреча с командой",
        content = "Обсудить новый план проекта и распределить задачи. Встреча в 10:00 в переговорной.",
        createdAt = Date()
    ),
    NoteItem(
        id = 2,
        title = "Список покупок",
        content = "Молоко, хлеб, яйца, масло, овощи.",
        createdAt = Date()
    ),
    NoteItem(
        id = 3,
        title = "Идеи для отпуска",
        content = "Рассмотреть варианты поездки в горы или на море. Посмотреть билеты и отели.",
        createdAt = Date()
    ),
    NoteItem(
        id = 4,
        title = "Прочитать книгу",
        content = "Начать читать 'Чистый код' Роберта Мартина. Цель - одна глава в день.",
        createdAt = Date()
    ),
    NoteItem(
        id = 5,
        title = "Позвонить родителям",
        content = "Узнать, как у них дела, и договориться о встрече на выходных.",
        createdAt = Date()
    )
)