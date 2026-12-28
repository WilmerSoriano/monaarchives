/*import { useEffect, useState } from "react";
import type { Bookmark, BookmarkFormData } from "../types/bookmark";
import {
  getBookmarks,
  createBookmark as apiCreateBookmark,
  updateBookmark as apiUpdateBookmark,
  deleteBookmark as apiDeleteBookmark,
  markBookmarkVisited,
} from "../services/bookmarkApi";

export function useBookmarks() {
  // Stores bookmarks retrieved from the backend and tracks loading and API errors.
  const [bookmarks, setBookmarks] = useState<Bookmark[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  // Loads the bookmark collection when the hook is first mounted.
  useEffect(() => { let isMounted = true;

    async function loadBookmarks() {
      try {
        const data = await getBookmarks();

        if (isMounted) {
          setBookmarks(data);
          setError(null);
        }
      } catch (error) {
        if (isMounted) {
          setError(error instanceof Error ? error.message : "Failed to load bookmarks.");
        }
      } finally {
        if (isMounted) {
          setLoading(false);
        }
      }
    }

    loadBookmarks();

    return () => {isMounted = false;};}, []);

  // Creates a bookmark through the API and adds the returned entity to the collection.
  const addBookmark = async (data: BookmarkFormData) => {
    try {
      const newBookmark = await apiCreateBookmark(data);

      setBookmarks((current) => [...current, newBookmark]);
      setError(null);

      return newBookmark;
    } catch (error) {
      setError(error instanceof Error ? error.message : "Failed to create bookmark.");
      throw error;
    }
  };

  // Replaces the selected bookmark with the updated entity returned by the API.
  const updateBookmark = async (id: string, data: BookmarkFormData) => {
    try {
      const updatedBookmark = await apiUpdateBookmark(id, data);

      setBookmarks((current) =>current.map((bookmark) => bookmark.id === id ? updatedBookmark : bookmark));

      setError(null);

      return updatedBookmark;
    } catch (error) {
      setError(error instanceof Error ? error.message : "Failed to update bookmark.");
      throw error;
    }
  };

  // Deletes the selected bookmark through the API and removes it from the collection.
  const deleteBookmark = async (id: string) => {
    try {
      await apiDeleteBookmark(id);

      setBookmarks((current) => current.filter((bookmark) => bookmark.id !== id));

      setError(null);
    } catch (error) {
      setError(error instanceof Error ? error.message : "Failed to delete bookmark.");
      throw error;
    }
  };

  // Records a visit through the backend and updates the bookmark with its returned timestamp.
  const markVisited = async (id: string) => {
    try {
      const updatedBookmark = await markBookmarkVisited(id);

      setBookmarks((current) => current.map((bookmark) =>bookmark.id === id ? updatedBookmark : bookmark));

      setError(null);

      return updatedBookmark;
    } catch (error) {
      setError(error instanceof Error ? error.message : "Failed to record bookmark visit.");
      throw error;
    }
  };

  // Exposes bookmark data and its management functions to components that use this hook.
  return { bookmarks, loading, error, addBookmark, updateBookmark, deleteBookmark, markVisited };
}
*/

// Removes any API usage
import { useState } from "react";
import type { Bookmark, BookmarkFormData } from "../types/bookmark";
import { sampleBookmarks } from "../data/sampleBookmarks";

export function useBookmarks() {
  // Initializes the demo with a fresh copy of the sample bookmarks.
  const [bookmarks, setBookmarks] = useState<Bookmark[]>(
    () => structuredClone(sampleBookmarks)
  );

  // The demo does not need to load data from an API.
  const loading = false;
  const [error, setError] = useState<string | null>(null);

  // Creates a temporary bookmark in React state.
  const addBookmark = async (data: BookmarkFormData) => {
    const now = new Date().toISOString();

    const newBookmark: Bookmark = {
      id: crypto.randomUUID(),
      ...data,
      dateCreated: now,
      dateUpdated: now,
      dateLastClicked: now,
    };

    setBookmarks((current) => [...current, newBookmark]);
    setError(null);

    return newBookmark;
  };

  // Updates an existing bookmark while preserving its creation date.
  const updateBookmark = async (id: string, data: BookmarkFormData) => {
    const existingBookmark = bookmarks.find(
      (bookmark) => bookmark.id === id
    );

    if (!existingBookmark) {
      const message = "Bookmark not found.";
      setError(message);
      throw new Error(message);
    }

    const updatedBookmark: Bookmark = {
      ...existingBookmark,
      ...data,
      dateUpdated: new Date().toISOString(),
    };

    setBookmarks((current) =>
      current.map((bookmark) =>
        bookmark.id === id ? updatedBookmark : bookmark
      )
    );

    setError(null);
    return updatedBookmark;
  };

  // Removes a bookmark from the current demo session.
  const deleteBookmark = async (id: string) => {
    setBookmarks((current) =>
      current.filter((bookmark) => bookmark.id !== id)
    );

    setError(null);
  };

  // Updates the last-visited timestamp for a bookmark.
  const markVisited = async (id: string) => {
    const updatedBookmark = bookmarks.find(
      (bookmark) => bookmark.id === id
    );

    if (!updatedBookmark) {
      const message = "Bookmark not found.";
      setError(message);
      throw new Error(message);
    }

    const result: Bookmark = {
      ...updatedBookmark,
      dateLastClicked: new Date().toISOString(),
    };

    setBookmarks((current) =>
      current.map((bookmark) =>
        bookmark.id === id ? result : bookmark
      )
    );

    setError(null);
    return result;
  };

  return {
    bookmarks,
    loading,
    error,
    addBookmark,
    updateBookmark,
    deleteBookmark,
    markVisited,
  };
}
