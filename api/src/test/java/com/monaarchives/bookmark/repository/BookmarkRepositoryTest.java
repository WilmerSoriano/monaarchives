
package com.monaarchives.bookmark.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

@DataJpaTest
class BookmarkRepositoryTest {

    @Autowired
    private BookmarkRepository bookmarkRepository;

    @Test
    @DisplayName("Should save and retrieve a bookmark")
    void shouldSaveAndRetrieveBookmark() {
        // Given
        Bookmark bookmarkE = TestSampleData.bookmarkSampleE();

        // When
        Bookmark savedBookmark = bookmarkRepository.saveAndFlush(bookmarkE); // saveAndFlush, forces Hibernate to synchronize the changes with the database before we retrieve the record.

        Optional<Bookmark> retrievedBookmark =
            bookmarkRepository.findById(savedBookmark.getId());

        // Then
        assertNotNull(savedBookmark.getId());
        assertTrue(retrievedBookmark.isPresent());
        assertEquals("Repository Test", retrievedBookmark.get().getTitle());
        assertEquals(10, retrievedBookmark.get().getChapter());
        assertEquals(BookmarkStatus.READING, retrievedBookmark.get().getStatus());
    }

    @Test
    @DisplayName("Should retrieve all bookmarks")
    void shouldRetrieveAllBookmarks() {
        // Given
        Bookmark bookmarkA = TestSampleData.bookmarkSampleA();
        Bookmark bookmarkB = TestSampleData.bookmarkSampleB();

        bookmarkRepository.save(bookmarkA);
        bookmarkRepository.save(bookmarkB);

        // When
        List<Bookmark> bookmarks = bookmarkRepository.findAll();

        // Then
        assertEquals(2, bookmarks.size());
        assertTrue(bookmarks.stream()
            .anyMatch(bookmark -> bookmark.getTitle().equals("Test")));
        assertTrue(bookmarks.stream()
            .anyMatch(bookmark -> bookmark.getTitle().equals("Stack Overflow")));
    }
}
