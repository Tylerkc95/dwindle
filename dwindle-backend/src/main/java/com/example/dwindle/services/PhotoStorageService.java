
package com.example.dwindle.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestClient;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpMethod;

import java.io.IOException;
import java.util.UUID;
import java.util.Map;

@Service
public class PhotoStorageService {

    //Sets the values of the Supabase URL, API key, and bucket name from the application.properties file
    @Value("${supabase.url}")
    private String supabaseUrl;

    @Value("${supabase.key}")
    private String supabaseKey;

    @Value("${supabase.bucket}")
    private String bucket;

    // RestClient is used to make HTTP requests to the Supabase storage API; works like fetch in JavaScript.
    private final RestClient restClient = RestClient.create();

    // MultipartFile represents an uploaded file and has methods to access its content and metadata; works like FileReader in JavaScript.
    public String uploadPhoto(Integer itemId, MultipartFile file)
            throws IOException {

        // Check that a file was provided
        if (file.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "File is empty");
        }

        // Determine the file extension
        String extension = switch (
                String.valueOf(file.getContentType())) {
            case "image/jpeg" -> ".jpg";
            case "image/png" -> ".png";
            case "image/webp" -> ".webp";
            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Unsupported image type");
        };

        // Generate a unique file path
        String filePath = itemId + "/"
                + UUID.randomUUID() + extension;

        // Build the upload URL
        String uploadUrl = supabaseUrl
                + "/storage/v1/object/"
                + bucket + "/" + filePath;

        // Send the image to Supabase
        restClient.post() //POST method
                .uri(uploadUrl) //the URL to send the request to
                .header("apikey", supabaseKey) // the API key for authentication
                .contentType(MediaType.parseMediaType( // converts the content type string to a MediaType object, which is what .contentType() expects
                        file.getContentType())) // gets the content type of the file
                .body(file.getBytes()) // converts the file to a byte array and sets it as the request body
                .retrieve() // sends the request and retrieves the response
                .toBodilessEntity(); // returns only the status code and headers; discards the response body since we do not need it

        // Return the public URL
        return supabaseUrl
                + "/storage/v1/object/public/"
                + bucket + "/" + filePath;
    }

    public void deletePhoto(String photoUrl) {

        // The expected public URL prefix for the Supabase bucket
        String publicPrefix = supabaseUrl
                + "/storage/v1/object/public/"
                + bucket + "/";

        // Validate that photo URL is from the expected Supabase bucket by checking that it starts with the expected prefix
        if (!photoUrl.startsWith(publicPrefix)) {
            throw new IllegalArgumentException(
                    "Invalid photo URL");
        }

        // Extract the file path from the public URL by removing the prefix
        String filePath = photoUrl.substring(
                publicPrefix.length());

        restClient.method(HttpMethod.DELETE) // HttpMethod.DELETE provides .body method unlike .delete() method; body is required to delete a file in Supabase storage
                .uri(supabaseUrl + "/storage/v1/object/" + bucket) // the URL to send the request to
                .header("apikey", supabaseKey) // the API key for authentication
                .contentType(MediaType.APPLICATION_JSON) // sets the content type of the request to application/json
                .body(Map.of("prefixes", new String[]{filePath})) // Supabase endpoint supports deleting multiple files at once and expects an array of filepaths
                .retrieve() // sends the request and retrieves the response
                .toBodilessEntity(); // returns only the status code and headers; discards the response body since we do not need it
    }
}
