package com.clothingstore.controller.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;

/**
 * UploadServlet handles image file uploads from the admin product add/edit pages.
 * The image is saved to C:\resources\images\ on the server disk.
 * Tomcat is configured to serve C:\resources at the /resources URL path,
 * so the image will be accessible at /resources/images/filename.
 */
@WebServlet(name = "UploadServlet", urlPatterns = {"/upload"})
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,
    maxFileSize = 1024 * 1024 * 10,
    maxRequestSize = 1024 * 1024 * 50
)
public class UploadServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get the uploaded file part from the form
        Part image = request.getPart("image");

        // Check that a file was actually uploaded before reading details from it
        if (image == null || image.getSize() == 0) {
            request.setAttribute("upload", "failure");
            return;
        }

        String fileName = image.getSubmittedFileName();
        if (fileName == null || fileName.isEmpty()) {
            request.setAttribute("upload", "failure");
            return;
        }

        // Only allow image files
        String lowerName = fileName.toLowerCase();
        boolean isValidImage = lowerName.endsWith(".png")
                            || lowerName.endsWith(".jpeg")
                            || lowerName.endsWith(".jpg");
        if (!isValidImage) {
            request.setAttribute("upload", "failure");
            return;
        }

        // Path on disk where the file is saved
        String diskFolder = "C:\\resources\\images";
        File dir = new File(diskFolder);
        if (!dir.exists()) dir.mkdirs();

        try {
            // Save the file to disk
            image.write(diskFolder + File.separator + fileName);

            // URL path that the browser will use to load this image
            // Must use forward slashes for the URL (not backslashes)
            // Tomcat is configured to serve C:\resources at /resources
            String urlPath = "resources/images/" + fileName;

            request.setAttribute("upload", "success");
            request.setAttribute("file", urlPath);
            System.out.println("Image uploaded successfully at URL: " + urlPath);
        } catch (IOException ex) {
            request.setAttribute("upload", "failure");
            System.out.println("Upload error: " + ex.getLocalizedMessage());
        }
    }
}
