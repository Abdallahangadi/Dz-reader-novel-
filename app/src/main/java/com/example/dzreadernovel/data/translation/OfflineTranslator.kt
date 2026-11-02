package com.example.dzreadernovel.data.translation

import com.example.dzreadernovel.model.DictionaryEntry

object OfflineTranslator {

    private val lexicon = mapOf(
        "beyonder" to DictionaryEntry("beyonder", "متجاوز / خارق للعادة", "noun", "A human who has consumed a sequence potion to gain supernatural powers.", "He became a Sequence 9 Beyonder."),
        "sequence" to DictionaryEntry("sequence", "تسلسل", "noun", "The pathway of supernatural power in mystical arts.", "The Seer sequence grants insight into fate."),
        "qi" to DictionaryEntry("qi", "تشي / طاقة الحياة", "noun", "Cosmic life-force energy used in cultivation.", "Circulate your Qi through the meridians."),
        "mana" to DictionaryEntry("mana", "مانا / طاقة سحرية", "noun", "Magical energy reserve used to cast spells.", "His mana core pulsed with blue radiance."),
        "cultivation" to DictionaryEntry("cultivation", "زراعة / صقل الذات", "noun", "The Taoist spiritual martial art of refining one's body and soul to achieve immortality.", "Years of secluded cultivation bore fruit."),
        "dungeon" to DictionaryEntry("dungeon", "زنزانة / سراديب الوحوش", "noun", "A magical subterranean labyrinth full of monsters and treasures.", "The S-rank dungeon gate appeared above the capital."),
        "sovereign" to DictionaryEntry("sovereign", "حاكم مطلق / سيد أعلى", "noun", "A ruler or entity of supreme power.", "The ancient sovereign opened his eyes."),
        "shadow" to DictionaryEntry("shadow", "ظل", "noun", "Dark silhouette or shade imbued with magical resonance.", "His shadow detached itself and moved silently."),
        "divine" to DictionaryEntry("divine", "إلهي / مقدس", "adjective", "Of, from, or like God or a deity.", "A divine radiance enveloped the altar."),
        "apotheosis" to DictionaryEntry("apotheosis", "بلوغ الإلوهية", "noun", "Ascension to the status of a god.", "His ritual of apotheosis shook the cosmos."),
        "grimoire" to DictionaryEntry("grimoire", "كتاب التعاويذ السحرية", "noun", "A book of magic spells and incantations.", "The leather-bound grimoire flapped its pages."),
        "astral" to DictionaryEntry("astral", "نجمي / بعد الأرواح", "adjective", "Relating to a celestial or supernatural plane of existence.", "They projected their spirits into the astral plane."),
        "monarch" to DictionaryEntry("monarch", "ملك / عاهل", "noun", "A supreme ruler or primordial king.", "The Shadow Monarch wielded the legion of the dead."),
        "constellation" to DictionaryEntry("constellation", "كوكبة نجمية / كائنات عُليا", "noun", "Mythic sponsors watching the world scenario.", "The Constellation 'Demon-like Judge of Fire' is watching."),
        "scenario" to DictionaryEntry("scenario", "سيناريو / اختبار كوني", "noun", "A survival ordeal imposed upon humanity.", "Clear the main scenario within three days."),
        "meridian" to DictionaryEntry("meridian", "خط مسار الطاقة", "noun", "Energy channels within the body in cultivation.", "All twelve meridians were cleansed and opened."),
        "elixir" to DictionaryEntry("elixir", "إكسير سحري", "noun", "A magical potion granting healing, vitality, or breakthrough.", "He swallowed the Nine Heavens Elixir."),
        "artifact" to DictionaryEntry("artifact", "أثر أثري / سلاح مقدس", "noun", "An enchanted item forged with ancient power.", "The sealed artifact demanded a steep price."),
        "awakening" to DictionaryEntry("awakening", "يقظة / استيقاظ القدرة", "noun", "The moment a dormant superpower awakens.", "Her awakening transformed the battlefield."),
        "hunter" to DictionaryEntry("hunter", "صياد وحوش", "noun", "A person gifted with supernatural powers to combat dungeon rifts.", "The world's highest-ranking hunter stepped forward."),
        "talisman" to DictionaryEntry("talisman", "طلسم / تميمة سحرية", "noun", "An inscribed token believed to bring protection or magical spells.", "He burned the paper talisman to conjure lightning."),
        "alchemist" to DictionaryEntry("alchemist", "خبير خيمياء وصانع حبوب", "noun", "One who refines medicinal pills and magical concoctions.", "The Grandmaster Alchemist concocted the pill."),
        "immortal" to DictionaryEntry("immortal", "خالد / كائن لا يموت", "noun/adj", "A cultivator who transcended mortality.", "The immortals gazed down from Mount Kunlun."),
        "realm" to DictionaryEntry("realm", "عالم / نطاق القوة", "noun", "A domain of existence or tier of advancement.", "He finally stepped into the Core Formation realm.")
    )

    private val commonWords = mapOf(
        "the" to "الـ",
        "and" to "و",
        "of" to "من",
        "in" to "في",
        "to" to "إلى",
        "a" to "",
        "an" to "",
        "is" to "هو",
        "was" to "كان",
        "were" to "كانوا",
        "with" to "مع",
        "for" to "لـ",
        "as" to "مثل",
        "on" to "على",
        "at" to "عند",
        "by" to "بواسطة",
        "from" to "من",
        "up" to "أعلى",
        "about" to "حول",
        "into" to "إلى داخل",
        "through" to "من خلال",
        "after" to "بعد",
        "over" to "فوق",
        "between" to "بين",
        "out" to "خارج",
        "against" to "ضد",
        "during" to "أثناء",
        "without" to "بدون",
        "before" to "قبل",
        "under" to "تحت",
        "around" to "حول",
        "among" to "بين",
        "he" to "هو",
        "she" to "هي",
        "they" to "هم",
        "it" to "هو/هي",
        "his" to "له / خاصته",
        "her" to "لها",
        "their" to "لهم",
        "sword" to "سيف",
        "blade" to "نصل",
        "darkness" to "الظلام",
        "light" to "الضوء",
        "fire" to "نار",
        "flame" to "لهب",
        "ice" to "جليد",
        "thunder" to "رعد",
        "blood" to "دم",
        "eyes" to "عيون",
        "heart" to "قلب",
        "soul" to "روح",
        "mind" to "عقل",
        "power" to "قوة",
        "strength" to "بأس",
        "night" to "ليل",
        "sky" to "سماء",
        "heaven" to "سماء / فردوس",
        "earth" to "أرض",
        "city" to "مدينة",
        "world" to "عالم",
        "door" to "باب",
        "voice" to "صوت",
        "whisper" to "همس",
        "smile" to "ابتسامة",
        "silence" to "صمت",
        "death" to "موت",
        "life" to "حياة",
        "fog" to "ضباب",
        "crimson" to "قرمزي"
    )

    fun lookup(query: String): DictionaryEntry? {
        val clean = query.trim().lowercase().replace(Regex("[^a-z]"), "")
        return lexicon[clean] ?: commonWords[clean]?.let { arabicTrans ->
            DictionaryEntry(
                word = clean,
                arabic = arabicTrans,
                partOfSpeech = "vocabulary",
                definition = "Basic translated vocabulary entry.",
                example = "Common novel term used in context."
            )
        }
    }

    /**
     * Translates an arbitrary English phrase or sentence to Arabic using an offline dictionary and grammar heuristics.
     */
    fun translateOffline(text: String): String {
        if (text.isBlank()) return ""
        val tokens = text.split(" ")
        val translatedTokens = tokens.map { token ->
            val clean = token.lowercase().replace(Regex("[^a-z]"), "")
            val entry = lexicon[clean] ?: commonWords[clean]?.let { ar -> DictionaryEntry(clean, ar, "", "", "") }
            if (entry != null) {
                // Preserve punctuation
                val punctuation = token.filter { !it.isLetterOrDigit() }
                "${entry.arabic}$punctuation"
            } else {
                token
            }
        }
        return translatedTokens.joinToString(" ")
    }
}
