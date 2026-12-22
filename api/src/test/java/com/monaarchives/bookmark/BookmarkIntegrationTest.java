
package com.monaarchives.bookmark;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.monaarchives.bookmark.domain.dto.CreateBookmarkRequestDto;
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
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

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
}
