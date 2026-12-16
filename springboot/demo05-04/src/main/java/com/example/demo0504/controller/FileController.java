package com.example.demo0504.controller;

import cn.hutool.extra.servlet.JakartaServletUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
public class FileController {

    // 读取 application.properties 文件中的 filePath 属性
    @Value("${filePath}")
    private String filePath;

    /**
     * 前往上传页面
     * @return 页面名称
     */
    @GetMapping({"/upload", ""})
    public String goIndex() {
        return "upload";
    }

    /**
     * 将文件保存到指定文件夹
     * @param file 单个文件
     * @param files 多个文件
     * @return 重定向到controller层中前往下载页面的url
     * @throws IOException
     */
    @PostMapping("/upload")
    public String uploadAndGoDownLoad(@RequestPart("file") MultipartFile file,
                                      @RequestPart("files") List<MultipartFile> files) throws IOException {
        // 判断文件夹是否存在，若不存在，则创建文件夹
        File directoryFile = new File(filePath);
        if (!directoryFile.exists()) {
            // 创建多个文件夹
            directoryFile.mkdirs();
        }

        // 判断文件是否为空，若不为空，则保存文件
        if (!file.isEmpty()) {
            saveFile(file);
        }
        // 判断上传文件个数是否为 0
        if (files.size() > 0) {
            for (MultipartFile multipartFile : files) {
                if (!multipartFile.isEmpty()) {
                    saveFile(multipartFile);
                }
            }
        }
        return "redirect:/goDownload";
    }

    /**
     * 保存所有上传的文件名称，前往下载页面
     * @param model
     * @return 页面名称
     */
    @GetMapping("/goDownload")
    public String goDownload(Model model) {
        File file = new File(filePath);
        // 判断文件夹是否存在
        if (file.exists()) {
            // 获取文件夹下面的所有文件名称
            String[] list = file.list();
            model.addAttribute("fileNames", list);
        }
        return "download";
    }

    /**
     * 保存文件到指定位置
     * @param file 需要上传的文件
     * @throws IOException
     */
    public void saveFile(MultipartFile file) throws IOException {
        // 获取文件名
        String name = file.getOriginalFilename();
        file.transferTo(new File(filePath + name));
    }

    /**
     * 使用 Hutool 实现文件下载
     * @param fileName 要下载的文件名
     * @param response
     * @return
     */
    @GetMapping("/download")
    @ResponseBody
    public void downloadByHutool(@RequestParam(value = "fileName") String fileName,
                                 HttpServletResponse response) {
        // 防止中文乱码
        response.setCharacterEncoding("UTF-8");
        JakartaServletUtil.write(response, new File(filePath + fileName));
    }
}
