
package com.monaarchives.bookmark.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.domain.Sort;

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

        // Our database is providing ID, otherwise it would reject
        bookmarkA.setId(null);
        bookmarkB.setId(null);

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

    @Test
    @DisplayName("Should return empty when bookmark does not exist")
    void shouldReturnEmptyWhenBookmarkDoesNotExist() {
        // Given
        UUID bookmarkId = UUID.randomUUID();

        // When
        Optional<Bookmark> result = bookmarkRepository.findById(bookmarkId);

        // Then
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should delete bookmark successfully")
    void shouldDeleteBookmarkSuccessfully() {
        // Given
        Bookmark bookmark = TestSampleData.bookmarkSampleA();
        bookmark.setId(null);
        Bookmark savedBookmark = bookmarkRepository.saveAndFlush(bookmark);

        // When
        bookmarkRepository.deleteById(savedBookmark.getId());
        bookmarkRepository.flush();

        Optional<Bookmark> result =
            bookmarkRepository.findById(savedBookmark.getId());

        // Then
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Should retrieve bookmarks sorted by creation date ascending")
    void shouldRetrieveBookmarksSortedByDateCreated() {
        // Given
        Bookmark olderBookmark = TestSampleData.bookmarkSampleA();
        Bookmark newerBookmark = TestSampleData.bookmarkSampleB();

        olderBookmark.setId(null);
        newerBookmark.setId(null);

        Instant olderDate = Instant.parse("2025-01-01T10:00:00Z");
        Instant newerDate = Instant.parse("2025-02-01T10:00:00Z");

        olderBookmark.setDateCreated(olderDate);
        newerBookmark.setDateCreated(newerDate);

        bookmarkRepository.save(olderBookmark);
        bookmarkRepository.save(newerBookmark);
        bookmarkRepository.flush();

        // When
        List<Bookmark> bookmarks = bookmarkRepository.findAll(
            Sort.by(Sort.Direction.ASC, "dateCreated")
        );

        // Then
        assertEquals(2, bookmarks.size());
        assertEquals("Test", bookmarks.get(0).getTitle());
        assertEquals("Stack Overflow", bookmarks.get(1).getTitle());
        assertTrue(bookmarks.get(0).getDateCreated()
            .isBefore(bookmarks.get(1).getDateCreated()));
    }
}
