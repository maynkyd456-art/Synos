package com.example

import com.example.data.seed.MovieCatalogSeeder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun catalog_containsExactly1000UniqueMoviesAndRequestedHeadliners() {
        val catalog = MovieCatalogSeeder.buildCatalog()
        assertEquals(1000, catalog.size)
        assertEquals(1000, catalog.map { it.id }.toSet().size)
        assertEquals(1000, catalog.map { it.title }.toSet().size)

        val avengers = catalog.firstOrNull { it.title == "Avengers: Doomsday" }
        assertNotNull(avengers)
        assertEquals(2026, avengers?.releaseYear)
        assertFalse(avengers!!.isComingSoon)

        val godzilla = catalog.firstOrNull { it.title == "Godzilla Minus Zero" }
        assertNotNull(godzilla)
        assertEquals(2026, godzilla?.releaseYear)
        assertFalse(godzilla!!.isComingSoon)

        val jumanji = catalog.firstOrNull { it.title == "Jumanji: Open World" }
        assertNotNull(jumanji)
        assertTrue(jumanji!!.isComingSoon)
        assertTrue(jumanji.releaseDateLabel.contains("31 Dec 2026"))

        val bharat = catalog.firstOrNull { it.title == "Bharat" }
        assertNotNull(bharat)
        assertTrue(bharat!!.isComingSoon)

        val samudra = catalog.firstOrNull { it.title == "Samudra" }
        assertNotNull(samudra)
        assertTrue(samudra!!.isComingSoon)
    }
}
