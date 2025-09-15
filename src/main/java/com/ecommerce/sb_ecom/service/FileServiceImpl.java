package com.ecommerce.sb_ecom.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileServiceImpl implements FileService{
    @Override
    public String uploadFile(String dir, MultipartFile file) throws IOException {
        //file name of the original file
        String original = file.getOriginalFilename();
        //create unique file name to be stored to avoid any naming conflicts
        String randomId = UUID.randomUUID().toString();
        //let's say randomId=1234, so filename will be 1234.png
        String fileName = randomId.concat(original.substring(original.lastIndexOf('.')));
        String filePath = dir + File.separator + fileName;
        //check if directory exists, else create
        File directory = new File(dir);
        if(!directory.exists()){
            directory.mkdir();
        }
        //upload to server in the directory with the path that we generated
        Files.copy(file.getInputStream(), Paths.get(filePath));
        //return file name
        return fileName;
    }

}
