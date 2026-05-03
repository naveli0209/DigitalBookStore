package com.bookstore.action;

import com.bookstore.dao.BookDAO;
import com.bookstore.model.Book;
import com.bookstore.model.User;
import com.opensymphony.xwork2.ActionSupport;
import org.apache.struts2.ServletActionContext;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

/**
 * Admin uploads new books
 */
public class AddBookAction extends ActionSupport {

    private String title, author;
    private double price;

    private File fileUpload;
    private String fileUploadFileName;

    private File imageUpload;
    private String imageUploadFileName;
    
    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(double price) { this.price = price; }

    public void setFileUpload(File fileUpload) { this.fileUpload = fileUpload; }
    public void setFileUploadFileName(String fileUploadFileName) {
        this.fileUploadFileName = fileUploadFileName;
    }
    public void setImageUpload(File imageUpload) {
        this.imageUpload = imageUpload;
    }

    public void setImageUploadFileName(String imageUploadFileName) {
        this.imageUploadFileName = imageUploadFileName;
    }

    @Override
    public String execute() throws Exception {

        HttpSession session = ServletActionContext.getRequest().getSession();
        User user = (User) session.getAttribute("user");

        // Only admin allowed
        if (user == null || !"ADMIN".equals(user.getRole())) {
            addActionError("Unauthorized Access");
            return ERROR;
        }

        String uploadPath = ServletActionContext.getServletContext()
                .getRealPath("/uploads/books");

        File dir = new File(uploadPath);
        if (!dir.exists()) dir.mkdirs();

        File destFile = new File(dir, fileUploadFileName);
        Files.copy(fileUpload.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        
     // IMAGE UPLOAD
        String imagePath = ServletActionContext.getServletContext()
                .getRealPath("/uploads/images");

        File imgDir = new File(imagePath);
        if (!imgDir.exists()) imgDir.mkdirs();

        File imgDest = new File(imgDir, imageUploadFileName);

        Files.copy(imageUpload.toPath(), imgDest.toPath(), StandardCopyOption.REPLACE_EXISTING);

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setPrice(price);
        book.setPdf_path("uploads/books/" + fileUploadFileName);
        book.setImage_path("uploads/images/" + imageUploadFileName);

        BookDAO dao = new BookDAO();
        dao.addBook(book);

        addActionMessage("Book added successfully!");

        return SUCCESS;
    }
}