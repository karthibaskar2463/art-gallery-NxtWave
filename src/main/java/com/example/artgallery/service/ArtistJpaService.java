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

import com.example.artgallery.repository.*;
import com.example.artgallery.model.*;
import java.util.NoSuchElementException;

@Service
public class ArtistJpaService implements ArtistRepository {
	@Autowired
	private ArtistJpaRepository artistJpaRepository;

	@Autowired
	private GalleryJpaRepository galleryJpaRepository;

	@Autowired
	private ArtJpaRepository artJpaRepository;

	@Override
	public ArrayList<Artist> getArtists() {
		List<Artist> artistList = artistJpaRepository.findAll();
		ArrayList<Artist> artists = new ArrayList<>(artistList);
		return artists;
	}

	@Override
	public Artist getArtistById(int artistId) {
		try {
			Artist artist = artistJpaRepository.findById(artistId).get();
			return artist;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}

	}

	@Override
	public Artist addArtist(Artist artist) {

		List<Integer> galleryIds = new ArrayList<>();

		for (Gallery gallery : artist.getGalleries()) {
			galleryIds.add(gallery.getGalleryId());
		}

		List<Gallery> galleries = galleryJpaRepository.findAllById(galleryIds);

		if (galleries.size() != galleryIds.size()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
		}

		artist.setGalleries(galleries);

		artistJpaRepository.save(artist);
		return artist;

	}

	@Override
	public Artist updateArtist(int artistId, Artist artist) {
		try {
			Artist existingArtist = artistJpaRepository.findById(artistId).get();

			if (artist.getArtistName() != null) {
				existingArtist.setArtistName(artist.getArtistName());
			}

			if (artist.getGenre() != null) {
				existingArtist.setGenre(artist.getGenre());
			}

			if (artist.getGalleries() != null) {
				List<Integer> galleryIds = new ArrayList<>();

				for (Gallery gallery : artist.getGalleries()) {
					galleryIds.add(gallery.getGalleryId());
				}

				List<Gallery> galleries = galleryJpaRepository.findAllById(galleryIds);

				if (galleries.size() != galleryIds.size()) {
					throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
				}

				existingArtist.setGalleries(galleries);
			}
			return artistJpaRepository.save(existingArtist);
		} catch (NoSuchElementException e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public void deleteArtist(int artistId) {
		try {
			Artist artist = artistJpaRepository.findById(artistId).get();
			List<Art> arts = artJpaRepository.findByArtist(artist);

			for (Art art : arts) {
				art.setArtist(null);
			}
			artJpaRepository.saveAll(arts);

			artistJpaRepository.deleteById(artistId);
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		throw new ResponseStatusException(HttpStatus.NO_CONTENT);
	}

	@Override
	public List<Gallery> getGalleriesByArtistId(int artistId) {
		try {
			Artist artist = artistJpaRepository.findById(artistId).get();
			return artist.getGalleries();
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	@Override
	public List<Art> getArtsByArtistId(int artistId) {
		try {
			Artist artist = artistJpaRepository.findById(artistId).get();
			List<Art> arts = artJpaRepository.findByArtist(artist);
			return arts;
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}
}