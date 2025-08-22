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

public interface GalleryRepository {

    ArrayList<Gallery> getGalleries();

    Gallery getGalleryById(int galleryId);

    Gallery addGallery(Gallery gallery);

    Gallery updateGallery(int galleryId, Gallery gallery);

    void deleteGallery(int galleryId);

    List<Artist> getArtistsByGalleryId(int galleryId);
}