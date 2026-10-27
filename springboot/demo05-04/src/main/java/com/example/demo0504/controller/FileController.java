package com.example.demo0504.controller;

import com.sun.jdi.PathSearchingVirtualMachine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@Controller
public class FileController {
    //    读取application.properties文件中的filepath属性
    @Value("${filepath}") {
        private String filepath;
        /*前往上传页面
         * @return页面名称
         * */
        @GetMapping("/toUpload", "")
        public String goIndex () {
            return "upload";
        }
        /*
         * 将文件保存到指定文件夹
         * @param file 单个文件
         * @param files 多个文件
         * @return  重定向到controller层中前往下载页面的url
         * @throws IOException
         * */

        @PostMapping("/upload")
        public String uploadAndDownload(MultipartFile file, List)
    }
}
