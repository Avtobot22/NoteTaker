package com.app.notetaker.domain.mappers

import java.util.Date

fun createId(date: Date) = date.hashCode()