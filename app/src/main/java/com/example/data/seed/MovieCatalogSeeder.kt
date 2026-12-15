package com.example.data.seed

import com.example.data.model.MovieEntity
import kotlin.math.abs

object MovieCatalogSeeder {

    const val TOTAL_CATALOG_COUNT = 1000

    private val genres = listOf(
        "Action", "Sci-Fi", "Thriller", "Drama", "Adventure",
        "Horror", "Comedy", "Animation", "Crime", "Fantasy", "Kaiju", "Epic"
    )

    private val languages = listOf(
        "English", "Hindi", "Hindi / English", "Japanese", "Tamil", "Telugu", "Korean", "Spanish"
    )

    private val maturityRatings = listOf("UA 13+", "UA 16+", "U", "A")

    private val qualities = listOf(
        "4K HDR • Dolby Atmos",
        "IMAX Enhanced • 4K",
        "Dolby Vision • Atmos",
        "HD 1080p • 5.1"
    )

    private val cities = listOf(
        "Mumbai", "Delhi", "Bengaluru", "Hyderabad", "Chennai",
        "Kolkata", "Pune", "Jaipur", "Ahmedabad", "New York", "London", "Tokyo", "Dubai"
    )

    private val paletteHexes = listOf(
        0xFFE50914L, // Crimson
        0xFF00B4D8L, // Cyan
        0xFFF59E0BL, // Amber Gold
        0xFF10B981L, // Emerald
        0xFF8B5CF6L, // Violet
        0xFFEC4899L, // Magenta
        0xFF3B82F6L, // Cobalt
        0xFFEF4444L, // Scarlet
        0xFF14B8A6L, // Teal
        0xFFF97316L, // Sunset Orange
        0xFF6366F1L, // Indigo
        0xFF84CC16L  // Lime
    )

    private val leadPrefixes = listOf(
        "Shadow", "Neon", "Crimson", "Quantum", "Iron", "Phantom", "Solar", "Apex",
        "Silent", "rogue", "Zero", "Infinite", "Velvet", "Obsidian", "Midnight", "Storm",
        "Cyber", "Golden", "Vanguard", "Eclipse", "Frost", "Hyper", "Astral", "Inferno",
        "Shattered", "Omega", "Titan", "Mirage", "Karmic", "Vedic", "Agni", "Vayu",
        "Rudra", "Surya", "Garuda", "Nakshatra", "Kaveri", "Deccan", "Himalayan", "Monsoon"
    ).map { it.replaceFirstChar { c -> c.uppercase() } }

    private val leadNouns = listOf(
        "Protocol", "Horizon", "Odyssey", "Vengeance", "Chronicles", "Empire", "Syndicate",
        "Nexus", "Legacy", "Requiem", "Dominion", "Rift", "Genesis", "Citadel", "Pulse",
        "Sanctuary", "Reckoning", "Velocity", "Outpost", "Signal", "Miracle", "Voyage",
        "Storm", "Labyrinth", "Fortress", "Dawn", "Ascent", "Verdict", "Sovereign", "Frontier",
        "Yodha", "Sangram", "Pratigya", "Aarambh", "Tufaan", "Sankalp", "Dhwani", "Krantikari"
    )

    private val directors = listOf(
        "Anthony & Joe Russo", "Takashi Yamazaki", "Christopher Nolan", "Denis Villeneuve",
        "S. S. Rajamouli", "Lokesh Kanagaraj", "Siddharth Anand", "Nitesh Tiwari",
        "Matt Reeves", "Destin Daniel Cretton", "Prashanth Neel", "Nag Ashwin",
        "Rishab Shetty", "Makoto Shinkai", "Bong Joon-ho", "James Cameron",
        "Atlee Kumar", "Aditya Dhar", "Ayan Mukerji", "Vasan Bala"
    )

    private val castBank = listOf(
        "Robert Downey Jr., Chris Hemsworth, Pedro Pascal",
        "Ryunosuke Kamiki, Minami Hamabe, Yuki Yamada",
        "Dwayne Johnson, Kevin Hart, Karen Gillan",
        "Hrithik Roshan, Jr. NTR, Kiara Advani",
        "Ranbir Kapoor, Yash, Sai Pallavi",
        "Tom Holland, Zendaya, Sadie Sink",
        "Timothee Chalamet, Zendaya, Florence Pugh",
        "Robert Pattinson, Zoe Kravitz, Colin Farrell",
        "Shah Rukh Khan, Suhana Khan, Deepika Padukone",
        "Allu Arjun, Rashmika Mandanna, Fahadh Faasil",
        "Prabhas, Kamal Haasan, Amitabh Bachchan",
        "Rajinikanth, Nagarjuna, Aamir Khan"
    )

    fun buildCatalog(): List<MovieEntity> {
        val list = ArrayList<MovieEntity>(TOTAL_CATALOG_COUNT)

        // Featured & Requested Headliners (IDs 1..55)
        val featured = listOf(
            MovieEntity(
                id = 1,
                title = "Avengers: Doomsday",
                releaseYear = 2026,
                genre = "Action",
                language = "English / Hindi",
                durationMinutes = 168,
                rating = 9.4,
                maturityRating = "UA 13+",
                synopsis = "Earth's Mightiest Heroes fracture across colliding universes as Victor Von Doom unleashes an incursion that threatens every timeline.",
                castList = "Robert Downey Jr., Pedro Pascal, Vanessa Kirby, Chris Hemsworth",
                director = "Anthony & Joe Russo",
                qualityTag = "IMAX Enhanced • 4K Dolby Vision",
                posterKey = "avengers_doomsday",
                accentHex = 0xFF10B981L,
                isTrending = true,
                isTopTen = true,
                topTenRank = 1,
                isComingSoon = false,
                releaseDateLabel = "2026",
                fileSizeMb = 3420,
                cityTags = "All,Mumbai,Delhi,Bengaluru,Hyderabad,New York,London"
            ),
            MovieEntity(
                id = 2,
                title = "Godzilla Minus Zero",
                releaseYear = 2026,
                genre = "Kaiju",
                language = "Japanese / Hindi",
                durationMinutes = 138,
                rating = 9.2,
                maturityRating = "UA 13+",
                synopsis = "From the ashes of a devastated coastline, an unstoppable atomic titan resurfaces with blinding blue fury—pushing humanity below zero.",
                castList = "Ryunosuke Kamiki, Minami Hamabe, Yuki Yamada",
                director = "Takashi Yamazaki",
                qualityTag = "4K HDR • Dolby Atmos",
                posterKey = "godzilla_minus_zero",
                accentHex = 0xFF00B4D8L,
                isTrending = true,
                isTopTen = true,
                topTenRank = 2,
                isComingSoon = false,
                releaseDateLabel = "2026",
                fileSizeMb = 2850,
                cityTags = "All,Tokyo,Mumbai,Bengaluru,Chennai,London"
            ),
            MovieEntity(
                id = 3,
                title = "Jumanji: Open World",
                releaseYear = 2026,
                genre = "Adventure",
                language = "English / Hindi",
                durationMinutes = 134,
                rating = 9.1,
                maturityRating = "UA 13+",
                synopsis = "The board game breaks beyond the screen into an entire living open world. Waiting for worldwide premiere on December 31, 2026.",
                castList = "Dwayne Johnson, Kevin Hart, Jack Black, Karen Gillan",
                director = "Jake Kasdan",
                qualityTag = "4K HDR • Coming Dec 31",
                posterKey = "jumanji_open_world",
                accentHex = 0xFF10B981L,
                isTrending = true,
                isTopTen = false,
                topTenRank = 0,
                isComingSoon = true,
                releaseDateLabel = "31 Dec 2026 • Waiting",
                isNotifyEnabled = true,
                fileSizeMb = 2460,
                cityTags = "All,Mumbai,Delhi,New York,London"
            ),
            MovieEntity(
                id = 4,
                title = "Bharat",
                releaseYear = 2026,
                genre = "Epic",
                language = "Hindi",
                durationMinutes = 172,
                rating = 9.3,
                maturityRating = "UA 13+",
                synopsis = "A sweeping saga of courage, heritage, and destiny spanning decades across the nation. Currently in Waiting Queue until December 31, 2026.",
                castList = "Hrithik Roshan, Deepika Padukone, Anil Kapoor",
                director = "Siddharth Anand",
                qualityTag = "IMAX 4K • Coming Dec 31",
                posterKey = "bharat_samudra",
                accentHex = 0xFFF59E0BL,
                isTrending = true,
                isTopTen = false,
                topTenRank = 0,
                isComingSoon = true,
                releaseDateLabel = "31 Dec 2026 • Waiting",
                isNotifyEnabled = true,
                fileSizeMb = 3100,
                cityTags = "All,Mumbai,Delhi,Jaipur,Pune,Kolkata"
            ),
            MovieEntity(
                id = 5,
                title = "Samudra",
                releaseYear = 2026,
                genre = "Adventure",
                language = "Hindi / Tamil / Telugu",
                durationMinutes = 158,
                rating = 9.0,
                maturityRating = "UA 13+",
                synopsis = "An uncharted maritime expedition across treacherous southern seas uncovers an ancient sunken empire. Releasing December 31, 2026.",
                castList = "Ranveer Singh, Jr. NTR, Rashmika Mandanna",
                director = "S. S. Rajamouli",
                qualityTag = "Dolby Vision • Coming Dec 31",
                posterKey = "bharat_samudra",
                accentHex = 0xFF3B82F6L,
                isTrending = true,
                isTopTen = false,
                topTenRank = 0,
                isComingSoon = true,
                releaseDateLabel = "31 Dec 2026 • Waiting",
                isNotifyEnabled = true,
                fileSizeMb = 2940,
                cityTags = "All,Mumbai,Chennai,Hyderabad,Bengaluru,Kolkata"
            )
        )
        list.addAll(featured)

        // Curated 2026 & 2025 Blockbusters (IDs 6..55)
        val curatedSpecs = listOf(
            Triple("Spider-Man: Brand New Day", "Action", 2026),
            Triple("Dune: Messiah", "Sci-Fi", 2026),
            Triple("The Batman Part II", "Thriller", 2026),
            Triple("Ramayana: Part One", "Epic", 2026),
            Triple("Supergirl: Woman of Tomorrow", "Sci-Fi", 2026),
            Triple("The Odyssey", "Adventure", 2026),
            Triple("Pushpa 3: The Rampage", "Action", 2026),
            Triple("King", "Thriller", 2026),
            Triple("Toxic: A Fairy Tale", "Action", 2026),
            Triple("Kantara: Chapter 2", "Drama", 2026),
            Triple("Mortal Kombat II", "Action", 2026),
            Triple("Toy Story 5", "Animation", 2026),
            Triple("Shrek 5", "Animation", 2026),
            Triple("Project Hail Mary", "Sci-Fi", 2026),
            Triple("The Mandalorian & Grogu", "Sci-Fi", 2026),
            Triple("Kalki 2898 AD: Part 2", "Sci-Fi", 2026),
            Triple("Avatar: Fire and Ash", "Sci-Fi", 2025),
            Triple("War 2", "Action", 2026),
            Triple("Krrish 4", "Sci-Fi", 2026),
            Triple("Don 3", "Crime", 2026),
            Triple("Spirit", "Action", 2026),
            Triple("Border 2", "Epic", 2026),
            Triple("Alpha", "Thriller", 2026),
            Triple("Love & War", "Drama", 2026),
            Triple("Demon Slayer: Infinity Castle", "Animation", 2026),
            Triple("Solo Leveling: Arise", "Animation", 2026),
            Triple("Super Mario Galaxy", "Animation", 2026),
            Triple("28 Years Later: Bone Temple", "Horror", 2026),
            Triple("Scream 7", "Horror", 2026),
            Triple("Clayface", "Horror", 2026),
            Triple("Street Fighter: World Warrior", "Action", 2026),
            Triple("Masters of the Universe", "Fantasy", 2026),
            Triple("Devara: Part 2", "Action", 2026),
            Triple("Salaar: Shouryaanga Parvam", "Action", 2026),
            Triple("Coolie", "Action", 2026),
            Triple("Dhurandhar", "Thriller", 2026),
            Triple("Chhaava", "Epic", 2025),
            Triple("Superman", "Action", 2025),
            Triple("The Fantastic Four: First Steps", "Sci-Fi", 2025),
            Triple("Jurassic World Rebirth", "Adventure", 2025),
            Triple("Mission: Impossible – Final Reckoning", "Action", 2025),
            Triple("Thunderbolts*", "Action", 2025),
            Triple("Housefull 5", "Comedy", 2025),
            Triple("Baaghi 4", "Action", 2025),
            Triple("Bhooth Bangla", "Comedy", 2026),
            Triple("Lahore 1947", "Drama", 2026),
            Triple("Varanasi", "Adventure", 2026),
            Triple("120 Bahadur", "Epic", 2026),
            Triple("Raja Saab", "Horror", 2026),
            Triple("Jana Nayagan", "Drama", 2026)
        )

        curatedSpecs.forEachIndexed { idx, (title, genre, year) ->
            val id = 6 + idx
            val topRank = if (id in 6..13) id - 3 else 0 // Top 10 ranks 3..10
            val posterKey = when {
                genre in listOf("Sci-Fi", "Action") && idx % 4 == 0 -> "avengers_doomsday"
                genre in listOf("Kaiju", "Horror", "Thriller") && idx % 4 == 1 -> "godzilla_minus_zero"
                genre in listOf("Adventure", "Fantasy", "Animation") && idx % 4 == 2 -> "jumanji_open_world"
                genre in listOf("Epic", "Drama") && idx % 4 == 3 -> "bharat_samudra"
                else -> "pal_${idx % paletteHexes.size}"
            }
            val cityPair = "${cities[idx % cities.size]},${cities[(idx + 4) % cities.size]},All"
            val isExtraWaiting = id in listOf(45, 47) // Two bonus waiting titles for Dec 31
            list.add(
                MovieEntity(
                    id = id,
                    title = title,
                    releaseYear = year,
                    genre = genre,
                    language = languages[idx % languages.size],
                    durationMinutes = 118 + (idx * 7) % 58,
                    rating = ((76 + (idx * 3) % 19) / 10.0),
                    maturityRating = maturityRatings[idx % maturityRatings.size],
                    synopsis = "$title ($year) delivers high-stakes $genre cinema crafted for giant screens with thunderous sound and unforgettable spectacle.",
                    castList = castBank[idx % castBank.size],
                    director = directors[idx % directors.size],
                    qualityTag = qualities[idx % qualities.size],
                    posterKey = posterKey,
                    accentHex = paletteHexes[idx % paletteHexes.size],
                    isTrending = idx < 18,
                    isTopTen = topRank > 0,
                    topTenRank = topRank,
                    isComingSoon = isExtraWaiting,
                    releaseDateLabel = if (isExtraWaiting) "31 Dec 2026 • Waiting" else year.toString(),
                    isNotifyEnabled = isExtraWaiting,
                    fileSizeMb = 1280 + (idx * 95) % 2400,
                    cityTags = cityPair
                )
            )
        }

        // Fill remaining up to exactly 1,000 movies (IDs 56..1000)
        // Heavy focus on 2026 releases (~320 total 2026 titles) + 2021..2025 library
        var nextId = list.size + 1
        val usedTitles = list.map { it.title }.toHashSet()
        var salt = 0
        while (nextId <= TOTAL_CATALOG_COUNT) {
            val pIdx = (nextId + salt) % leadPrefixes.size
            val nIdx = (nextId * 7 + salt) % leadNouns.size
            val chapter = ((nextId + salt) / (leadPrefixes.size * 2)) % 4
            val baseTitle = if (chapter == 0) {
                "${leadPrefixes[pIdx]} ${leadNouns[nIdx]}"
            } else {
                "${leadPrefixes[pIdx]} ${leadNouns[nIdx]}: Part ${chapter + 1}"
            }
            if (!usedTitles.add(baseTitle)) {
                salt++
                continue
            }

            val year = when {
                nextId <= 350 -> 2026
                nextId <= 580 -> 2025
                nextId <= 760 -> 2024
                nextId <= 900 -> 2023
                else -> 2021 + (nextId % 2)
            }
            val genre = genres[abs(nextId * 3 + salt) % genres.size]
            val lang = languages[abs(nextId * 5) % languages.size]
            val c1 = cities[nextId % cities.size]
            val c2 = cities[(nextId + 5) % cities.size]
            val palIdx = nextId % paletteHexes.size
            val ratingTenths = 66 + (nextId * 11 % 28) // 6.6 .. 9.3

            list.add(
                MovieEntity(
                    id = nextId,
                    title = baseTitle,
                    releaseYear = year,
                    genre = genre,
                    language = lang,
                    durationMinutes = 94 + (nextId * 13) % 78,
                    rating = ratingTenths / 10.0,
                    maturityRating = maturityRatings[nextId % maturityRatings.size],
                    synopsis = "A $year $genre feature in $lang. Stream or download $baseTitle in crisp high definition exclusively on Stream Plus.",
                    castList = castBank[nextId % castBank.size],
                    director = directors[nextId % directors.size],
                    qualityTag = qualities[nextId % qualities.size],
                    posterKey = "pal_$palIdx",
                    accentHex = paletteHexes[palIdx],
                    isTrending = year == 2026 && nextId % 9 == 0,
                    isTopTen = false,
                    topTenRank = 0,
                    isComingSoon = false,
                    releaseDateLabel = year.toString(),
                    fileSizeMb = 920 + (nextId * 67) % 2800,
                    cityTags = "$c1,$c2"
                )
            )
            nextId++
        }

        return list
    }
}
