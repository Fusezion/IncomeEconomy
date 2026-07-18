package dev.lyric.income.economy.util

fun interface Transformer<in A, out B> {
	fun transform(input: A): B
}
