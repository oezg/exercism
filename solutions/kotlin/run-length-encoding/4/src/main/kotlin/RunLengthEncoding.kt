object RunLengthEncoding {
  private val encodeRegex = Regex("""(.)\1+""", RegexOption.DOT_MATCHES_ALL)
  private val decodeRegex = Regex("""(\d+)(\D)""")

  fun encode(input: String): String =
    encodeRegex.replace(input) { "${it.value.length}${it.groupValues[1]}" }

  fun decode(input: String): String =
    decodeRegex.replace(input) {
      val (count, char) = it.destructured
      char.repeat(count.toInt())
    }
}