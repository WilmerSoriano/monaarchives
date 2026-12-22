
package com.monaarchives.bookmark;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.Instant;
import java.util.UUID;

import com.monaarchives.bookmark.domain.dto.BookmarkDto;
import com.monaarchives.bookmark.domain.dto.CreateBookmarkRequestDto;
import com.monaarchives.bookmark.domain.dto.PatchBookmarkRequestDto;
import com.monaarchives.bookmark.domain.dto.UpdateBookmarkRequestDto;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;
import com.monaarchives.bookmark.repository.BookmarkRepository;

import tools.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

/*
    This integration test will test all aspect of our code at once.
    Unlike the other unit testing files.
*/

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false) // Disable security for this test
@Transactional // Ensuresa the test database changes are rolled back after test.
class BookmarkIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BookmarkRepository bookmarkRepository;

    @Test
    @DisplayName("Should create bookmark and persist it in PostgreSQL")
    void shouldCreateBookmarkSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto requestDto = TestSampleData.createBookmarkRequestDtoSampleD();

        // When
        mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.title").value("TestingDto"))
            .andExpect(jsonPath("$.dns").value("testingdto"));

        // Then verify actual database persistence
        var savedBookmarks = bookmarkRepository.findAll();

        assertEquals(1, savedBookmarks.size());
        assertEquals("TestingDto", savedBookmarks.get(0).getTitle());
    }

    @Test
    @DisplayName("Should retrieve all bookmarks from PostgreSQL")
    void shouldRetrieveAllBookmarksSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto requestDto = TestSampleData.createBookmarkRequestDtoSampleD();

        // When
        mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
            .andExpect(status().isCreated());

        // Then
        mockMvc.perform(get("/api/v1/bookmarks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].title").value("TestingDto"))
            .andExpect(jsonPath("$[0].dns").value("testingdto"));
    }

    @Test
    @DisplayName("Should update an existing bookmark in PostgreSQL")
    void shouldUpdateBookmarkSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto createRequest = TestSampleData.createBookmarkRequestDtoSampleD();

        String response = mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        BookmarkDto createdBookmark = objectMapper.readValue(response, BookmarkDto.class);

        UUID bookmarkId = createdBookmark.id();

        UpdateBookmarkRequestDto updateRequest =
            TestSampleData.updateBookmarkRequestDtoSampleD();

        // When
        mockMvc.perform(put("/api/v1/bookmarks/{bookmarkId}", bookmarkId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateRequest)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(bookmarkId.toString()))
            .andExpect(jsonPath("$.title").value("Updated Title"))
            .andExpect(jsonPath("$.chapter").value(10))
            .andExpect(jsonPath("$.dns").value("updated.com"));

        // Then
        Bookmark updatedBookmark = bookmarkRepository.findById(bookmarkId).orElseThrow();

        assertEquals("Updated Title", updatedBookmark.getTitle());
        assertEquals(10, updatedBookmark.getChapter());
        assertEquals(BookmarkStatus.AXED, updatedBookmark.getStatus());
    }

    @Test
    @DisplayName("Should partially update an existing bookmark in PostgreSQL")
    void shouldPatchBookmarkSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto createRequest = TestSampleData.createBookmarkRequestDtoSampleD();

        String response = mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        BookmarkDto createdBookmark = objectMapper.readValue(response, BookmarkDto.class);

        UUID bookmarkId = createdBookmark.id();

        PatchBookmarkRequestDto patchRequest = TestSampleData.patchBookmarkRequestDtoSampleD();

        // When 
        mockMvc.perform(patch("/api/v1/bookmarks/{bookmarkId}", bookmarkId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patchRequest)))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(bookmarkId.toString()))
            .andExpect(jsonPath("$.title").value("Patched Title"));

        // Then
        Bookmark patchedBookmark = bookmarkRepository.findById(bookmarkId).orElseThrow();

        assertEquals("Patched Title", patchedBookmark.getTitle());
        assertEquals(1, patchedBookmark.getChapter());
        assertEquals(BookmarkStatus.COMPLETED, patchedBookmark.getStatus());
        assertEquals("testingdto", patchedBookmark.getDns());
        assertEquals("https://www.testingdto.com", patchedBookmark.getUrl());
        assertEquals(3, patchedBookmark.getRating());
    }

    @Test
    @DisplayName("Should update last clicked date in PostgreSQL")
    void shouldUpdateLastClickedDateSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto createRequest = TestSampleData.createBookmarkRequestDtoSampleD();

        String response = mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        BookmarkDto createdBookmark = objectMapper.readValue(response, BookmarkDto.class);

        UUID bookmarkId = createdBookmark.id();
        Instant originalDateLastClicked = createdBookmark.dateLastClicked();

        // When
        mockMvc.perform(patch(
                "/api/v1/bookmarks/{bookmarkId}/visit", bookmarkId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(bookmarkId.toString()))
            .andExpect(jsonPath("$.dateLastClicked").exists());

        // Then
        Bookmark visitedBookmark = bookmarkRepository.findById(bookmarkId).orElseThrow();

        assertTrue(visitedBookmark.getDateLastClicked().isAfter(originalDateLastClicked));

        assertEquals("TestingDto", visitedBookmark.getTitle());
    }

    @Test
    @DisplayName("Should delete an existing bookmark from PostgreSQL")
    void shouldDeleteBookmarkSuccessfully() throws Exception {
        // Given
        CreateBookmarkRequestDto createRequest = TestSampleData.createBookmarkRequestDtoSampleD();

        String response = mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createRequest)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

        BookmarkDto createdBookmark = objectMapper.readValue(response, BookmarkDto.class);

        UUID bookmarkId = createdBookmark.id();

        // When
        mockMvc.perform(delete("/api/v1/bookmarks/{bookmarkId}", bookmarkId))
            .andExpect(status().isNoContent())
            .andExpect(content().string(""));

        // Then
        assertTrue(bookmarkRepository.findById(bookmarkId).isEmpty());
    }

    @Test
    @DisplayName("Should return 400 when creating a bookmark with invalid data")
    void shouldRejectInvalidCreateBookmarkRequest() throws Exception {
        mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(TestSampleData.invalidCreateBookmarkRequestSampleA()))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").exists());
    }

    @Test
    @DisplayName("Should return 404 when updating a nonexistent bookmark")
    void shouldReturnNotFoundForNonexistentBookmark() throws Exception {
        UUID nonexistentId = UUID.randomUUID();

        mockMvc.perform(put("/api/v1/bookmarks/{bookmarkId}", nonexistentId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(
                    TestSampleData.updateBookmarkRequestDtoSampleD())))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value(
                "Bookmark with ID " + nonexistentId + " not found"));
    }
}
