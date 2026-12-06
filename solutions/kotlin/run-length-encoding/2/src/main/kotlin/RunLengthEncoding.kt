object RunLengthEncoding {

  fun encode(input: String): String =
    Regex("""(.)\1*""").replace(input) { matchResult ->
      val cnt = matchResult.value.length.takeIf { it > 1 }?.toString() ?: ""
      "$cnt${matchResult.value.first()}"
    }

  fun decode(input: String): String =
    Regex("""(\d*)(\D)""").replace(input) { matchResult ->
      val cnt = matchResult.groupValues[1].takeUnless(String::isEmpty)?.toInt() ?: 1
      matchResult.groupValues[2].repeat(cnt)
    }
}