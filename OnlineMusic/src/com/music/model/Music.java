package com.music.model;

public class Music {
    private int id;
    private String title;
    private String artist;
    private String album;
    private String url;       // “Ù¿÷Œƒº˛ URL
    private String coverUrl;  // ∑‚√Ê URL

    public Music() {}

    public Music(String title, String artist, String album, String url, String coverUrl) {
        this.title = title;
        this.artist = artist;
        this.album = album;
        this.url = url;
        this.coverUrl = coverUrl;
    }

    public int getId() { 
        return id; 
    }

    public void setId(int id) { 
        this.id = id; 
    }

    public String getTitle() { 
        return title; 
    }

    public void setTitle(String title) { 
        this.title = title; 
    }

    public String getArtist() { 
        return artist; 
    }

    public void setArtist(String artist) { 
        this.artist = artist; 
    }

    public String getAlbum() { 
        return album; 
    }

    public void setAlbum(String album) { 
        this.album = album; 
    }

    public String getUrl() { 
        return url; 
    }

    public void setUrl(String url) { 
        this.url = url; 
    }

    public String getCoverUrl() { 
        return coverUrl; 
    }

    public void setCoverUrl(String coverUrl) { 
        this.coverUrl = coverUrl; 
    }
}
