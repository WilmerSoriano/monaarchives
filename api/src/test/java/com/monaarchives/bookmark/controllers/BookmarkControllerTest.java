package com.monaarchives.bookmark.controllers;

import static org.mockito.ArgumentMatchers.*;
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

    @Nested
    @DisplayName("Bookmark Not Found Controller")
    class BookmarkNotFoundTest {

        @Test
        void shouldReturnNotFoundWhenBookmarkDoesNotExist() throws Exception {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            UpdateBookmarkRequestDto requestDto = TestSampleData.updateBookmarkRequestDtoSampleD();

            // When
            when(bookmarkMapper.fromDto(any(UpdateBookmarkRequestDto.class)))
                .thenReturn(TestSampleData.updateBookmarkRequestSampleD());

            when(bookmarkService.updateBookmark(
                    eq(bookmarkId),
                    any(UpdateBookmarkRequest.class)))
                .thenThrow(new BookmarkNotFoundExeception(bookmarkId));

            // Then
            mockMvc.perform(put("/api/v1/bookmarks/{bookmarkId}", bookmarkId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").exists())
                .andExpect(jsonPath("$.error")
                    .value("Bookmark with ID " + bookmarkId + " not found"));

            verify(bookmarkService).updateBookmark(
                eq(bookmarkId),
                any(UpdateBookmarkRequest.class)
            );
        }
    }

    @Nested
    @DisplayName("Update Bookmark Controller")
    class UpdateBookmarkTest {

        @Test
        void shouldUpdateBookmarkSuccessfully() throws Exception {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            Bookmark bookmark = TestSampleData.bookmarkSampleD();
            BookmarkDto bookmarkDto = TestSampleData.actualBookmarkDtoMethod(bookmark);

            UpdateBookmarkRequestDto requestDto = TestSampleData.updateBookmarkRequestDtoSampleD();
            UpdateBookmarkRequest request = TestSampleData.updateBookmarkRequestSampleD();
            
            // When
            when(bookmarkMapper.fromDto(any(UpdateBookmarkRequestDto.class)))
                .thenReturn(request);

            when(bookmarkService.updateBookmark(bookmarkId, request))
                .thenReturn(bookmark);

            when(bookmarkMapper.toDto(bookmark))
                .thenReturn(bookmarkDto);

            // Then
            mockMvc.perform(put("/api/v1/bookmarks/{bookmarkId}", bookmarkId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").exists());

            verify(bookmarkService).updateBookmark(bookmarkId, request);
        }
    }

    @Nested
    @DisplayName("Patch Bookmark Controller")
    class PatchBookmarkTest {

        @Test
        void shouldPatchBookmarkSuccessfully() throws Exception {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            Bookmark bookmark = TestSampleData.bookmarkSampleD();
            BookmarkDto bookmarkDto = TestSampleData.actualBookmarkDtoMethod(bookmark);

            PatchBookmarkRequestDto requestDto = TestSampleData.patchBookmarkRequestDtoSampleD();
            PatchBookmarkRequest request = TestSampleData.patchBookmarkRequestSampleD();
            
            // When
            when(bookmarkMapper.fromDto(any(PatchBookmarkRequestDto.class)))
                .thenReturn(request);

            when(bookmarkService.patchBookmark(bookmarkId, request))
                .thenReturn(bookmark);

            when(bookmarkMapper.toDto(bookmark))
                .thenReturn(bookmarkDto);

            // Then
            mockMvc.perform(patch("/api/v1/bookmarks/{bookmarkId}", bookmarkId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("TestingDto"))
                .andExpect(jsonPath("$.id").value(bookmark.getId().toString()));

            verify(bookmarkMapper).fromDto(any(PatchBookmarkRequestDto.class));
            verify(bookmarkService).patchBookmark(bookmarkId, request);
            verify(bookmarkMapper).toDto(bookmark);
        }

        @Test
        void shouldUpdateLastClickedDateSuccessfully() throws Exception {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            Bookmark bookmark = TestSampleData.bookmarkSampleD();
            BookmarkDto bookmarkDto = TestSampleData.actualBookmarkDtoMethod(bookmark);
            
            //When
            when(bookmarkService.patchVisitedBookmark(bookmarkId))
                .thenReturn(bookmark);

            when(bookmarkMapper.toDto(bookmark))
                .thenReturn(bookmarkDto);

            // Then
            mockMvc.perform(patch("/api/v1/bookmarks/{bookmarkId}/visit", bookmarkId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookmark.getId().toString()))
                .andExpect(jsonPath("$.dateLastClicked").exists());

            verify(bookmarkService).patchVisitedBookmark(bookmarkId);
            verify(bookmarkMapper).toDto(bookmark);
        }
    }

    @Nested
    @DisplayName("Delete Bookmark Controller")
    class DeleteBookmarkTest {

        @Test
        void shouldDeleteBookmarkSuccessfully() throws Exception {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            // When / Then
            mockMvc.perform(delete("/api/v1/bookmarks/{bookmarkId}", bookmarkId))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

            verify(bookmarkService).deleteBookmark(bookmarkId);
        }
    }
}
