package com.monaarchives.bookmark.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.test.annotation.DirtiesContext;

import com.monaarchives.bookmark.TestSampleData;
import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.PatchBookmarkRequest;
import com.monaarchives.bookmark.domain.UpdateBookmarkRequest;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;
import com.monaarchives.bookmark.exception.BookmarkNotFoundExeception;
import com.monaarchives.bookmark.repository.BookmarkRepository;
import com.monaarchives.bookmark.service.impl.BookmarkServiceImpl;


@ExtendWith (MockitoExtension.class) // This test class will Integrates Mockito with JUnit 5.
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD) //  Makes sure every run is clean start
public class BookmarkServiceTest {

    @Mock
    private BookmarkRepository bookmarkRepository;

    @InjectMocks // Injects the Mock dependencies this class needs (which is just Repository)
    private BookmarkServiceImpl bookmarkService;

    @Nested // Help us find nested classes
    @DisplayName ("Create Bookmarks Service")
    class CreateBookmarkTest{
        
        // 1. Given - some input
        CreateBookmarkRequest createBookmarkRequestSampleA = TestSampleData.createBookmarkRequestSampleA();
        
        @Test
        void testCreateBookmarkSuccessfully(){
            // 2. When - executing this logic
            when(bookmarkRepository.save(
                any(Bookmark.class) // Note: When createBookmark method is executed and reaches 'return BookmarkRepository', we need to tell Mockito what it should return.
            )).thenAnswer(invocation -> invocation.getArgument(0));
            final Bookmark bookSampleA = bookmarkService.createBookmark(createBookmarkRequestSampleA);

            // 3. Then - expect this result
            assertNotNull(bookSampleA);
            verify(bookmarkRepository).save(any(Bookmark.class)); // verifies we actually called bookmarkRepository
        }

        @Test 
        void testCreateBookmarkValuesAreTrue(){
            System.out.println("Checking results...");

            when(bookmarkRepository.save(
                any(Bookmark.class)
            )).thenAnswer(invocation -> invocation.getArgument(0));
            final Bookmark bookSampleA = bookmarkService.createBookmark(createBookmarkRequestSampleA);
            
            // A UUID is provided by the Database, NOT the user.
            assertNull(bookSampleA.getId());

            // User result should display.
            assertEquals(createBookmarkRequestSampleA.title(), bookSampleA.getTitle());
            System.out.println("   |Title: " + bookSampleA.getTitle());
            assertEquals(createBookmarkRequestSampleA.chapter(), bookSampleA.getChapter());
            System.out.println("   |Chapter: " + bookSampleA.getChapter());
            assertEquals(createBookmarkRequestSampleA.status(), bookSampleA.getStatus());
            System.out.println("   |Status: " + bookSampleA.getStatus());
            assertEquals(createBookmarkRequestSampleA.dns(), bookSampleA.getDns());
            System.out.println("   |DNS: " + bookSampleA.getDns());
            assertEquals(createBookmarkRequestSampleA.url(), bookSampleA.getUrl());
            System.out.println("   |URL: " + bookSampleA.getUrl());
            assertEquals(createBookmarkRequestSampleA.rating(), bookSampleA.getRating());
            System.out.println("   |Rating: " + bookSampleA.getRating());

            // The date is provided by service.
            assertNotNull(bookSampleA.getDateCreated());
            assertNotNull(bookSampleA.getDateUpdated());
            assertNotNull(bookSampleA.getDateLastClicked());
            System.out.println("|Date created: " + bookSampleA.getDateCreated());
        }
    }

    @Nested // Help us find nested classes
    @DisplayName ("List Bookmarks Service")
    class ListBookmarkTest{
        @Test 
        void shouldListBookmarksASC() {

             // Given
            Bookmark bookmarkA = TestSampleData.bookmarkSampleA();
            Bookmark bookmarkB = TestSampleData.bookmarkSampleB();
            Bookmark bookmarkC = TestSampleData.bookmarkSampleC();
            
            // Pre-made sample of list of bookmark
            List<Bookmark> listBookmark = List.of(bookmarkA, bookmarkB, bookmarkC);

            when(bookmarkRepository.findAll(
                Sort.by(Sort.Direction.ASC, "dateCreated")
            )).thenReturn(listBookmark);

            // When
            List<Bookmark> result = bookmarkService.listBookmark();

            // Then
            assertNotNull(result);

            if(result.isEmpty()){
                System.out.println("Must be empty:");
                assertTrue(result.isEmpty());
            }
            else{
                System.out.println("Contains a list...");

                verify(bookmarkRepository).findAll(
                    Sort.by(Sort.Direction.ASC, "dateCreated")
                );

                assertEquals(3, result.size());
            }

            // Print out results in a proper format.(raw print is very messy)
            int num = 0;
            for(Bookmark book: result){
                num++;
                System.out.println("{\n SampleBookmark"+ num + 
                    "\n ID=" + book.getId()+ 
                    "\n title=" + book.getTitle()+
                    "\n chapter=" + book.getChapter()+
                    "\n DNS=" + book.getDns()+
                    "\n URL=" + book.getUrl()+
                    "\n rating=" + book.getRating()+
                    "\n dateCreated=" + book.getDateCreated()+
                    "\n dateUpdated=" + book.getDateUpdated()+
                    "\n dateLastClicked=" + book.getDateLastClicked()+
                    "}\n"
                );
            }

        }
    }

    @Nested
    @DisplayName("Update Bookmark Service")
    class UpdateBookmarkTest {

        @Test
        void shouldUpdateBookmarkSuccessfully() {

            // Given
            UUID bookmarkId = UUID.randomUUID();
            Bookmark bookmark = TestSampleData.bookmarkSampleA();

            UpdateBookmarkRequest request = new UpdateBookmarkRequest(
                "Updated Title",
                99,
                BookmarkStatus.AXED,
                "updated-domain.com",
                "https://updated-domain.com",
                4
            );
            
            // For testing purpose, ID we placed a random ID letting Spring know it should return this result.
            when(bookmarkRepository.findById(bookmarkId))// They are not related nor is it correct, Spring expect an ID.
                .thenReturn(Optional.of(bookmark));

            when(bookmarkRepository.save(any(Bookmark.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

            // When
            Bookmark result = bookmarkService.updateBookmark(bookmarkId, request);

            // Then
            System.out.println("Checking results...");
            assertEquals("Updated Title", result.getTitle());
            System.out.println(" | " + result.getTitle());
            assertEquals(99, result.getChapter());
            System.out.println(" | " + result.getChapter());
            assertEquals(BookmarkStatus.AXED, result.getStatus());
            System.out.println(" | " + result.getStatus());
            assertEquals("updated-domain.com", result.getDns());
            System.out.println(" | " + result.getDns());
            assertEquals("https://updated-domain.com", result.getUrl());
            System.out.println(" | " + result.getUrl());
            assertEquals(4, result.getRating());
            System.out.println(" | " + result.getRating());
            assertNotNull(result.getDateUpdated());
            System.out.println(" | " + result.getDateUpdated());

            verify(bookmarkRepository).findById(bookmarkId);
            verify(bookmarkRepository).save(bookmark);
        }

        @Test
        void shouldThrowExceptionWhenBookmarkDoesNotExist() {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            UpdateBookmarkRequest request = new UpdateBookmarkRequest(
                "Updated Title",
                99,
                TestSampleData.bookmarkSampleA().getStatus(),
                "updated-domain.com",
                "https://updated-domain.com",
                4
            );

            when(bookmarkRepository.findById(bookmarkId))
                .thenReturn(Optional.empty());

            // When
            BookmarkNotFoundExeception exception = assertThrows(
                BookmarkNotFoundExeception.class,
                () -> bookmarkService.updateBookmark(bookmarkId, request)
            );

            //Then
            assertEquals(bookmarkId, exception.getId());

            verify(bookmarkRepository).findById(bookmarkId);
            verify(bookmarkRepository, never()).save(any(Bookmark.class));
        }
    }

    @Nested
    @DisplayName("Patch Bookmark Service")
    class PatchBookmarkTest {

        @Test
        void shouldUpdateOnlySelectedFields() {
            // Given
            UUID bookmarkId = UUID.randomUUID();
            Bookmark bookmark = TestSampleData.bookmarkSampleA();

            String originalDns = bookmark.getDns();
            Integer originalChapter = bookmark.getChapter();
            Integer originalRating = bookmark.getRating();

            PatchBookmarkRequest request = new PatchBookmarkRequest(
                "Patched Title",
                null,
                null,
                null,
                "https://patched-url.com",
                null
            );

            when(bookmarkRepository.findById(bookmarkId))
                .thenReturn(Optional.of(bookmark));

            when(bookmarkRepository.save(any(Bookmark.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

            // When
            Bookmark result = bookmarkService.patchBookmark(bookmarkId, request);

            // Then
            System.out.println("Checking results...");
            assertEquals("Patched Title", result.getTitle());
            System.out.println(" | " + result.getTitle());
            assertEquals("https://patched-url.com", result.getUrl());
            System.out.println(" | " + result.getUrl());

            // These fields should remain unchanged.
            assertEquals(originalDns, result.getDns());
            System.out.println(" | " + result.getDns());
            assertEquals(originalChapter, result.getChapter());
            System.out.println(" | " + result.getChapter());
            assertEquals(originalRating, result.getRating());
            System.out.println(" | " + result.getRating());

            assertNotNull(result.getDateUpdated());

            verify(bookmarkRepository).findById(bookmarkId);
            verify(bookmarkRepository).save(bookmark);
        }
    }

    @Nested
    @DisplayName("Patch-Update Last Clicked Date Service")
    class PatchVisitedBookmarkTest {

        @Test
        void shouldUpdateLastClickedTimestamp() {
            // Given
            UUID bookmarkId = UUID.randomUUID();
            Bookmark bookmark = TestSampleData.bookmarkSampleA();

            Instant originalDate = bookmark.getDateLastClicked();
            Instant beforeUpdate = Instant.now();

            when(bookmarkRepository.findById(bookmarkId))
                .thenReturn(Optional.of(bookmark));

            when(bookmarkRepository.save(any(Bookmark.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

            // When
            Bookmark result = bookmarkService.patchVisitedBookmark(bookmarkId);

            Instant afterUpdate = Instant.now();

            // Then
            System.out.println("Checking results...");
            assertNotNull(result.getDateLastClicked());

            System.out.println(" | Result=" + result.getDateLastClicked());

            assertTrue(result.getDateLastClicked().isAfter(originalDate));
            System.out.println(" | original=" + originalDate);
            assertFalse(result.getDateLastClicked().isBefore(beforeUpdate));
            System.out.println(" | before=" + beforeUpdate);
            assertFalse(result.getDateLastClicked().isAfter(afterUpdate));
            System.out.print(" | after=" + afterUpdate);

            verify(bookmarkRepository).findById(bookmarkId);
            verify(bookmarkRepository).save(bookmark);
        }
    }

    @Nested
    @DisplayName("Delete Bookmark Service")
    class DeleteBookmarkTest {

        @Test
        void shouldDeleteBookmarkSuccessfully() {
            // Given
            UUID bookmarkId = UUID.randomUUID();

            // When
            bookmarkService.deleteBookmark(bookmarkId);

            // Then
            verify(bookmarkRepository).deleteById(bookmarkId);
        }
    }
}
