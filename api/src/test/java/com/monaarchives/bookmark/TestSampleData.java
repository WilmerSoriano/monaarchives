package com.monaarchives.bookmark;

import java.time.Instant;

import com.monaarchives.bookmark.domain.CreateBookmarkRequest;
import com.monaarchives.bookmark.domain.dto.BookmarkDto;
import com.monaarchives.bookmark.domain.entity.Bookmark;
import com.monaarchives.bookmark.domain.entity.BookmarkStatus;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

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

    // Unrelated to Bookmark function API. I need to create a method to create random offset of timestamps for each sample 
    public static Instant randomInstantDate() {
    long randomSeconds = ThreadLocalRandom.current().nextLong(0, 365 * 24 * 60 * 60);
    return Instant.now().minusSeconds(randomSeconds);
}


    public static Bookmark bookmarkListA() {
        Instant dateCreated = randomInstantDate();
        Instant dateUpdated = randomInstantDate();
        Instant dateLastClicked = randomInstantDate();

        return new Bookmark(
            UUID.randomUUID(),
            "GitHub",
            1,
            BookmarkStatus.READING,
            "github.com",
            "https://github.com",
            5,
            dateCreated,
            dateUpdated,
            dateLastClicked
        );
    }

    public static Bookmark bookmarkListB() {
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

    public static Bookmark bookmarkListC() {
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
    
    public static BookmarkDto createSampleBookmarkDto(Bookmark bookmark) {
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
