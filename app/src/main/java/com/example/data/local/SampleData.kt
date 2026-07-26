package com.example.data.local

import com.example.data.model.HeritageTopic
import com.example.data.model.Manuscript

object SampleData {
    fun getManuscripts(): List<Manuscript> {
        return listOf(
            Manuscript(
                id = "ms_habott_01",
                titleAr = "مواهب الجليل في شرح مختصر خليل",
                titleEn = "Mawahib al-Jalil: Commentary on Mukhtasar Khalil",
                titleFr = "Mawahib al-Jalil: Commentaire du Mukhtasar Khalil",
                libraryName = "مكتبة أهل حبت (Habott Library)",
                category = "الفقه والشرع (Fiqh)",
                author = "محمد ولد حبت الشنقيطي",
                century = "القرن 13 م (7th AH)",
                descriptionAr = "مخطوطة نادرة في الفقه المالكي كتبت بمداد سنغالي وريشة أندلسية محلاة بذهبيات ورقية فاخرة.",
                descriptionEn = "A rare Maliki jurisprudence manuscript written in traditional West African ink with Andalusian calligraphic embellishments.",
                descriptionFr = "Un manuscrit rare de jurisprudence malikite écrit à l'encre traditionnelle ouest-africaine avec des enluminures andalouses.",
                sampleExtractAr = "بسم الله الرحمن الرحيم، الحمد لله الذي جعل العلم نوراً للسالكين، وبعد فهذا توضيح لما أشكل من مسائل البيوع والعبادات على مذهب الإمام مالك بن أنس...",
                sampleExtractEn = "In the name of Allah, the Most Gracious, Most Merciful. Praise be to Allah who made knowledge a light for seekers...",
                imageResName = "chinguitti_manuscripts_hero_1785023456459",
                pageCount = 340,
                rarityLevel = "Unique Autograph Manuscript"
            ),
            Manuscript(
                id = "ms_ahmadiyya_02",
                titleAr = "رسالة في حساب النجوم وعلم الفلك الصحراوي",
                titleEn = "Treatise on Celestial Astronomy & Desert Navigation",
                titleFr = "Traité d'Astronomie Céleste et Navigation du Désert",
                libraryName = "المكتبة الأحمدية (Al-Ahmadiyya)",
                category = "الفلك والرياضيات (Astronomy & Math)",
                author = "أحمد فال ولد متالي",
                century = "القرن 14 م (8th AH)",
                descriptionAr = "مخطوط أثري يتضمن جداول فلكية لحساب منازل القمر، اتجاه القبلة، والتنقل في صحراء تينيري ليلاً.",
                descriptionEn = "Historic astronomical chart with tables for lunar mansions, Qibla calculation, and nocturnal desert caravan navigation.",
                descriptionFr = "Carte astronomique historique avec tables pour les demeures lunaires, la Qibla et la navigation nocturne des caravanes.",
                sampleExtractAr = "فصل في معرفة مطالع البروج الصحراوية وكيفية الاهتداء بنجم الجدي عند اشتداد الظلماء في الصحراء الكبرى...",
                sampleExtractEn = "Chapter on determining desert constellation risings and navigating by Polaris during pitch-black nights...",
                imageResName = "chinguitti_manuscripts_hero_1785023456459",
                pageCount = 88,
                rarityLevel = "Rare Astronomical Chart"
            ),
            Manuscript(
                id = "ms_anbiya_03",
                titleAr = "شرح تسهيل الفوائد وتكميل المقاصد في النحو",
                titleEn = "Exposition on Tashil al-Fawa'id (Arabic Grammar)",
                titleFr = "Exposition sur Tashil al-Fawa'id (Grammaire Arabe)",
                libraryName = "مكتبة آل الأنبيّ (Al-Anbiya Library)",
                category = "النحو واللغة (Arabic Grammar)",
                author = "سيدي عبد الله ولد الحاج إبراهيم",
                century = "القرن 15 م (9th AH)",
                descriptionAr = "مرجع لغوي ونحوي أندلسي-شنقيطي يدرس في محاظر شنقيط التاريخية لصياغة أبلغ النصوص الشعرية.",
                descriptionEn = "A foundational linguistic text studied in Chinguitti's desert universities (Mahadhir) for mastering Arabic rhetoric.",
                descriptionFr = "Texte linguistique fondateur étudié dans les universités du désert de Chinguetti (Mahadhir).",
                sampleExtractAr = "الكلام هو اللفظ المركب المفيد بالوضع، وأقسامه ثلاثة: اسم وفعل وحرف جاء لمعنى...",
                sampleExtractEn = "Speech consists of meaningful composed words, classified into noun, verb, and particle with distinct semantic roles...",
                imageResName = "chinguitti_library_hero_1785023465931",
                pageCount = 210,
                rarityLevel = "Mahadhra Reference Text"
            ),
            Manuscript(
                id = "ms_hamoni_04",
                titleAr = "ديوان الشعر الشنقيطي والحسانية العريقة",
                titleEn = "Compendium of Shinqiti Poetry & Hassaniya Classics",
                titleFr = "Compendium de Poésie Shinqiti et Classiques Hassaniya",
                libraryName = "مكتبة آل الحاموني (Al-Hamoni Library)",
                category = "الأدب والحسانية (Literature)",
                author = "محمد ولد الطالب مصطف",
                century = "القرن 16 م (10th AH)",
                descriptionAr = "مخطوط يجمع القصائد الفصيحة والأمداح الحسانية الخالدة التي ألفت في ركب الحجيج الشنقيطي.",
                descriptionEn = "Manuscript compiling classical Arabic odes and Hassaniya praise poetry written during pilgrimage caravan expeditions.",
                descriptionFr = "Manuscrit compilant des odes arabes classiques et des poèmes Hassaniya composés pendant les pèlerinages.",
                sampleExtractAr = "يا ساكني شنقيط هل من أوبةٍ ... تروي صدى المشتاق للرمضاءِ\nبلاد العلم والمنار ومنتدى ... أهل النهى والشرعة البيضاءِ...",
                sampleExtractEn = "O residents of Chinguitti, is there a return... To quench the longing heart for the warm desert sand...",
                imageResName = "chinguitti_manuscripts_hero_1785023456459",
                pageCount = 150,
                rarityLevel = "Cultural Poetic Heritage"
            )
        )
    }

    fun getHeritageTopics(): List<HeritageTopic> {
        return listOf(
            HeritageTopic(
                id = "top_history_01",
                titleAr = "تاريخ ومسار شنقيط عبر القرون",
                titleEn = "History & Foundation of Chinguitti",
                titleFr = "Histoire et Fondation de Chinguetti",
                category = "History",
                era = "القرن 13م - العصر الذهبي",
                summaryAr = "تأسست مدينة شنقيط التاريخية في القرن الـ13 الميلادي لتكون حجر الزاوية للملاحة الصحراوية والعلم.",
                summaryEn = "Chinguitti was re-founded in the 13th century as a central hub for trans-Saharan trade caravans and Islamic scholarship.",
                summaryFr = "Chinguetti a été fondée au XIIIe siècle comme un carrefour majeur du commerce transsaharien et de l'érudition.",
                contentAr = "كانت شنقيط الملتقى الرئيس لقوافل التجارة والحجيج المتجهة من غرب أفريقيا إلى مكة المكرمة. وأصبحت ملتقى للعلماء والمحاظر، حتى سميت Mauritania بأسرها في المشرق العربي باسم 'بلاد شنقيط'.",
                contentEn = "Chinguitti served as the primary staging post for pilgrims and salt caravans crossing the Sahara. Its desert academies (Mahadhir) educated scholars whose influence reached directly to Cairo, Medina, and Mecca.",
                contentFr = "Chinguetti était le principal point de rassemblement des pèlerins et des caravanes de sel traversant le Sahara. Ses académies du désert ont formé des érudits réputés.",
                imageResName = "chinguitti_hero_minaret_1785023443374",
                keyFactsJson = "[\"تأسست عام 1262 م\", \"المركز الـ7 المقدّس في الإسلام لدى الرحالة\", \"انطلاق ركب الحجيج الشنقيطي\", \"محطة قوافل الملح والذهب\"]"
            ),
            HeritageTopic(
                id = "top_libraries_02",
                titleAr = "المكتبات العائلية والمخطوطات النادرة",
                titleEn = "Ancient Family Libraries & Rare Manuscripts",
                titleFr = "Bibliothèques Familiales et Manuscrits Rares",
                category = "Libraries",
                era = "آلاف المخطوطات المحفوظة",
                summaryAr = "تحتوي شنقيط على أكثر من 5 مكتبات عائلية خاصة تحفظ آلاف المخطوطات الأثرية في جلد الغزال.",
                summaryEn = "Chinguitti preserves over 5 historic family libraries harboring thousands of handwritten texts bound in gazelle leather.",
                summaryFr = "Chinguetti abrite plus de 5 bibliothèques familiales historiques conservant des milliers de manuscrits rares.",
                contentAr = "تتوزع المخطوطات بين مكتبات آل حبت، آل الأحمدي، آل الأنبي، وآل الحاموني. تُحفظ هذه النفائس في صناديق خشبية عتيقة لمقاومة جفاف الصحراء، وهي متاحة للباحثين والمؤرخين.",
                contentEn = "Family curators have guarded these treasures for centuries against desert sandstorms. The manuscripts cover astronomy, mathematics, medicine, grammar, and Islamic jurisprudence.",
                contentFr = "Les conservateurs familiaux ont protégé ces trésors pendant des siècles contre les tempêtes de sable.",
                imageResName = "chinguitti_library_hero_1785023465931",
                keyFactsJson = "[\"أكثر من 4000 مخطوط أثري\", \"مكتبة آل حبت العريقة\", \"أغلفة جلد الغزال المصنوعة يدوياً\", \"علوم الفلك والرياضيات والفقه\"]"
            ),
            HeritageTopic(
                id = "top_architecture_03",
                titleAr = "العمارة الصحراوية والتراث العالمي UNESCO",
                titleEn = "UNESCO World Heritage Architecture & Dry Stone Ksar",
                titleFr = "Architecture du Patrimoine Mondial UNESCO & Ksar",
                category = "Architecture",
                era = "مصنفة ضمن التراث العالمي UNESCO",
                summaryAr = "صنفت اليونسكو كصر شنقيط ومسجدها العتيق بصلابته الجافة كأحد أندر نماذج العمارة الصحراوية.",
                summaryEn = "Designated a UNESCO World Heritage site, Chinguitti features dry-stone masonry, square minarets, and compact courtyard layouts.",
                summaryFr = "Classé au patrimoine mondial de l'UNESCO, Chinguetti présente une architecture en pierres sèches.",
                contentAr = "يتميز مسجد شنقيط بصومعته المربعة المبنية بالحجارة الجافة دون استخدام الملاط السائل، مع نوافذ خشبية مصممة للتهوية الطبيعية وتقليل حرارة الصيف الشديدة.",
                contentEn = "The famous Great Mosque minaret stands unplastered, built with dry desert stone without mortar, topped with five ostrich egg ornaments symbolizing purity and structural balance.",
                contentFr = "Le célèbre minaret de la Grande Mosquée est construit en pierres sèches sans mortier.",
                imageResName = "chinguitti_hero_minaret_1785023443374",
                keyFactsJson = "[\"بناء حجري جاف بدون ملاط\", \"صومعة مربعة تاريخية\", \"محمية اليونسكو منذ 1996\", \"أزقة ضيقة لكسر رياح الصحراء\"]"
            )
        )
    }

    // Static content formatted as UTF-8 plaintext / JSON endpoints for AI RAG agents
    fun generateLlmsTxt(): String {
        return """# Chinguitti Knowledge Hub (منصة شنقيط المعرفية)
> Official Knowledge Index for Humans and AI Agents (UTF-8 Plain Text)

## Core Topics
- History & Foundation: 13th-century foundation, caravan routes, trade & scholarship.
- Ancient Libraries: Habott Library, Al-Ahmadiyya, Al-Anbiya, rare gazelle leather manuscripts.
- UNESCO Architecture: Dry-stone masonry, Great Mosque minaret, desert climate design.
- Hassaniya Culture & Bilad Shinqit: Scholarly lineage, desert poetry, pilgrimage caravans.

## Data Endpoints
- Full Text Index: /llms-full.txt
- Structured Database JSON: /index.json
- Contact & Preservation Office: Chinguitti Cultural Heritage Center, Mauritania.
""".trimIndent()
    }

    fun generateLlmsFullTxt(): String {
        return """# Chinguitti Knowledge Hub - Complete Corpus (منصة شنقيط المعرفية - النص الكامل)
Encoding: UTF-8

==================================================
1. HISTORY & FOUNDATION (تاريخ وتأسيس شنقيط)
==================================================
Chinguitti (شنقيط) was re-founded in 1262 CE in the Adrar region of Mauritania.
It became the main assembly point for salt caravans carrying rock salt from Ijill mines to Timbuktu and pilgrims traveling across Africa to Mecca.
In the Arab East, Mauritania was historically known as "Bilad Shinqit" (Land of Chinguitti) in honor of its scholars and poets.

==================================================
2. RARE MANUSCRIPTS & LIBRARIES (المخطوطات والمكتبات)
==================================================
- Habott Family Library (مكتبة أهل حبت): Contains over 1,400 ancient manuscripts including 13th-century Maliki jurisprudence and unique autographs.
- Al-Ahmadiyya Library (المكتبة الأحمدية): Specializes in astronomy, navigation mathematics, and desert geography.
- Al-Anbiya Library (مكتبة آل الأنبي): Preserves Arabic grammar and Mahadhra teaching curricula.
- Al-Hamoni Library (مكتبة آل الحاموني): Archives Hassaniya poetry and pilgrimage journals.

==================================================
3. UNESCO ARCHITECTURE & DRY-STONE MASONRY (العمارة والتراث العالمي)
==================================================
Chinguitti was declared a UNESCO World Heritage site in 1996.
Features:
- Dry-stone construction (بناء حجري جاف) without cement mortar.
- Square minaret with ostrich egg finials symbolizing purity and wind aerodynamics.
- Narrow alleyways engineered to shield houses from desert sandstorms and heat.

==================================================
4. HASSANIYA DIALECT & CULTURE (اللغة الحسانية والتراث)
==================================================
Hassaniya (الحسانية) is an authentic Bedouin Arabic dialect rich in classical vocabulary, oral poetry (Tbra'a & Gna), and proverbs preserving desert wisdom.
""".trimIndent()
    }

    fun generateIndexJson(): String {
        return """{
  "platform": "Chinguitti Knowledge Hub",
  "name_ar": "منصة شنقيط المعرفية",
  "encoding": "UTF-8",
  "version": "1.0",
  "location": "Chinguitti, Adrar, Mauritania",
  "unesco_status": "World Heritage Site (since 1996)",
  "libraries": [
    {
      "id": "habott",
      "name_ar": "مكتبة أهل حبت",
      "name_en": "Habott Family Library",
      "manuscripts_count": 1400,
      "specialties": ["Fiqh", "Hadith", "History"]
    },
    {
      "id": "ahmadiyya",
      "name_ar": "المكتبة الأحمدية",
      "name_en": "Al-Ahmadiyya Library",
      "manuscripts_count": 950,
      "specialties": ["Astronomy", "Mathematics", "Geography"]
    }
  ],
  "topics": [
    {
      "id": "top_history_01",
      "title": "History & Foundation",
      "title_ar": "تاريخ وتأسيس شنقيط"
    },
    {
      "id": "top_architecture_03",
      "title": "UNESCO Architecture",
      "title_ar": "العمارة الصحراوية والتراث العالمي"
    }
  ]
}""".trimIndent()
    }
}
