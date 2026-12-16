package com.example.demo.controller;
import org.springframework.beans.DirectFieldAccessor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileLockInterruptionException;
import java.util.List;

@Controller
public class FileController {
    @Value("${filepath}")
    private String filepath;

    //前往文件上传页
    @GetMapping("/upload")
    public String upload() {
        return "upload";
    }
//    将文件保存到指定文件夹
    @PostMapping("/upload")
    public String uploadAndGoDownload(@RequestPart("file") MultipartFile file, @RequestPart("files") List<MultipartFile> files)
            throws IOException {

//    判断文件夹是否存在 若不存在 则创建文件夹
        File directory = new File(filepath);
        if (!directory.exists()) {
            directory.mkdir();
        }
        if (!file.isEmpty()) {
            file.transferTo(new File(filepath + file.getOriginalFilename()));
        }
        if (files.size() > 0) {
            for (MultipartFile f : files) {
                if (!f.isEmpty()) {
                    f.transferTo(new File(filepath + f.getOriginalFilename()));
                }
            }
        }
        return "download.html";
    }

//    保存文件到指定位置
    public void savefile(MultipartFile file) throws IOException {
        String name = file.getOriginalFilename();
        file.transferTo(new File(filepath + name));
    }
}
