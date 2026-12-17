package com.monaarchives.bookmark.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.controller.BookmarkController;
import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.dto.*;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;
import com.monaarchives.bookmark.exception.BookmarkNotFoundExeception;
import com.monaarchives.bookmark.mapper.BookmarkMapper;
import com.monaarchives.bookmark.service.BookmarkService;

import tools.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


@WebMvcTest(BookmarkController.class) // Loads necessary components for Controller and https to run test 
public class BookmarkControllerTest {


    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private BookmarkService bookmarkService;

    @MockitoBean
    private BookmarkMapper bookmarkMapper;

    @Test
    void shouldCreateBookmarkSuccessfully() throws Exception {
        // Given
        Bookmark bookmark = TestSampleData.bookmarkListA();
        BookmarkDto bookmarkDto = TestSampleData.createSampleBookmarkDto(bookmark);

        CreateBookmarkRequestDto requestDto =
            new CreateBookmarkRequestDto(
                "GitHub",
                1,
                BookmarkStatus.READING,
                "github.com",
                "https://github.com",
                5
            );

        CreateBookmarkRequest request =
            new CreateBookmarkRequest(
                "GitHub",
                1,
                BookmarkStatus.READING,
                "github.com",
                "https://github.com",
                5
            );

        when(bookmarkMapper.fromDto(any(CreateBookmarkRequestDto.class)))
            .thenReturn(request);

        when(bookmarkService.createBookmark(request))
            .thenReturn(bookmark);

        when(bookmarkMapper.toDto(bookmark))
            .thenReturn(bookmarkDto);

        // When / Then
        mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("GitHub"))
            .andExpect(jsonPath("$.dns").value("github.com"));

        verify(bookmarkService).createBookmark(request);
    }

    @Test
    void shouldListBookmarksSuccessfully() throws Exception {
        // Given
        Bookmark bookmark = TestSampleData.bookmarkListA();
        BookmarkDto bookmarkDto = TestSampleData.createSampleBookmarkDto(bookmark);

        when(bookmarkService.listBookmark())
            .thenReturn(List.of(bookmark));

        when(bookmarkMapper.toDto(bookmark))
            .thenReturn(bookmarkDto);

        // When / Then
        mockMvc.perform(get("/api/v1/bookmarks"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(1))
            .andExpect(jsonPath("$[0].title").value("GitHub"));

        verify(bookmarkService).listBookmark();
    }

    @Test
    void shouldReturnBadRequestWhenCreateRequestIsInvalid() throws Exception {
        // Given
        String invalidRequest = """
            {
                "title": "",
                "chapter": 1,
                "status": "READING",
                "dns": "github.com",
                "url": "https://github.com",
                "rating": 5
            }
            """;

        // When / Then
        mockMvc.perform(post("/api/v1/bookmarks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidRequest))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.error").exists());

        verifyNoInteractions(bookmarkService);
    }
}
