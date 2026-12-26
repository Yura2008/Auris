package com.music.bitchord

import com.music.bitchord.data.model.Song
import com.music.bitchord.data.spotify.LocalPlaylistStore
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class LocalPlaylistStoreTest {
    private fun song(id: String) = Song(videoId = id, title = id, artist = "Artist", thumbnailUrl = null)

    @Test
    fun localPlaylistCanBeEditedWithoutAnAccount() {
        LocalPlaylistStore.init(RuntimeEnvironment.getApplication())
        val playlist = LocalPlaylistStore.savePlaylist("My playlist", emptyList())
        val a = song("a")
        val b = song("b")
        try {
            assertFalse(playlist.isFolder)
            assertEquals(2, LocalPlaylistStore.addSongs(playlist.browseId, listOf(a, b, a)))
            assertEquals(0, LocalPlaylistStore.addSongs(playlist.browseId, listOf(a)))
            assertEquals(listOf("a", "b"), LocalPlaylistStore.getPlaylist(playlist.browseId)!!.songs.map { it.videoId })
            assertFalse(LocalPlaylistStore.reorderSongs(playlist.browseId, listOf("a", "b"), listOf(1, 1)))
            assertTrue(LocalPlaylistStore.reorderSongs(playlist.browseId, listOf("a", "b"), listOf(1, 0)))
            assertEquals(listOf("b", "a"), LocalPlaylistStore.getPlaylist(playlist.browseId)!!.songs.map { it.videoId })
            LocalPlaylistStore.renamePlaylist(playlist.browseId, "Renamed")
            assertEquals("Renamed", LocalPlaylistStore.getPlaylist(playlist.browseId)!!.title)
            LocalPlaylistStore.removeFromFolder(playlist.browseId, a)
            assertEquals(listOf("b"), LocalPlaylistStore.getPlaylist(playlist.browseId)!!.songs.map { it.videoId })
        } finally {
            LocalPlaylistStore.deletePlaylist(playlist.browseId)
        }
        assertNull(LocalPlaylistStore.getPlaylist(playlist.browseId))
    }
}
