package com.songs.songsrag.service;

import com.songs.songsrag.model.Song;
import com.songs.songsrag.model.SongEmbedding;
import com.songs.songsrag.model.dto.BulkSongRequest;
import com.songs.songsrag.model.dto.SongRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ai.document.Document;

import java.util.ArrayList;
import java.util.List;

@Service
public class SongEmbeddingService {
    private final SongRepository songRepository;
    private final VectorStore vectorStore;
    private final DatasetGeneratorComponent datasetGeneratorComponent;

    @Transactional
    public Integer createEmbeddingFromBulkSong(List<SongRequest> requestList) {
        if (requestList == null || requestList.isEmpty()) {
            throw new IllegalArgumentException("Song request list cannot be null or empty");
        }
        log.info("Starting bulk embedding for {} songs", requestList.size());

        List<Song> savedSongs = new ArrayList<>();
        List<Document> documents = new ArrayList<>();

    }
}
