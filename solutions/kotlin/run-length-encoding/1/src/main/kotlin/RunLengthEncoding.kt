import kotlin.math.max

object RunLengthEncoding {

  fun encode(input: String): String {
    return partition(input, emptyList()).joinToString("") {
      "${ if (it.second > 1) it.second else "" }${ it.first }"
    }
  }

  tailrec fun partition(source: CharSequence, acc: List<Pair<Char, Int>>): List<Pair<Char, Int>> {
    if (source.isEmpty()) return acc
    val head = source.first()
    val tail = source.drop(1)
    if (acc.isEmpty()) {
      return partition(tail, acc + (head to 1))
    }
    if (acc.last().first == head) {
      val t = acc.dropLast(1) + (head to acc.last().second.inc())
      return partition(tail, t)
    }
    return partition(tail, acc + (head to 1))
  }

  fun decode(input: String): String {
    return unpartition(input, 0, emptyList()).joinToString("") {
      it.first.toString().repeat(it.second)
    }
  }

  tailrec fun unpartition(
    source: CharSequence,
    current: Int,
    acc: List<Pair<Char, Int>>,
  ): List<Pair<Char, Int>> {
    if (source.isEmpty()) return acc
    val head = source.first()
    val tail = source.drop(1)
    if (head.isDigit()) {
      return unpartition(tail, current * 10 + head.digitToInt(), acc)
    }
    return unpartition(tail, 0, acc + (head to max(1, current)))
  }
}
