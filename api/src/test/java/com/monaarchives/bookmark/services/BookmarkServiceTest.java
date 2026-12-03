package com.monaarchives.bookmark.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.annotation.DirtiesContext;

import com.monaarchives.bookmark.TestData;
import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.repository.BookmarkRepository;
import com.monaarchives.bookmark.service.BookmarkService;

@ExtendWith (MockitoExtension.class) // This test class will Integrates Mockito with JUnit 5.
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD) //  Makes sure every run is clean start
public class BookmarkServiceTest {

    @Mock
    private BookmarkRepository bookmarkRepository;

    @InjectMocks // Injects the Mock dependencies this class needs (which is just Repository)
    private BookmarkService bookmarkService;

    @Test
    void testCreateBookmarkSuccess(){
        CreateBookmarkRequest createBookmarkRequest= TestData.createBookmarkRequest1();
        
    }


    
}
