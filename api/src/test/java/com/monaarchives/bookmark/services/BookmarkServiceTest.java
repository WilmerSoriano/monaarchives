package com.monaarchives.bookmark.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.annotation.DirtiesContext;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.repository.BookmarkRepository;
import com.monaarchives.bookmark.service.impl.BookmarkServiceImpl;


@ExtendWith (MockitoExtension.class) // This test class will Integrates Mockito with JUnit 5.
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD) //  Makes sure every run is clean start
public class BookmarkServiceTest {

    @Mock
    private BookmarkRepository bookmarkRepository;

    @InjectMocks // Injects the Mock dependencies this class needs (which is just Repository)
    private BookmarkServiceImpl bookmarkService;

    @Nested
    @DisplayName ("Create Bookmarks Tests Only")
    class CreateBookmarkTest{
        @Test
        void testCreateBookmarkSuccessfully(){
            // Given - some input
            CreateBookmarkRequest createBookmarkRequestA = TestSampleData.createBookmarkRequestA();
            
            // When - executing this logic
            when(bookmarkRepository.save(any(Bookmark.class))).thenAnswer(invocation -> invocation.getArgument(0)); // Note: When createBookmark method is executed and reaches 'return BookmarkRepository', we need to tell Mockito what it should return.
            final Bookmark bookSampleA = bookmarkService.createBookmark(createBookmarkRequestA);

            // Then - expect this result
            assertNotNull(bookSampleA);
            assertNull(bookSampleA.getId()); // The ID is provided by Database NOT user.

            //HERE MORE

            verify(bookmarkRepository).save(any(Bookmark.class)); // verifies we actually called bookmarkRepository
        }
    }
}
