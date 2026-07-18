package dev.lyric.income.economy.util

fun interface Consumer<in A> {
	fun accept(input: A)
}