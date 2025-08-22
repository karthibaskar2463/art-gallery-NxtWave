/*
 * You can use the following import statements
 *
 * import org.springframework.beans.factory.annotation.Autowired;
 * import org.springframework.http.HttpStatus;
 * import org.springframework.stereotype.Service;
 * import org.springframework.web.server.ResponseStatusException;
 * 
 * import java.util.*;
 *
 */

// Write your code here 
package com.example.artgallery.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

import com.example.artgallery.model.*;
import com.example.artgallery.repository.*;

@Service
public class GalleryJpaService implements GalleryRepository {
	@Autowired
	private GalleryJpaRepository galleryJpaRepository;

	@Autowired
	private ArtistJpaRepository artistJpaRepository;

	@Override
	public ArrayList<Gallery> getGalleries() {
		List<Gallery> galleryList = galleryJpaRepository.findAll();
		ArrayList<Gallery> galleries = new ArrayList<>(galleryList);
		return galleries;
	}

	@Override
	public Gallery getGalleryById(int galleryId) {
		try {
			Gallery gallery = galleryJpaRepository.findById(galleryId).get();
			return gallery;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public Gallery addGallery(Gallery gallery) {
		List<Integer> artistIds = new ArrayList<>();

		for (Artist artist : gallery.getArtists()) {
			artistIds.add(artist.getArtistId());
		}

		List<Artist> artists = artistJpaRepository.findAllById(artistIds);

		gallery.setArtists(artists);

		for (Artist artist : artists) {
			artist.getGalleries().add(gallery);
		}
		Gallery savedGallery = galleryJpaRepository.save(gallery);
		artistJpaRepository.saveAll(artists);
		return savedGallery;

	}

	@Override
	public Gallery updateGallery(int galleryId, Gallery gallery) {
		try {
			Gallery existingGallery = galleryJpaRepository.findById(galleryId).get();

			if (gallery.getGalleryName() != null) {
				existingGallery.setGalleryName(gallery.getGalleryName());
			}

			if (gallery.getLocation() != null) {
				existingGallery.setLocation(gallery.getLocation());
			}

			if (gallery.getArtists() != null) {
				List<Artist> existingArtists = existingGallery.getArtists();

				for (Artist artist : existingArtists) {
					artist.getGalleries().remove(existingGallery);
				}

				artistJpaRepository.saveAll(existingArtists);

				List<Integer> newArtistIds = new ArrayList<>();

				for (Artist artist : gallery.getArtists()) {
					newArtistIds.add(artist.getArtistId());
				}

				List<Artist> newArtists = artistJpaRepository.findAllById(newArtistIds);

				for (Artist artist : newArtists) {
					artist.getGalleries().add(existingGallery);
				}
				artistJpaRepository.saveAll(newArtists);

				existingGallery.setArtists(newArtists);
			}
			return galleryJpaRepository.save(existingGallery);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void deleteGallery(int galleryId) {
		try {
			Gallery gallery = galleryJpaRepository.findById(galleryId).get();

			List<Artist> artists = gallery.getArtists();

			for (Artist artist : artists) {
				artist.getGalleries().remove(gallery);
			}
			artistJpaRepository.saveAll(artists);
			galleryJpaRepository.deleteById(galleryId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		throw new ResponseStatusException(HttpStatus.NO_CONTENT);
	}

	@Override
	public List<Artist> getArtistsByGalleryId(int galleryId) {
		try {
			Gallery gallery = galleryJpaRepository.findById(galleryId).get();
			List<Artist> artists = gallery.getArtists();
			return artists;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}
}