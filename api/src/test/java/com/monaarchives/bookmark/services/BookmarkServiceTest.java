package com.monaarchives.bookmark.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;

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

    @Nested // Help us find nested classes
    @DisplayName ("Create Bookmarks Service")
    class CreateBookmarkTest{
        
        // 1. Given - some input
        CreateBookmarkRequest createBookmarkRequestA = TestSampleData.createBookmarkRequestA();
        
        @Test
        void testCreateBookmarkSuccessfully(){
            System.out.println("=== Creating Bookmark ===");
            
            // 2. When - executing this logic
            when(bookmarkRepository.save(
                any(Bookmark.class) // Note: When createBookmark method is executed and reaches 'return BookmarkRepository', we need to tell Mockito what it should return.
            )).thenAnswer(invocation -> invocation.getArgument(0));
            final Bookmark bookSampleA = bookmarkService.createBookmark(createBookmarkRequestA);

            // 3. Then - expect this result
            assertNotNull(bookSampleA);
            verify(bookmarkRepository).save(any(Bookmark.class)); // verifies we actually called bookmarkRepository
        }

        @Test 
        void testCreateBookmarkValuesAreTrue(){
            System.out.println("=== Checking results ===");

            when(bookmarkRepository.save(
                any(Bookmark.class)
            )).thenAnswer(invocation -> invocation.getArgument(0));
            final Bookmark bookSampleA = bookmarkService.createBookmark(createBookmarkRequestA);
            
            // A UUID is provided by the Database, NOT the user.
            assertNull(bookSampleA.getId());

            // User result should display.
            assertEquals(createBookmarkRequestA.title(), bookSampleA.getTitle());
            System.out.println("   |Title: " + bookSampleA.getTitle());
            assertEquals(createBookmarkRequestA.chapter(), bookSampleA.getChapter());
            System.out.println("   |Chapter: " + bookSampleA.getChapter());
            assertEquals(createBookmarkRequestA.status(), bookSampleA.getStatus());
            System.out.println("   |Status: " + bookSampleA.getStatus());
            assertEquals(createBookmarkRequestA.dns(), bookSampleA.getDns());
            System.out.println("   |DNS: " + bookSampleA.getDns());
            assertEquals(createBookmarkRequestA.url(), bookSampleA.getUrl());
            System.out.println("   |URL: " + bookSampleA.getUrl());
            assertEquals(createBookmarkRequestA.rating(), bookSampleA.getRating());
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
            System.out.println("=== Listing Bookmarks ===");

             // Given
            Bookmark bookmarkA = TestSampleData.bookmarkListA();
            Bookmark bookmarkB = TestSampleData.bookmarkListB();
            Bookmark bookmarkC = TestSampleData.bookmarkListC();
            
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
                System.out.println("Contains a list:");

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

}
