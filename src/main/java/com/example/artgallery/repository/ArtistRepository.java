/*
 * You can use the following import statements
 *
 * import java.util.ArrayList;
 * import java.util.List;
 * 
 */

// Write your code here 
package com.example.artgallery.repository;

import java.util.ArrayList;
import java.util.List;
import com.example.artgallery.model.*;

public interface ArtistRepository {
    ArrayList<Artist> getArtists();

    Artist getArtistById(int artistId);

    Artist addArtist(Artist artist);

    Artist updateArtist(int artistId, Artist artist);

    void deleteArtist(int artistId);

    List<Gallery> getGalleriesByArtistId(int artistId);

    List<Art> getArtsByArtistId(int artistId);

}