package com.monaarchives.bookmark;

import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;

/*
    A list of possible data to be tested
*/
public final class TestSampleData {
    private TestSampleData(){}

    public static CreateBookmarkRequest createBookmarkRequestA(){
        return new CreateBookmarkRequest(
            "Test", 
            1, 
            BookmarkStatus.READING, 
            "test1", 
            "www.test1.com", 
            1
        );
    }
}
