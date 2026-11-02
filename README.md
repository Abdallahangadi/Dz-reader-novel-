# DZ Novel Reader (قارئ روايات DZ)

تطبيق متطور لقراءة وتحميل الروايات وروايات الويب (Light Novels & Web Novels) مع خاصية الترجمة بدون إنترنت مبني على أسلوب وتجربة مستخدم Tachiyomi، ومصمم خصيصاً لقراء الروايات مع دعم كامل للغة العربية.

## ✨ المميزات الرئيسية (Key Features)

### 1. مكتبة شخصية منظمة (Tachiyomi-Inspired Library)
- **رفوف وتصنيفات مرنة**: الكل، أقرأ حالياً (Reading)، مكتملة (Completed)، قائمة الانتظار (Plan to Read)، المفضلة (Favorites)، والفصول المحملة (Downloaded).
- **شارة الفصول غير المقروءة**: متابعة دقيقة لعدد الفصول المتبقية وشريط التقدم في كل رواية.
- **عرض شبكي وقائمي**: إمكانية التبديل بين العرض الشبكي (Grid View) وعرض القائمة (List View) بنقرة واحدة.
- **بحث فوري وتصفية**: تصفية فورية بحسب الاسم، الكاتب، أو التصنيف.

### 2. استكشاف ومصادر الروايات (Explore & Novel Sources)
- تصفح كتالوجات ومصادر الروايات العالمية (DZ WebNovel Hub, WuxiaWorld Archive, RoyalRoad Archive).
- تصفية حسب التصنيفات: الخيال (Fantasy)، الغموض (Mystery)، الزراعة والصقل (Cultivation / Xianxia)، الأكشن، و LitRPG.
- روايات شهيرة متوفرة بالكامل مثل *Lord of the Mysteries (سيد الغموض)*، *Shadow Slave (عبد الظل)*، *Reverend Insanity (قسيس الجنون)*، *Omniscient Reader's Viewpoint (وجهة نظر القارئ العليم)*، والمزيد.

### 3. قارئ الروايات التفاعلي (Immersive Novel Reader)
- **خاصية الترجمة بدون إنترنت (100% Offline Translation)**:
  - **النمط المترجم (Translated)**: قراءة الفصول بالترجمة العربية الكاملة والمنسقة.
  - **النمط الثنائي المتوازي (Bilingual Parallel)**: عرض الفقرة باللغة الإنجليزية متبوعة مباشرة بالترجمة العربية للمقارنة والتعلم.
  - **النمط الأصلي (Original EN)**: النص الإنجليزي الأصلي.
- **قاموس الروايات والمصطلحات الفورية (Offline Fantasy & Novel Lexicon)**:
  - نافذة منبثقة بنقرة واحدة لشرح وترجمة مصطلحات الروايات الخيالية الصعبة (مثل Beyonder, Sequence, Qi, Mana, Grimoire, Constellation, Apotheosis...).
- **سمات القراءة (Reader Themes)**:
  - أسود داكن (AMOLED Pure Black) لتوفير البطارية وإراحة العين.
  - رمادي ليلي (Dark Slate).
  - بني مريح للعين (Eye-Care Sepia).
  - ورقي دافئ (Warm Paper).
  - أبيض ناصع (Classic Light).
- **التحكم بالخطوط والمسافات**: تكبير وتصغير حجم الخط (Font Size) والمسافات بين الأسطر والفقرات.
- **أنماط القراءة**: التمرير العمودي المستمر (Continuous Web Scroll) أو تقليب الصفحات (Paged).
- **التمرير التلقائي (Auto-Scroll)** مع إمكانية تعديل السرعة.
- **القارئ الصوتي (Text-to-Speech / TTS Narration)** مع تمييز الفقرة الحالية أثناء القراءة الصوتية.

### 4. إدارة التنزيل والقراءة بدون إنترنت (Offline Download Manager)
- تحميل الفصول الفردية أو تحميل جميع فصول الرواية دفعة واحدة للقراءة بدون اتصال بالإنترنت في أي مكان.
- متابعة حجم الذاكرة المستهلكة وإمكانية مسح الذاكرة المؤقتة للتنزيلات (Clear Cache) بضغطة زر.

### 5. السجل والإشارات المرجعية (History & Bookmarks)
- حفظ تلقائي لموقع القراءة ونسبة التقدم لكل فصل ورواية.
- إمكانية حفظ اقتباسات وفقرات محددة كإشارات مرجعية مع تدوين الملاحظات.

---

## 🛠 التقنيات المستخدمة (Tech Stack)

- **Language:** Kotlin (JVM 21)
- **UI Toolkit:** Jetpack Compose & Material Design 3
- **Architecture:** Clean MVVM (Model - View - ViewModel) + Repository Pattern
- **State Management:** Kotlin StateFlow & Coroutines
- **Styling:** Adaptive Dark/Light Theming with Custom M3 Schemes
- **Packaging:** Android AGP 9.1.1 + Gradle 9.3.1
