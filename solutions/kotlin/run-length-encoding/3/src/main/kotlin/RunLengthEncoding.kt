object RunLengthEncoding {
  val encodeRegex = Regex("""(.)\1*""")
  val decodeRegex = Regex("""(\d*)(\D)""")

  fun encode(input: String): String =
    encodeRegex.replace(input) { matchResult ->
      val cnt = matchResult.value.length.takeIf { it > 1 }?.toString() ?: ""
      "$cnt${matchResult.value.first()}"
    }

  fun decode(input: String): String =
    decodeRegex.replace(input) { matchResult ->
      val cnt = matchResult.groupValues[1].takeUnless(String::isEmpty)?.toInt() ?: 1
      matchResult.groupValues[2].repeat(cnt)
    }
}
