package dev.adanjarson.ayahreminder

data class Ayah(
    val arabic: String,
    val translation: String,
    val reference: String
)

object AyahData {
    val ayahs = listOf(
        Ayah("فَإِنَّ مَعَ الْعُسْرِ يُسْرًا", "Indeed, with hardship comes ease.", "Surah Ash-Sharh 94:5"),
        Ayah("إِنَّ مَعَ الْعُسْرِ يُسْرًا", "Indeed, with hardship comes ease.", "Surah Ash-Sharh 94:6"),
        Ayah("أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ", "Surely, in the remembrance of Allah hearts find comfort.", "Surah Ar-Ra'd 13:28"),
        Ayah("فَاذْكُرُونِي أَذْكُرْكُمْ", "So remember Me; I will remember you.", "Surah Al-Baqarah 2:152"),
        Ayah("إِنَّ اللَّهَ مَعَ الصَّابِرِينَ", "Indeed, Allah is with those who are patient.", "Surah Al-Baqarah 2:153"),
        Ayah("وَلَا تَهِنُوا وَلَا تَحْزَنُوا", "Do not lose heart or grieve.", "Surah Ali 'Imran 3:139"),
        Ayah("وَاللَّهُ خَيْرُ الرَّازِقِينَ", "And Allah is the best of providers.", "Surah Al-Jumu'ah 62:11"),
        Ayah("وَمَنْ يَتَوَكَّلْ عَلَى اللَّهِ فَهُوَ حَسْبُهُ", "Whoever puts their trust in Allah, He is sufficient for them.", "Surah At-Talaq 65:3"),
        Ayah("حَسْبُنَا اللَّهُ وَنِعْمَ الْوَكِيلُ", "Allah is sufficient for us, and He is the best disposer of affairs.", "Surah Ali 'Imran 3:173"),
        Ayah("وَلَئِنْ شَكَرْتُمْ لَأَزِيدَنَّكُمْ", "If you are grateful, I will surely give you more.", "Surah Ibrahim 14:7"),
        Ayah("لَا تَقْنَطُوا مِنْ رَحْمَةِ اللَّهِ", "Do not despair of the mercy of Allah.", "Surah Az-Zumar 39:53"),
        Ayah("إِنَّ اللَّهَ يُحِبُّ الْمُحْسِنِينَ", "Indeed, Allah loves those who do good.", "Surah Al-Baqarah 2:195"),
        Ayah("وَهُوَ مَعَكُمْ أَيْنَ مَا كُنْتُمْ", "And He is with you wherever you are.", "Surah Al-Hadid 57:4"),
        Ayah("إِنَّ اللَّهَ غَفُورٌ رَحِيمٌ", "Indeed, Allah is All-Forgiving, Most Merciful.", "Surah Al-Baqarah 2:173"),
        Ayah("وَقُلْ رَبِّ زِدْنِي عِلْمًا", "And say: My Lord, increase me in knowledge.", "Surah Taha 20:114"),
        Ayah("إِنَّ اللَّهَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ", "Indeed, Allah is capable of all things.", "Surah Al-Baqarah 2:20"),
        Ayah("وَاللَّهُ يُحِبُّ الصَّابِرِينَ", "And Allah loves those who are patient.", "Surah Ali 'Imran 3:146"),
        Ayah("إِنَّ رَبِّي قَرِيبٌ مُجِيبٌ", "Indeed, my Lord is near and responsive.", "Surah Hud 11:61"),
        Ayah("وَمَا تَوْفِيقِي إِلَّا بِاللَّهِ", "My success is only through Allah.", "Surah Hud 11:88"),
        Ayah("إِنَّ اللَّهَ لَطِيفٌ خَبِيرٌ", "Indeed, Allah is Subtle and All-Aware.", "Surah Al-Hajj 22:63")
    )
}
