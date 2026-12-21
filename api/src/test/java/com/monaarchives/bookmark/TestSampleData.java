package com.monaarchives.bookmark;

import java.time.Instant;

import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.PatchBookmarkRequest;
import com.monaarchives.bookmark.domain.UpdateBookmarkRequest;
import com.monaarchives.bookmark.domain.dto.BookmarkDto;
import com.monaarchives.bookmark.domain.dto.CreateBookmarkRequestDto;
import com.monaarchives.bookmark.domain.dto.PatchBookmarkRequestDto;
import com.monaarchives.bookmark.domain.dto.UpdateBookmarkRequestDto;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

/*
    A list of possible data to be tested
*/
public final class TestSampleData {
    private TestSampleData(){}

    // Unrelated to Bookmark function API. I need to create a method to create random offset of timestamps for each sample 
    public static Instant randomInstantDate() {
        long randomSeconds = ThreadLocalRandom.current().nextLong(0, 365 * 24 * 60 * 60);
        return Instant.now().minusSeconds(randomSeconds);
    }

    // =========== Create Bookmark Request Sample ===========
    public static CreateBookmarkRequest createBookmarkRequestSampleA(){
        return new CreateBookmarkRequest(
            "Test", 
            1, 
            BookmarkStatus.READING, 
            "test1", 
            "https://www.test1.com", 
            1
        );
    }

    public static CreateBookmarkRequest createBookmarkRequestSampleD(){
        return new CreateBookmarkRequest(
            "TestingDto", 
            1, 
            BookmarkStatus.COMPLETED, 
            "testingdto", 
            "https://www.testingdto.com", 
            3
        );
    }

    public static String invalidCreateBookmarkRequestSampleA(){
        return """
            {
                "title": "",
                "chapter": 1, 
                "status": "READING",
                "dns": "test1.com",
                "url": "https://www.test1.com",
                "rating": 1
            }
            """;
    }

    // =========== Update Bookmark Request Sample ===========
    public static UpdateBookmarkRequest updateBookmarkRequestSampleD(){
        return new UpdateBookmarkRequest(
                    "Updated Title",
                    10,
                    BookmarkStatus.AXED,
                    "updated.com",
                    "https://updated.com",
                    4
                );
    }

    // =========== Patch Bookmark Request Sample ===========
    public static PatchBookmarkRequest patchBookmarkRequestSampleD() {
        return new PatchBookmarkRequest(
            "Patched Title",
            null,
            null,
            null,
            null,
            null
        );
    }

    // =========== Create Bookmark Request Dto Sample ===========
    public static CreateBookmarkRequestDto createBookmarkRequestDtoSampleA(){
        return new CreateBookmarkRequestDto(
            "Test", 
            1, 
            BookmarkStatus.READING, 
            "test1", 
            "https://www.test1.com", 
            1
        );
    }

    public static CreateBookmarkRequestDto createBookmarkRequestDtoSampleD(){
        return new CreateBookmarkRequestDto(
            "TestingDto", 
            1, 
            BookmarkStatus.COMPLETED, 
            "testingdto", 
            "https://www.testingdto.com", 
            3
        );
    }

    // =========== Update Bookmark Request Dto Sample ===========
    public static UpdateBookmarkRequestDto updateBookmarkRequestDtoSampleD(){
        return new UpdateBookmarkRequestDto(
                    "Updated Title",
                    10,
                    BookmarkStatus.AXED,
                    "updated.com",
                    "https://updated.com",
                    4
                );
    }

    // =========== Patch Bookmark Request Dto Sample ===========
    public static PatchBookmarkRequestDto patchBookmarkRequestDtoSampleD() {
        return new PatchBookmarkRequestDto(
            "Patched Title",
            null,
            null,
            null,
            null,
            null
        );
    }
    
    // =========== Bookmark Sample ===========
    public static Bookmark bookmarkSampleA() {
        Instant dateCreated = randomInstantDate();
        Instant dateUpdated = randomInstantDate();
        Instant dateLastClicked = randomInstantDate();

        return new Bookmark(
            UUID.randomUUID(),
            "Test", 
            1, 
            BookmarkStatus.READING, 
            "test1", 
            "https://www.test1.com", 
            1,
            dateCreated,
            dateUpdated,
            dateLastClicked
        );
    }

    public static Bookmark bookmarkSampleB() {
        Instant dateCreated = randomInstantDate();
        Instant dateUpdated = Instant.now();
        Instant dateLastClicked = randomInstantDate();

        return new Bookmark(
            UUID.randomUUID(),
            "Stack Overflow",
            25,
            BookmarkStatus.COMPLETED,
            "stackoverflow.com",
            "https://stackoverflow.com",
            4,
            dateCreated,
            dateUpdated,
            dateLastClicked
        );
    }

    public static Bookmark bookmarkSampleC() {
        Instant dateCreated = Instant.now();
        Instant dateUpdated = Instant.now();
        Instant dateLastClicked = Instant.now();

        return new Bookmark(
            UUID.randomUUID(),
            "Spring Documentation",
            10,
            BookmarkStatus.READING,
            "spring.io",
            "https://spring.io",
            5,
            dateCreated,
            dateUpdated,
            dateLastClicked            
        );
    }

    // Same as Bookmark request Sample B
    public static Bookmark bookmarkSampleD() {
        Instant dateCreated = Instant.now();
        Instant dateUpdated = Instant.now();
        Instant dateLastClicked = Instant.now();

        return new Bookmark(
            UUID.randomUUID(),
            "TestingDto", 
            1, 
            BookmarkStatus.COMPLETED, 
            "testingdto", 
            "https://www.testingdto.com", 
            3,
            dateCreated,
            dateUpdated,
            dateLastClicked            
        );
    }

    // No ID, Database should provide
    public static Bookmark bookmarkSampleE(){
        Instant currentTime = Instant.now();

        return new Bookmark(
            null,
            "Repository Test",
            10,
            BookmarkStatus.READING,
            "repositorytest.com",
            "https://repositorytest.com",
            4,
            currentTime,
            currentTime,
            currentTime
        );
    }

    // Needed the actual function of Dto to actually convert Sample to Dto (The SpringBoot MockitoBean only simulates convertion but return null.)
    public static BookmarkDto actualBookmarkDtoMethod(Bookmark bookmark) {
        return new BookmarkDto(
            bookmark.getId(),
            bookmark.getTitle(),
            bookmark.getChapter(),
            bookmark.getStatus(),
            bookmark.getDns(),
            bookmark.getUrl(),
            bookmark.getRating(),
            bookmark.getDateCreated(),
            bookmark.getDateUpdated(),
            bookmark.getDateLastClicked()
        );
    }
    
}
