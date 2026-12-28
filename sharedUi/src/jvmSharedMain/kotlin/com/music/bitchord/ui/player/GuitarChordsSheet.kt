package com.music.bitchord.ui.player

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.chrisbanes.haze.HazeState
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive

/**
 * Jane Mod — Guitar Chords.
 *
 * Looks the playing song up on Free Chord Book (free-chords.com), whose public
 * JSON API needs no key, and shows the chord sheet with a fingering diagram
 * for every chord in it, so Jane can learn the song on guitar while it plays.
 * Attribution is shown in the sheet, as that API asks.
 */
internal data class ChordDiagram(
    val name: String,
    val frets: List<Int>,
    val baseFret: Int,
    val barres: List<Int>,
)

internal data class GuitarChordSheet(
    val song: String,
    val artist: String,
    val plainText: String,
    val chords: List<String>,
    val diagrams: List<ChordDiagram>,
    val sourceUrl: String,
)

private sealed interface ChordState {
    data object Loading : ChordState
    data class Found(val sheet: GuitarChordSheet) : ChordState
    data object NotFound : ChordState
    data object Failed : ChordState
}

@Composable
internal fun GuitarChordsSheet(
    hazeState: HazeState,
    title: String,
    artist: String,
    onDismiss: () -> Unit,
) {
    var state by remember(title, artist) { mutableStateOf<ChordState>(ChordState.Loading) }
    LaunchedEffect(title, artist) {
        state = ChordState.Loading
        state = try {
            fetchChordSheet(title, artist)?.let { ChordState.Found(it) } ?: ChordState.NotFound
        } catch (e: Exception) {
            ChordState.Failed
        }
    }

    PlayerDrawer(
        hazeState = hazeState,
        title = "Chord Gitar \uD83C\uDFB8",
        onDismiss = onDismiss,
        maxHeight = 640.dp,
    ) {
        Text(
            text = if (artist.isBlank()) title else "$title \u2014 $artist",
            style = MaterialTheme.typography.titleSmall,
            color = Color.White.copy(alpha = 0.85f),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(14.dp))
        when (val current = state) {
            ChordState.Loading -> Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = Color(0xFFC9B8E8),
                    strokeWidth = 2.5.dp,
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Mencari chord lagu ini\u2026",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f),
                )
            }
            ChordState.NotFound -> Text(
                text = "Chord untuk lagu ini belum ketemu. Coba lagu lain yang lebih populer, " +
                    "atau versi lagu yang judulnya lebih bersih (tanpa embel-embel video).",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
            )
            ChordState.Failed -> Text(
                text = "Gagal mengambil chord. Periksa koneksi internetmu, lalu coba lagi.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f),
            )
            is ChordState.Found -> ChordSheetContent(current.sheet)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChordSheetContent(sheet: GuitarChordSheet) {
    if (sheet.chords.isNotEmpty()) {
        Text(
            text = "Chord yang dipakai",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
        )
        Spacer(Modifier.height(8.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            sheet.chords.forEach { chord ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(Color(0xFF8B6FC7).copy(alpha = 0.45f))
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                ) {
                    Text(
                        text = chord,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }

    if (sheet.diagrams.isNotEmpty()) {
        Text(
            text = "Posisi jari",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "\u00D7 = senar tidak dibunyikan, \u25CB = senar lepas. Titik ungu = jari menekan.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.65f),
        )
        Spacer(Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            sheet.diagrams.forEach { diagram -> ChordDiagramView(diagram) }
        }
        Spacer(Modifier.height(18.dp))
    }

    Text(
        text = "Chord + lirik",
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = Color.White,
    )
    Spacer(Modifier.height(8.dp))
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.06f))
            .horizontalScroll(rememberScrollState())
            .padding(14.dp),
    ) {
        Text(
            text = sheet.plainText.trim(),
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp,
            lineHeight = 19.sp,
            color = Color.White.copy(alpha = 0.92f),
            softWrap = false,
        )
    }
    Spacer(Modifier.height(12.dp))
    Text(
        text = "Sumber chord: Free Chord Book (free-chords.com). " +
            "Chord dibuat komunitas, jadi bisa sedikit berbeda dari lagu aslinya.",
        style = MaterialTheme.typography.bodySmall,
        color = Color.White.copy(alpha = 0.55f),
    )
}

@Composable
private fun ChordDiagramView(diagram: ChordDiagram) {
    val frets = diagram.frets.take(6).let { it + List(6 - it.size) { -1 } }
    val pressed = frets.filter { it > 0 }
    val rows = maxOf(4, (pressed.maxOrNull() ?: diagram.baseFret) - diagram.baseFret + 1)
    Column(
        modifier = Modifier.width(64.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = diagram.name,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        if (diagram.baseFret > 1) {
            Text(
                text = "fret ${diagram.baseFret}",
                fontSize = 9.sp,
                color = Color.White.copy(alpha = 0.6f),
            )
        }
        Row(modifier = Modifier.width(56.dp)) {
            frets.forEach { fret ->
                Text(
                    text = when {
                        fret < 0 -> "\u00D7"
                        fret == 0 -> "\u25CB"
                        else -> " "
                    },
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    fontSize = 10.sp,
                    color = Color.White.copy(alpha = 0.75f),
                )
            }
        }
        Canvas(modifier = Modifier.size(width = 56.dp, height = (rows * 16).dp)) {
            val stringGap = size.width / 5f
            val fretGap = size.height / rows
            val lineColor = Color.White.copy(alpha = 0.45f)
            // Frets (horizontal), with a thicker nut at the top on fret 1.
            for (row in 0..rows) {
                val y = row * fretGap
                drawLine(
                    color = if (row == 0 && diagram.baseFret == 1) {
                        Color.White.copy(alpha = 0.9f)
                    } else {
                        lineColor
                    },
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = if (row == 0 && diagram.baseFret == 1) 4f else 1.5f,
                )
            }
            // Strings (vertical), low E on the left.
            for (string in 0..5) {
                val x = string * stringGap
                drawLine(
                    color = lineColor,
                    start = Offset(x, 0f),
                    end = Offset(x, size.height),
                    strokeWidth = 1.5f,
                )
            }
            // Barres.
            diagram.barres.forEach { barre ->
                val row = barre - diagram.baseFret
                if (row in 0 until rows) {
                    drawRoundRect(
                        color = Color(0xFFB79CED),
                        topLeft = Offset(-4f, row * fretGap + fretGap * 0.22f),
                        size = Size(size.width + 8f, fretGap * 0.56f),
                        cornerRadius = CornerRadius(fretGap * 0.28f, fretGap * 0.28f),
                    )
                }
            }
            // Finger dots.
            frets.forEachIndexed { string, fret ->
                if (fret > 0) {
                    val row = fret - diagram.baseFret
                    if (row in 0 until rows) {
                        drawCircle(
                            color = Color(0xFFB79CED),
                            radius = fretGap * 0.32f,
                            center = Offset(
                                string * stringGap,
                                row * fretGap + fretGap / 2f,
                            ),
                        )
                    }
                }
            }
        }
    }
}

internal suspend fun fetchChordSheet(title: String, artist: String): GuitarChordSheet? =
    withContext(Dispatchers.IO) {
        val cleanTitle = cleanSongTitle(title)
        val cleanArtist = artist.substringBefore(',').substringBefore('&').trim()
        val queries = listOf(
            "$cleanTitle $cleanArtist".trim(),
            cleanTitle,
        ).filter { it.isNotBlank() }.distinct()

        for (query in queries) {
            val search = getJson(
                "https://www.free-chords.com/api/v1/search/?q=" +
                    URLEncoder.encode(query, "UTF-8") + "&limit=10",
            ) ?: continue
            val results = (search["results"] as? JsonArray)
                ?.mapNotNull { it as? JsonObject }
                .orEmpty()
            if (results.isEmpty()) continue
            // The best-rated, most-played sheet wins; an unrated exact match
            // should not beat a community favourite for the same song.
            val best = results.maxByOrNull { result ->
                val rating = result["rating"]?.jsonPrimitive?.contentOrNull
                    ?.toDoubleOrNull() ?: 0.0
                val pop = result["pop"]?.jsonPrimitive?.contentOrNull
                    ?.toDoubleOrNull() ?: 0.0
                rating * 100.0 + pop
            } ?: continue
            val apiUrl = best["api_url"]?.jsonPrimitive?.contentOrNull ?: continue
            val detail = getJson(apiUrl) ?: continue
            val plainText = detail["plain_text"]?.jsonPrimitive?.contentOrNull
                ?.takeIf { it.isNotBlank() } ?: continue
            val chords = (detail["chords"] as? JsonArray)
                ?.mapNotNull { it.jsonPrimitive.contentOrNull }
                .orEmpty()
            val diagramObjects = detail["chord_diagrams"] as? JsonObject
            val diagrams = chords.mapNotNull { chord ->
                val obj = diagramObjects?.get(chord) as? JsonObject ?: return@mapNotNull null
                val frets = (obj["frets"] as? JsonArray)
                    ?.mapNotNull { it.jsonPrimitive.contentOrNull?.toIntOrNull() }
                    .orEmpty()
                if (frets.isEmpty()) return@mapNotNull null
                ChordDiagram(
                    name = chord,
                    frets = frets,
                    baseFret = obj["baseFret"]?.jsonPrimitive?.contentOrNull
                        ?.toIntOrNull() ?: 1,
                    barres = (obj["barres"] as? JsonArray)
                        ?.mapNotNull { it.jsonPrimitive.contentOrNull?.toIntOrNull() }
                        .orEmpty(),
                )
            }
            return@withContext GuitarChordSheet(
                song = detail["song"]?.jsonPrimitive?.contentOrNull ?: title,
                artist = detail["artist"]?.jsonPrimitive?.contentOrNull ?: artist,
                plainText = plainText,
                chords = chords,
                diagrams = diagrams,
                sourceUrl = detail["url"]?.jsonPrimitive?.contentOrNull.orEmpty(),
            )
        }
        null
    }

private fun cleanSongTitle(title: String): String =
    title
        .replace(Regex("""\([^)]*\)"""), " ")
        .replace(Regex("""\[[^\]]*]"""), " ")
        .replace(
            Regex(
                """(?i)\b(official|music video|lyric video|audio|visualizer|remaster(ed)?|feat\.?|ft\.?)\b.*$""",
            ),
            " ",
        )
        .replace(Regex("""\s+"""), " ")
        .trim()
        .ifBlank { title.trim() }

private fun getJson(url: String): JsonObject? {
    val connection = URL(url).openConnection() as HttpURLConnection
    return try {
        connection.connectTimeout = 10_000
        connection.readTimeout = 15_000
        connection.setRequestProperty("Accept", "application/json")
        connection.setRequestProperty("User-Agent", "BitChord Lavender (Jane Mod)")
        if (connection.responseCode !in 200..299) return null
        val body = connection.inputStream.bufferedReader().use { it.readText() }
        Json.parseToJsonElement(body) as? JsonObject
    } finally {
        connection.disconnect()
    }
}

/**
 * Jane Mod — chords above the synced lyrics.
 *
 * Parses a chord sheet's chord-line/lyric-line pairs and matches each lyric
 * line to the player's synced lines, in order, so repeated choruses land on
 * successive occurrences. Returns lyric-line index -> chord label to draw
 * above that line, plus each chord's start as a fraction of its line, taken
 * from the column the chord is written at over the sheet's lyric — so the
 * highlight changes chord where the song does, not in equal slices. Lines
 * that cannot be matched are simply left bare.
 */
/**
 * Jane Mod: shift every chord in a label (e.g. "Am   F") by [semitones],
 * for sheets written in a different key (or for a capo) than the recording.
 * Qualities and slash basses are kept; unrecognised tokens pass through.
 */
internal fun transposeChordLabel(label: String, semitones: Int): String {
    if (semitones % 12 == 0) return label
    return label.split(Regex("\\s+")).joinToString("   ") { token ->
        transposeChordToken(token, semitones)
    }
}

private fun transposeChordToken(token: String, semitones: Int): String {
    if (token.startsWith("N.C")) return token
    val match = Regex("^([^A-G]*)([A-G])(#|b)?((?:[^/]|/(?=\\d))*)(?:/([A-G])(#|b)?)?$")
        .matchEntire(token) ?: return token
    val (prefix, root, accidental, quality, bass, bassAccidental) = match.destructured
    val useFlats = accidental == "b" || bassAccidental == "b"
    fun shifted(note: String, acc: String): String {
        val base = mapOf(
            "C" to 0, "D" to 2, "E" to 4, "F" to 5, "G" to 7, "A" to 9, "B" to 11,
        ).getValue(note)
        val offset = when (acc) {
            "#" -> 1
            "b" -> -1
            else -> 0
        }
        val index = ((base + offset + semitones) % 12 + 12) % 12
        val names = if (useFlats) {
            listOf("C", "Db", "D", "Eb", "E", "F", "Gb", "G", "Ab", "A", "Bb", "B")
        } else {
            listOf("C", "C#", "D", "D#", "E", "F", "F#", "G", "G#", "A", "A#", "B")
        }
        return names[index]
    }
    val bassPart = if (bass.isEmpty()) "" else "/" + shifted(bass, bassAccidental)
    return prefix + shifted(root, accidental) + quality + bassPart
}

internal fun chordDataForLyrics(
    sheet: GuitarChordSheet,
    lyricTexts: List<String>,
    lyricTimesMs: List<Long> = emptyList(),
): Pair<Map<Int, String>, Map<Int, List<Float>>> {
    if (lyricTexts.isEmpty()) return emptyMap<Int, String>() to emptyMap()
    val normalizedLyrics = lyricTexts.map { normalizeLyricText(it) }
    val labels = mutableMapOf<Int, String>()
    val starts = mutableMapOf<Int, List<Float>>()
    // Every chord label in sheet order, for the order-based fallback below.
    val ordered = mutableListOf<Pair<String, List<Float>>>()
    var searchFrom = 0
    var pendingChords: String? = null
    var pendingCount = 0

    fun tokensOf(line: String): List<Pair<String, Int>> =
        Regex("""\S+""").findAll(line).map { it.value to it.range.first }.toList()

    val lines = sheet.plainText.lines()
    var i = 0
    while (i < lines.size) {
        val line = lines[i]
        // A bar line from an interlude ("|F#m  |Dmaj7  |") carries chords
        // with no lyric under them; hold them for the next sung line.
        if (isBarLine(line)) {
            val barChords = line.replace("|", " ").trim()
                .replace(Regex("""\s+"""), "   ")
            if (barChords.isNotBlank()) {
                pendingCount += barChords.split(Regex("""\s+""")).size
                pendingChords =
                    listOfNotNull(pendingChords, barChords).joinToString("   ")
            }
            i++
            continue
        }
        if (!isChordLine(line, sheet.chords)) {
            i++
            continue
        }
        val chordLabel = line.trim().replace(Regex("""\s+"""), "   ")
        // The lyric this chord line belongs to is the next sung line; a
        // chord line with no lyric under it (an intro) is held over and
        // shown above the next matched line instead of being dropped.
        var j = i + 1
        while (j < lines.size && lines[j].isBlank()) j++
        val next = lines.getOrNull(j)
        if (next != null && isTabLine(next)) {
            // A fingering diagram printed as tab staff, not a lyric: the
            // chord names above it are a legend, not a progression.
            i = j + 1
            continue
        }
        if (next == null || isChordLine(next, sheet.chords) || isSectionHeader(next)) {
            pendingCount += tokensOf(line).size
            pendingChords = listOfNotNull(pendingChords, chordLabel).joinToString("   ")
            i++
            continue
        }
        val label = listOfNotNull(pendingChords, chordLabel).joinToString("   ")
        val lyricLength = maxOf(1, next.trimEnd().length)
        var lastStart = 0f
        val labelStarts = List(pendingCount) { 0f } + tokensOf(line).map { (_, column) ->
            val fraction = (column.toFloat() / lyricLength).coerceIn(0f, 0.95f)
            lastStart = maxOf(lastStart, fraction)
            lastStart
        }
        ordered += label to labelStarts
        val target = normalizeLyricText(next)
        val match = findLyricMatch(normalizedLyrics, target, searchFrom)
            ?: findLyricMatch(normalizedLyrics, target, 0)
        if (match != null) {
            labels[match] = listOfNotNull(labels[match], label).joinToString("   ")
            starts[match] = (starts[match].orEmpty() + labelStarts).sorted()
            searchFrom = match + 1
            pendingChords = null
            pendingCount = 0
        }
        i = j + 1
    }
    // When the sheet and the synced lyrics are written in different scripts
    // — a romaji chord sheet over kanji lyrics, say — almost no line matches
    // by text. The song's shape is the same either way, so lay the chord
    // labels over the lyric lines in order, spread evenly across the song.
    if (labels.size < lyricTexts.size * 0.3 && ordered.size >= 4) {
        val spread = mutableMapOf<Int, String>()
        val spreadStarts = mutableMapOf<Int, List<Float>>()
        // Spread by the song's clock, not by line count: lines are not
        // evenly spaced in time, and count-based spreading is what made
        // the chords land at random against the music. The clock here is
        // sung time, though — each gap between lines counts for at most
        // six seconds, so a long intro or interlude does not pull a stack
        // of chord labels onto the lines around it, where nobody is
        // singing the chords they belong to.
        val sungTimesMs = if (lyricTimesMs.size == lyricTexts.size &&
            lyricTimesMs.isNotEmpty()
        ) {
            val effective = ArrayList<Long>(lyricTimesMs.size)
            var accumulated = 0L
            lyricTimesMs.forEachIndexed { index, timeMs ->
                if (index > 0) {
                    accumulated += (timeMs - lyricTimesMs[index - 1])
                        .coerceIn(0L, 6_000L)
                }
                effective += accumulated
            }
            effective
        } else {
            emptyList()
        }
        ordered.forEachIndexed { index, (label, labelStarts) ->
            val fraction = if (ordered.size == 1) {
                0.0
            } else {
                index.toDouble() / (ordered.size - 1)
            }
            val target = if (sungTimesMs.isNotEmpty() &&
                sungTimesMs.last() > 0L
            ) {
                val wanted = fraction * sungTimesMs.last()
                sungTimesMs.indices.minByOrNull {
                    kotlin.math.abs(sungTimesMs[it] - wanted)
                } ?: 0
            } else {
                (fraction * (lyricTexts.size - 1)).toInt()
            }
            spread[target] = listOfNotNull(spread[target], label).joinToString("   ")
            spreadStarts[target] =
                (spreadStarts[target].orEmpty() + labelStarts).sorted()
        }
        if (spread.size > labels.size) return spread to spreadStarts
    }
    return labels to starts
}

private fun isTabLine(line: String): Boolean =
    Regex("""^[eBGDAE]\|""").containsMatchIn(line.trim())

private fun isBarLine(line: String): Boolean {
    val trimmed = line.trim()
    return trimmed.startsWith("|") && trimmed.endsWith("|") && trimmed.length > 2
}

private fun normalizeLyricText(text: String): String =
    text.lowercase()
        .replace(Regex("""[^a-z0-9 ]"""), " ")
        .replace(Regex("""\s+"""), " ")
        .trim()

private fun findLyricMatch(
    normalizedLyrics: List<String>,
    target: String,
    from: Int,
): Int? {
    if (target.isBlank()) return null
    for (index in from until normalizedLyrics.size) {
        val candidate = normalizedLyrics[index]
        if (candidate.isBlank()) continue
        if (candidate == target || candidate.contains(target) || target.contains(candidate)) {
            return index
        }
    }
    // Loose match: most of the words in common, for lines the two sources
    // punctuate or romanize slightly differently.
    val targetWords = target.split(' ').filter { it.length > 2 }.toSet()
    if (targetWords.size < 3) return null
    var best: Int? = null
    var bestScore = 0.0
    for (index in from until normalizedLyrics.size) {
        val words = normalizedLyrics[index].split(' ').filter { it.length > 2 }.toSet()
        if (words.isEmpty()) continue
        val score = targetWords.intersect(words).size.toDouble() /
            maxOf(targetWords.size, words.size)
        if (score > bestScore) {
            bestScore = score
            best = index
        }
    }
    return best?.takeIf { bestScore >= 0.6 }
}

private fun isSectionHeader(line: String): Boolean {
    val trimmed = line.trim()
    return trimmed.startsWith("[") && trimmed.endsWith("]")
}

private fun isChordLine(line: String, knownChords: List<String>): Boolean {
    val tokens = line.trim().split(Regex("""\s+""")).filter { it.isNotBlank() }
    if (tokens.isEmpty()) return false
    val chordPattern = Regex(
        """^[A-G](?:#|b)?(?:maj|min|m|dim|aug|sus|add)?[0-9]*(?:/[A-G](?:#|b)?)?$""",
    )
    var chordTokens = 0
    for (token in tokens) {
        when {
            token in knownChords || chordPattern.matches(token) -> chordTokens++
            token in setOf("|", "-", "/", "x2", "x3", "x4", "(x2)", "(x3)", "(x4)") -> Unit
            else -> return false
        }
    }
    return chordTokens > 0
}
