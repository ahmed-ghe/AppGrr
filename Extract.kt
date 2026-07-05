import java.io.File

fun main() {
    val transcriptFile = File("C:/Users/RAYANE/.gemini/antigravity/brain/5c32e6f4-f5a5-45fe-a8f2-d5f7117e9bb8/.system_generated/logs/transcript_full.jsonl")
    if (!transcriptFile.exists()) {
        println("Transcript file not found!")
        return
    }
    
    val lines = transcriptFile.readLines()
    var count = 0
    for (line in lines) {
        if (line.contains("\"type\":\"USER_INPUT\"")) {
            count++
            File("C:/Users/RAYANE/.gemini/antigravity/brain/5c32e6f4-f5a5-45fe-a8f2-d5f7117e9bb8/user_input_$count.json").writeText(line)
        }
    }
    println("Extracted $count user inputs.")
}
