import java.io.File
import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readLines

/**
 * Resolves an input file relative to `src/`, e.g. `inputFile("2022/Day1/input.txt")`.
 * Run configurations use the project root as the working directory.
 */
fun inputFile(path: String) = File("src/$path")

/**
 * Reads lines from the given input file, relative to `src/`, e.g. `readInput("2022/Day1/input.txt")`.
 */
fun readInput(path: String) = Path("src/$path").readLines()

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
