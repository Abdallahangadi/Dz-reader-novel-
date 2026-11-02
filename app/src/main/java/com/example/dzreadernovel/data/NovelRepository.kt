package com.example.dzreadernovel.data

import com.example.dzreadernovel.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class NovelRepository {

    private val _novels = MutableStateFlow<List<Novel>>(emptyList())
    val novels: StateFlow<List<Novel>> = _novels.asStateFlow()

    private val _chapters = MutableStateFlow<Map<String, List<Chapter>>>(emptyMap())
    val chapters: StateFlow<Map<String, List<Chapter>>> = _chapters.asStateFlow()

    private val _bookmarks = MutableStateFlow<List<Bookmark>>(emptyList())
    val bookmarks: StateFlow<List<Bookmark>> = _bookmarks.asStateFlow()

    init {
        initSampleData()
    }

    private fun initSampleData() {
        val sampleNovels = listOf(
            Novel(
                id = "lotm",
                title = "Lord of the Mysteries",
                titleAr = "سيد الغموض",
                author = "Cuttlefish That Loves Diving",
                description = "Waking up to be faced with a string of mysteries, Zhou Mingrui finds himself reincarnated as Klein Moretti in an alternate Victorian-era world filled with machinery, cannons, dreadnoughts, airships, and potions, divinations, hexes, tarot cards, and sealed artifacts.",
                descriptionAr = "استيقظ ليجد نفسه محاطاً بسلسلة من الألغاز الغامضة، يكتشف تشو مينغ روي أنه تجسد كـ كلاين موريتي في عالم بديل من الحقبة الفيكتورية مليء بالآلات البخارية والمدافع والمناطيد، إلى جانب جرعات القوة الخارقة، والتنجيم، وبطاقات التاروت، والآثار المختومة المرعبة.",
                genres = listOf("Mystery", "Steampunk", "Supernatural", "Fantasy", "Eldritch"),
                status = NovelStatus.COMPLETED,
                rating = 4.95f,
                sourceName = "DZ WebNovel Hub",
                inLibrary = true,
                category = LibraryCategory.READING,
                totalChapters = 1432,
                unreadChapters = 1430,
                lastReadChapterId = "lotm_c1",
                lastReadChapterTitle = "Chapter 1: Crimson",
                lastReadProgress = 0.45f,
                lastReadTimestamp = System.currentTimeMillis() - 1000 * 60 * 35,
                coverAccentHex = 0xFF574B90
            ),
            Novel(
                id = "shadow_slave",
                title = "Shadow Slave",
                titleAr = "عبد الظل",
                author = "Guiltythree",
                description = "Growing up in poverty, Sunny never expected anything good from life. However, even he did not anticipate being chosen by the Nightmare Spell and awakened as a slave of shadows in a dead realm.",
                descriptionAr = "نشأ صني في الفقر المدقع، ولم يتوقع يوماً أي خير من الحياة. ومع ذلك، لم يتخيل أبداً أن يتم اختياره بواسطة تعويذة الكابوس، ليستيقظ حاملاً لقباً ملعوناً كـ عبد للظلال في عالم الموت والأهوال.",
                genres = listOf("Action", "Dark Fantasy", "LitRPG", "Survival", "Psychological"),
                status = NovelStatus.ONGOING,
                rating = 4.92f,
                sourceName = "WuxiaWorld Archive",
                inLibrary = true,
                category = LibraryCategory.FAVORITES,
                totalChapters = 1880,
                unreadChapters = 1878,
                lastReadChapterId = "shadow_c1",
                lastReadChapterTitle = "Chapter 1: Nightmare",
                lastReadProgress = 0.85f,
                lastReadTimestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 2,
                coverAccentHex = 0xFF2C3E50
            ),
            Novel(
                id = "reverend_insanity",
                title = "Reverend Insanity",
                titleAr = "قسيس الجنون (غو الخالد)",
                author = "Gu Zhen Ren",
                description = "Fang Yuan is a villain who used the Spring Autumn Cicada to rebirth five hundred years into the past. With supreme wit, cold resolve, and mastery over Gu worms, he strives to attain eternal immortality.",
                descriptionAr = "فانغ يوان هو شرير عتيد استخدم حشرة سيكادا ربيع الخريف للولادة من جديد إلى الوراء خمسمائة عام. وبفضل عقليته الباردة ودهاءه الخارق وتحكمه في ديدان الغو السحرية، يخوض طريقاً لا يرحم لتحقيق الخلود الأبدي.",
                genres = listOf("Cultivation", "Xianxia", "Dark", "Strategy", "Action"),
                status = NovelStatus.ONGOING,
                rating = 4.97f,
                sourceName = "DZ WebNovel Hub",
                inLibrary = true,
                category = LibraryCategory.READING,
                totalChapters = 2334,
                unreadChapters = 2332,
                lastReadChapterId = "ri_c1",
                lastReadChapterTitle = "Chapter 1: The Heart of a Demon Never Regrets",
                lastReadProgress = 0.20f,
                lastReadTimestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 24,
                coverAccentHex = 0xFF7D1128
            ),
            Novel(
                id = "tbate",
                title = "The Beginning After the End",
                titleAr = "البداية بعد النهاية",
                author = "TurtleMe",
                description = "King Grey has unrivaled strength, wealth, and prestige in a world governed by martial ability. However, solitude lingers behind him. Reborn into a new magical world as Arthur Leywin, he resolves to correct past regrets.",
                descriptionAr = "امتلك الملك غراي قوة لا نظير لها وثروة ومكانة في عالم تحكمه الفنون القتالية، لكن الوحدة ظلت تلازمه. بعد ولادته من جديد في عالم سحري باسم آرثر ليوين، يقرر تصحيح أخطاء ماضيه وحماية أحبائه.",
                genres = listOf("Fantasy", "Magic", "Adventure", "Reincarnation", "Action"),
                status = NovelStatus.ONGOING,
                rating = 4.88f,
                sourceName = "RoyalRoad Archive",
                inLibrary = false,
                category = LibraryCategory.PLAN_TO_READ,
                totalChapters = 485,
                unreadChapters = 485,
                coverAccentHex = 0xFF00CEC9
            ),
            Novel(
                id = "orv",
                title = "Omniscient Reader's Viewpoint",
                titleAr = "وجهة نظر القارئ العليم",
                author = "Sing Shong",
                description = "Only I know the end of this world. One day, our protagonist Dokja finds himself stuck in the world of his favorite web novel, 'Three Ways to Survive the Apocalypse'. Only he knows how to survive.",
                descriptionAr = "أنا وحدي أعرف نهاية هذا العالم. في أحد الأيام يجد دوكجا نفسه عالقاً داخل أحداث روايته المفضلة 'ثلاث طرق للنجاة من نهاية العالم'. والوحيد القادر على إنقاذ البشرية هو قارئ الرواية الأصلي.",
                genres = listOf("Action", "Apocalypse", "Constellations", "Psychological", "Supernatural"),
                status = NovelStatus.COMPLETED,
                rating = 4.94f,
                sourceName = "DZ WebNovel Hub",
                inLibrary = true,
                category = LibraryCategory.COMPLETED,
                totalChapters = 551,
                unreadChapters = 0,
                lastReadChapterId = "orv_c1",
                lastReadChapterTitle = "Chapter 1: Starting the Paid Service",
                lastReadProgress = 1.0f,
                lastReadTimestamp = System.currentTimeMillis() - 1000 * 60 * 60 * 48,
                coverAccentHex = 0xFF0984E3
            ),
            Novel(
                id = "solo_leveling",
                title = "Solo Leveling (Novel)",
                titleAr = "نهوض المستوى المنفرد",
                author = "Chugong",
                description = "10 years ago, after the Gate that connected the real world with the monster world opened, some ordinary people received the power to hunt monsters within the Gate. They are called Hunters. Sung Jinwoo becomes the Shadow Monarch.",
                descriptionAr = "منذ 10 سنوات، بعد أن فتحت البوابة التي ربطت العالم الحقيقي بعالم الوحوش، حصل بعض الناس العاديين على القوة لصيد الوحوش وأطلق عليهم الصيادون. سونغ جين وو، أضعف صياد في البشرية، يرتقي ليصبح حاكم الظلال الأعظم.",
                genres = listOf("Action", "Monsters", "Level Up", "Supernatural", "Urban Fantasy"),
                status = NovelStatus.COMPLETED,
                rating = 4.90f,
                sourceName = "DZ WebNovel Hub",
                inLibrary = false,
                category = LibraryCategory.COMPLETED,
                totalChapters = 270,
                unreadChapters = 270,
                coverAccentHex = 0xFF6C5CE7
            )
        )

        val sampleChaptersMap = mutableMapOf<String, List<Chapter>>()

        // Chapters for Lord of the Mysteries
        sampleChaptersMap["lotm"] = listOf(
            Chapter(
                id = "lotm_c1",
                novelId = "lotm",
                chapterNumber = 1,
                title = "Chapter 1: Crimson",
                titleAr = "الفصل 1: القرمزي",
                releaseDate = "2024-03-01",
                wordCount = 2840,
                isRead = true,
                isDownloaded = true,
                downloadProgress = 1.0f,
                lastScrollPosition = 0.45f,
                paragraphsEn = listOf(
                    "Pain. How much it hurts! My head feels like it's being ripped apart.",
                    "The dizzying pain felt as though someone had struck him fiercely with a wooden club, or repeatedly jabbed his temple with a rusted iron rod.",
                    "In the daze, Zhou Mingrui slowly regained consciousness. He instinctively tried to touch his forehead, but discovered that his hands were weak and trembling.",
                    "Around him was thick silence, accompanied by a pungent scent of gunpowder mixed with iron blood.",
                    "He opened his eyes with great difficulty. What met his gaze was not the modern ceiling or glowing computer screen, but a circular oak desk, an oil lamp with brass gears, and a bizarre revolving cylinder revolver lying quietly in front of him.",
                    "Outside the arched oriel window, the veil of night was deep, but hanging high above the sky was a giant, round moon emitting a blood-red, crimson glow.",
                    "A crimson moon? Zhou Mingrui's heart thumped frantically.",
                    "Fragmented memories not belonging to him suddenly surged into his brain like a tidal wave: Klein Moretti, the University of Hoy history graduate, the mysterious notebook from the Fourth Epoch, and the irreversible gunshot wound..."
                ),
                paragraphsAr = listOf(
                    "ألم. يا له من ألم مبرح! أشعر برأسي وكأنه يتمزق إلى أشلاء.",
                    "كان الألم المدوخ شبيهاً بضربة قاسية بهراوة خشبية غليظة، أو كأن شخصاً يطعن صدغه مراراً بقضيب حديدي صدئ.",
                    "وسط هذه الدوامة، استعاد تشو مينغ روي وعيه ببطء. حاول غريزياً لمس جبهته، لكنه اكتشف أن يديه ضعيفتان وترتجفان بشدة.",
                    "عم المكان صمت ثقيل خانق، مصحوباً برائحة نفاذة لبارود ممزوج بدماء حديدية طازجة.",
                    "فتح عينيه بصعوبة بالغة. ما قابله لم يكن سقف شقته الحديثة ولا شاشة حاسوبه المضيئة، بل طاولة دائرية من خشب البلوط، ومصباح كيروسين بتروس نحاسية عتيقة، ومسدس أسطواني غريب يرقد في صمت أمامه.",
                    "خلف النافذة المقوسة، كان وشاح الليل يلف العالم، لكن في كبد السماء، كان هناك قمر عملاق مستدير يشع بضوء قرمزي دموي مرعب.",
                    "قمر قرمزي؟! خفق قلب تشو مينغ روي بجنون.",
                    "وفجأة، تدفقت ذكريات ممزقة لا تخصه إلى داخل دماغه كأمواج الطوفان: كلاين موريتي، خريج قسم التاريخ بجامعة هوي، المخطوطة الغامضة من الحقبة الرابعة، وطلقة الرصاص القاتلة التي لا رجعة منها..."
                )
            ),
            Chapter(
                id = "lotm_c2",
                novelId = "lotm",
                chapterNumber = 2,
                title = "Chapter 2: The Situation",
                titleAr = "الفصل 2: الموقف الراهن",
                releaseDate = "2024-03-02",
                wordCount = 2650,
                isRead = false,
                isDownloaded = true,
                downloadProgress = 1.0f,
                paragraphsEn = listOf(
                    "Zhou Mingrui forced himself to calm down. He picked up the copper-framed mirror on the vanity.",
                    "Reflected in the glass was a young man with black hair, brown eyes, and sharp features. His left temple bore a frightening circular hole from a bullet, yet strange white filaments were actively weaving the wound closed.",
                    "Mysticism, occultism, the Sequence potions... Klein had sought powers beyond common comprehension to uncover ancient secrets.",
                    "He took a deep breath, clutching the tarot cards on the table. The Fool card stared back at him with a strange aura.",
                    "'Since I cannot go back for now, I must survive this madness first,' he whispered to the silence."
                ),
                paragraphsAr = listOf(
                    "أجبر تشو مينغ روي نفسه على الهدوء التام. التقط المرآة ذات الإطار النحاسي الموضوعة على منضدة الزينة.",
                    "انعكست في الزجاج صورة شاب بشعر أسود وعينين بنيتين وملامح حادة. كان صدغه الأيسر يحمل فجوة دائرية مرعبة ناتجة عن رصاصة، ومع ذلك كانت خيوط بيضاء غريبة تنسج الجرح بنشاط لتغلقه تماماً.",
                    "التصوف، علوم الغيبيات، جرعات التسلسل... لقد بحث كلاين عن قوى تتجاوز الإدراك البشري لكشف أسرار العصور القديمة.",
                    "أخذ نفساً عميقاً وأمسك ببطاقات التاروت على الطاولة. كانت بطاقة 'الأحمق' تنظر إليه بهالة غامضة عجيبة.",
                    "همس في الصمت: 'بما أنني لا أستطيع العودة الآن، يجب أن أنجو أولاً وسط هذا الجنون القادم'."
                )
            ),
            Chapter(
                id = "lotm_c3",
                novelId = "lotm",
                chapterNumber = 3,
                title = "Chapter 3: The Gathering Above the Gray Fog",
                titleAr = "الفصل 3: التجمع فوق الضباب الرمادي",
                releaseDate = "2024-03-03",
                wordCount = 3100,
                isRead = false,
                isDownloaded = false,
                downloadProgress = 0f,
                paragraphsEn = listOf(
                    "Four steps counterclockwise. Four incantations in the ancient Hermes tongue.",
                    "A boundless, silent gray fog surged beneath his feet. Towering above the fog were solemn Greek pillars and a divine, bronze palace of giants.",
                    "Klein sat at the head of the long bronze table as the self-proclaimed 'Fool', awaiting the destined guests drawn into the mystical fog."
                ),
                paragraphsAr = listOf(
                    "أربع خطوات عكس اتجاه عقارب الساعة. وأربع تعويذات بلسان هيرميس القديم.",
                    "تدفق ضباب رمادي لا حدود له في صمت مهيب تحت قدميه. وارتفعت فوق الضباب أعمدة إغريقية شاهقة وقصر برونزي إلهي للعمالقة الأسطوريين.",
                    "جلس كلاين على رأس الطاولة البرونزية الطويلة متقمصاً شخصية 'الأحمق'، في انتظار الضيوف المقدرين الذين استُدرجوا إلى قلب الضباب السحري."
                )
            )
        )

        // Chapters for Shadow Slave
        sampleChaptersMap["shadow_slave"] = listOf(
            Chapter(
                id = "shadow_c1",
                novelId = "shadow_slave",
                chapterNumber = 1,
                title = "Chapter 1: Nightmare",
                titleAr = "الفصل 1: الكابوس",
                releaseDate = "2024-02-15",
                wordCount = 2410,
                isRead = true,
                isDownloaded = true,
                downloadProgress = 1.0f,
                lastScrollPosition = 0.85f,
                paragraphsEn = listOf(
                    "Sunny had always considered himself a very lucky person. For example, he hadn't starved to death in the outskirts, which was already an incredible achievement.",
                    "However, his luck seemed to have run out on this rainy Tuesday morning.",
                    "A soft, mechanical chime resonated directly inside his auditory cortex: [Aspirant Sunny, welcome to the First Nightmare].",
                    "He blinked and the dilapidated alley disappeared. In its place was a frozen blizzard mountain pass, wolves howling in the gloom, and heavy iron chains binding his wrists and ankles.",
                    "His True Name was sealed, his aspect was unknown, and around him lay the shivering slaves of a sacrificial caravan doomed to perish."
                ),
                paragraphsAr = listOf(
                    "لطالما اعتبر صني نفسه شخصاً محظوظاً للغاية. على سبيل المثال، لم يمت جوعاً في ضواحي المدينة الفقيرة، وكان ذلك وحده إنجازاً مذهلاً.",
                    "ومع ذلك، بدا أن حظه قد نفد تماماً في هذا الصباح الماطر من يوم الثلاثاء.",
                    "تردد رنين ناعم وميكانيكي مباشرة في قشرة دماغه السمعية: [الطامح صني، مرحباً بك في الكابوس الأول].",
                    "رمش بعينيه فاختفى الزقاق المتهالك. وحل محله ممر جبلي عاصف بالثلوج المتجمدة، وذئاب تعوي في العتمة، وسلاسل حديدية ثقيلة تقيد معصميه وكاحليه.",
                    "كان اسمه الحقيقي مختوماً، وقدرته مجهولة، ومن حوله يرقد العبيد المرتجفون في قافلة قرابين كُتب عليها الفناء."
                )
            ),
            Chapter(
                id = "shadow_c2",
                novelId = "shadow_slave",
                chapterNumber = 2,
                title = "Chapter 2: Mountain Tyrant",
                titleAr = "الفصل 2: طاغية الجبل",
                releaseDate = "2024-02-16",
                wordCount = 2520,
                isRead = false,
                isDownloaded = false,
                downloadProgress = 0f,
                paragraphsEn = listOf(
                    "The snow was freezing, biting through his rags like thousands of icy needles.",
                    "In front of the convoy, an enormous mountain beast with four crimson eyes tore through the blizzard.",
                    "Sunny gripped a sharp piece of jagged stone. In this merciless world, only the cunning survive."
                ),
                paragraphsAr = listOf(
                    "كان الثلج يقرص جسده كالجليد القاتل، نافذاً من خلال أسماله البالية كآلاف الإبر المجمدة.",
                    "وأمام القافلة، اخترق وحش جبلي ضخم بأربعة أعين قرمزية جدار العاصفة الثلجية الهادر.",
                    "قبض صني على شظية حجرية مسننة وحادة. في هذا العالم القاسي، المكر وحده هو طريق النجاة."
                )
            )
        )

        // Chapters for Reverend Insanity
        sampleChaptersMap["reverend_insanity"] = listOf(
            Chapter(
                id = "ri_c1",
                novelId = "reverend_insanity",
                chapterNumber = 1,
                title = "Chapter 1: The Heart of a Demon Never Regrets",
                titleAr = "الفصل 1: قلب الشيطان لا يندم أبداً",
                releaseDate = "2024-01-10",
                wordCount = 2950,
                isRead = true,
                isDownloaded = true,
                downloadProgress = 1.0f,
                lastScrollPosition = 0.20f,
                paragraphsEn = listOf(
                    "'Fang Yuan, quietly hand over the Spring Autumn Cicada, and we shall grant you a painless death!' shouted the righteous sect leaders who surrounded the mountain peak.",
                    "Surrounded by thousands of righteous cultivators, Fang Yuan smiled calmly, his clothes stained in blood, yet his gaze as tranquil as an ancient well.",
                    "'Pain? Death? To a demon like me who has traversed five hundred years, what are life and death? If this life is ended, let the river of time wash it clean!'",
                    "With a resounding blast, he detonated his mortal body, and the emerald wings of the Cicada flashed through the temporal void, reversing the wheel of destiny."
                ),
                paragraphsAr = listOf(
                    "'فانغ يوان، سلّم حشرة سيكادا ربيع الخريف في هدوء، وسنمنحك موتاً خفيفاً بلا عذاب!' صرخ قادة الطوائف المستقيمة المحاصرون لقمة الجبل.",
                    "محاطاً بآلاف المزارعين الصالحين، ابتسم فانغ يوان بهدوء، وكانت ثيابه ملطخة بالدماء، لكن نظرته ظلت ساكنة كبئر أثرية عميقة.",
                    "'ألم؟ موت؟ بالنسبة لشيطان مثلي جاب العالم طوال خمسمائة عام، ماذا يعني الموت والحياة؟ إن انتهت هذه الحياة، فلتغسلها أمواج نهر الزمن العظيم!'",
                    "ومع دوي انفجار مدوٍ، فجر جسده الفاني، ولمعت الأجنحة الزمردية لحشرة السيكادا عبر الفراغ الزمني، عاكسة عجلة المصير إلى الوراء."
                )
            )
        )

        // Chapters for ORV
        sampleChaptersMap["orv"] = listOf(
            Chapter(
                id = "orv_c1",
                novelId = "orv",
                chapterNumber = 1,
                title = "Chapter 1: Starting the Paid Service",
                titleAr = "الفصل 1: بدء الخدمة المدفوعة",
                releaseDate = "2024-01-01",
                wordCount = 2700,
                isRead = true,
                isDownloaded = true,
                downloadProgress = 1.0f,
                lastScrollPosition = 1.0f,
                paragraphsEn = listOf(
                    "'There are three ways to survive in a ruined world. Now, I have forgotten a few, but one thing is certain: the fact that you who are reading this will survive.'",
                    "Kim Dokja looked at the final epilogue of the novel on his subway ride home from work. The counter reached chapter 3149. Views: 1.",
                    "At that exact second, 7:00 PM, the subway lights blinked out violently, and a strange horned Dokkaebi manifested floating in the air."
                ),
                paragraphsAr = listOf(
                    "'هناك ثلاث طرق للنجاة في عالم محطم. الآن، نسيت بعضاً منها، لكن ثمة حقيقة واحدة مؤكدة: أنت الذي تقرأ هذا الكلام ستنجو بالتأكيد.'",
                    "نظر كيم دوكجا إلى الخاتمة الأخيرة للرواية وهو في قطار الأنفاق عائداً من عمله. وصل العداد للفصل 3149. وعدد المشاهدات: 1 فقط.",
                    "وفي تلك اللحظة بالذات، في تمام السابعة مساءً، انطفأت أضواء القطار بعنف، وظهر كائن دوكايبي ذو قرون غريب يطفو في الهواء ممسكاً بمصير الركاب."
                )
            )
        )

        _novels.value = sampleNovels
        _chapters.value = sampleChaptersMap

        // Initial bookmarks
        _bookmarks.value = listOf(
            Bookmark(
                id = "bm_1",
                novelId = "lotm",
                chapterId = "lotm_c1",
                chapterTitle = "Chapter 1: Crimson",
                paragraphIndex = 5,
                snippet = "Outside the arched oriel window... a giant round moon emitting a blood-red crimson glow.",
                note = "The iconic crimson moon awakening",
                timestamp = System.currentTimeMillis() - 1000 * 60 * 30
            )
        )
    }

    fun getNovel(id: String): Novel? = _novels.value.find { it.id == id }

    fun getChapters(novelId: String): List<Chapter> = _chapters.value[novelId] ?: emptyList()

    fun getChapter(novelId: String, chapterId: String): Chapter? =
        _chapters.value[novelId]?.find { it.id == chapterId }

    fun toggleLibrary(novelId: String, category: LibraryCategory = LibraryCategory.READING) {
        _novels.update { list ->
            list.map { novel ->
                if (novel.id == novelId) {
                    novel.copy(inLibrary = !novel.inLibrary, category = category)
                } else novel
            }
        }
    }

    fun updateNovelCategory(novelId: String, category: LibraryCategory) {
        _novels.update { list ->
            list.map { novel ->
                if (novel.id == novelId) {
                    novel.copy(category = category, inLibrary = true)
                } else novel
            }
        }
    }

    fun toggleDownloadChapter(novelId: String, chapterId: String) {
        _chapters.update { map ->
            val list = map[novelId] ?: return@update map
            val updated = list.map { ch ->
                if (ch.id == chapterId) {
                    val willBeDownloaded = !ch.isDownloaded
                    ch.copy(
                        isDownloaded = willBeDownloaded,
                        downloadProgress = if (willBeDownloaded) 1.0f else 0f
                    )
                } else ch
            }
            map + (novelId to updated)
        }
    }

    fun downloadAllChapters(novelId: String) {
        _chapters.update { map ->
            val list = map[novelId] ?: return@update map
            val updated = list.map { ch ->
                ch.copy(isDownloaded = true, downloadProgress = 1.0f)
            }
            map + (novelId to updated)
        }
    }

    fun updateReadingProgress(novelId: String, chapterId: String, progress: Float) {
        val chapter = _chapters.value[novelId]?.find { it.id == chapterId }
        val chapterTitle = chapter?.title ?: "Chapter"

        _novels.update { list ->
            list.map { novel ->
                if (novel.id == novelId) {
                    novel.copy(
                        lastReadChapterId = chapterId,
                        lastReadChapterTitle = chapterTitle,
                        lastReadProgress = progress,
                        lastReadTimestamp = System.currentTimeMillis()
                    )
                } else novel
            }
        }

        _chapters.update { map ->
            val list = map[novelId] ?: return@update map
            val updated = list.map { ch ->
                if (ch.id == chapterId) {
                    ch.copy(
                        isRead = progress >= 0.95f,
                        lastScrollPosition = progress
                    )
                } else ch
            }
            map + (novelId to updated)
        }
    }

    fun addBookmark(novelId: String, chapterId: String, chapterTitle: String, paragraphIndex: Int, snippet: String, note: String) {
        val newBookmark = Bookmark(
            id = "bm_${System.currentTimeMillis()}",
            novelId = novelId,
            chapterId = chapterId,
            chapterTitle = chapterTitle,
            paragraphIndex = paragraphIndex,
            snippet = snippet,
            note = note,
            timestamp = System.currentTimeMillis()
        )
        _bookmarks.update { listOf(newBookmark) + it }
    }

    fun removeBookmark(bookmarkId: String) {
        _bookmarks.update { it.filter { bm -> bm.id != bookmarkId } }
    }

    fun getDownloadedChaptersCount(): Int {
        return _chapters.value.values.flatten().count { it.isDownloaded }
    }

    fun getEstimatedStorageMb(): Float {
        val downloadedCount = getDownloadedChaptersCount()
        return downloadedCount * 0.42f + 1.8f
    }

    fun clearAllDownloads() {
        _chapters.update { map ->
            map.mapValues { (_, list) ->
                list.map { it.copy(isDownloaded = false, downloadProgress = 0f) }
            }
        }
    }
}
