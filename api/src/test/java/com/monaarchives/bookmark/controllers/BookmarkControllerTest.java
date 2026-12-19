package com.monaarchives.bookmark.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.UUID;
import java.util.List;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.controller.BookmarkController;
import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.UpdateBookmarkRequest;
import com.monaarchives.bookmark.domain.PatchBookmarkRequest;
import com.monaarchives.bookmark.exception.BookmarkNotFoundExeception;
import com.monaarchives.bookmark.domain.dto.*;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.mapper.BookmarkMapper;
import com.monaarchives.bookmark.service.BookmarkService;

import tools.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;


@AutoConfigureMockMvc(addFilters = false) // SpringBoot MVC test config is trying to load security filters, preventing me from testing Http request. (Set it to false)
@WebMvcTest(BookmarkController.class) // Loads necessary components for Controller and https to run test 
public class BookmarkControllerTest {


    @Autowired
    private MockMvc mockMvc; // Send simulated HTTP request

    @Autowired
    private ObjectMapper objectMapper; // Converts Java Object to & from JSON

    @MockitoBean
    private BookmarkService bookmarkService;

    @MockitoBean
    private BookmarkMapper bookmarkMapper;

    @Nested
    @DisplayName("Create Bookmarks Controller")
    class CreateBookmarkTests{

        @Test
        void shouldCreateBookmarkSuccessfully() throws Exception {
            // Given

            // Test a normal bookmark to bookmarkDto 
            Bookmark bookmarkD = TestSampleData.bookmarkSampleD();
            BookmarkDto bookmarkDto = TestSampleData.actualBookmarkDtoMethod(bookmarkD);
            CreateBookmarkRequestDto requestDtoSampleD = TestSampleData.createBookmarkRequestDtoSampleD();
            CreateBookmarkRequest requestSampleD = TestSampleData.createBookmarkRequestSampleD();
            
            // When
            when(bookmarkMapper.fromDto(any(CreateBookmarkRequestDto.class)))
                .thenReturn(requestSampleD);

            when(bookmarkService.createBookmark(requestSampleD))
                .thenReturn(bookmarkD);

            when(bookmarkMapper.toDto(bookmarkD))
                .thenReturn(bookmarkDto);
    
            // Then
            mockMvc.perform(post("/api/v1/bookmarks")
                    .contentType(MediaType.APPLICATION_JSON) // It's JSON
                    .content(objectMapper.writeValueAsString(requestDtoSampleD)))
                .andExpect(status().isCreated()) // Http status
                .andExpect(jsonPath("$.title").value("TestingDto"))
                .andExpect(jsonPath("$.dns").value("testingdto"));

            verify(bookmarkService).createBookmark(requestSampleD);
        }

        @Test
        void shouldReturnBadRequestWhenCreateRequestIsInvalid() throws Exception {
            // Given
            String invalidRequestSample = TestSampleData.invalidCreateBookmarkRequestSampleA();

            // When / Then
            mockMvc.perform(post("/api/v1/bookmarks")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(invalidRequestSample))
                .andExpect(status().isBadRequest()) // No Bookmark Title
                .andExpect(jsonPath("$.error").exists());
 
            verifyNoInteractions(bookmarkMapper); //validation should reject the request before your controller maps it or calls the service.
            verifyNoInteractions(bookmarkService);
        }
    }

    @Nested
    @DisplayName("List Bookmarks Controller")
    class ListBookmarkTest{

        @Test
        void shouldListBookmarksSuccessfully() throws Exception {
            // Given
            Bookmark bookmarkA = TestSampleData.bookmarkSampleA();
            BookmarkDto bookmarkDtoSampleA = TestSampleData.actualBookmarkDtoMethod(bookmarkA);

            // When
            when(bookmarkService.listBookmark())
                .thenReturn(List.of(bookmarkA));

            when(bookmarkMapper.toDto(bookmarkA))
                .thenReturn(bookmarkDtoSampleA);
    
            // Then
            mockMvc.perform(get("/api/v1/bookmarks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Test"));

            verify(bookmarkService).listBookmark();
        }
    }
}
