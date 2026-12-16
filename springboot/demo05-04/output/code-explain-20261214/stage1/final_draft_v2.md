# 任务 4　代码逐行详解（代码注释版）

每个文件一段完整代码，讲解直接写成代码注释贴在对应行上方。

## Demo0504Application.java

```java
// 声明包名：把本项目的代码归到 com.example.demo0504 这个包下
package com.example.demo0504;

// 导入 SpringApplication：Spring Boot 的启动核心类
import org.springframework.boot.SpringApplication;
// 导入 @SpringBootApplication：主程序标记注解
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication：告诉 Spring 这是主程序，会自动扫描本包及子包下的组件
@SpringBootApplication
// 定义主类，类名必须和文件名一致
public class Demo0504Application {

    // main 方法：Java 程序运行的起点
    public static void main(String[] args) {
        // 真正启动程序：启动内置 Tomcat 服务器、加载所有组件
        SpringApplication.run(Demo0504Application.class, args);
    }
}
```

## application.properties

```properties
# 注释：以 # 开头，程序不执行，只给人看
# filePath：定义上传目录，文件最终存到这个磁盘文件夹，放在项目外面，重新部署不会丢
filePath = E:/springboot_save_file/
# 限制单个上传文件最大 20MB，超过会报错
spring.servlet.multipart.max-file-size = 20MB
# 限制一次请求的文件总大小 100MB，多文件上传时是所有文件相加
spring.servlet.multipart.max-request-size = 100MB
```

## FileController.java

```java
// 声明包名：本类放在 controller 包下，主程序会自动扫描这个包
package com.example.demo0504.controller;

// 导入 Hutool 的工具类，下载时用它把文件写进响应，一行搞定
import cn.hutool.extra.servlet.JakartaServletUtil;
// 导入 @Value 注解，用来读取配置文件里的值
import org.springframework.beans.factory.annotation.Value;
// 导入 @Controller 注解，把本类标记为控制器
import org.springframework.stereotype.Controller;
// 导入 Model，用来往页面传数据（比如文件列表）
import org.springframework.ui.Model;
// 导入 Web 相关注解，星号表示这一包下全部导入，省得一个个写
import org.springframework.web.bind.annotation.*;
// 导入 MultipartFile，它代表一个上传上来的文件
import org.springframework.web.multipart.MultipartFile;

// 导入响应对象，下载时用；注意新版本 Spring Boot 用 jakarta 这个包名
import jakarta.servlet.http.HttpServletResponse;
// 导入 File 类，用来操作文件和文件夹
import java.io.File;
// 导入输入输出异常，文件读写出错时会用到
import java.io.IOException;
// 导入 List，用来接收多个文件
import java.util.List;

// @Controller：声明这是一个控制器类，Spring 启动时会自动发现它
@Controller
// 类定义开始
public class FileController {

    // @Value("${filePath}")：把配置文件里 filePath 的值自动填到下面的变量里
    @Value("${filePath}")
    // 一个字符串变量，保存上传目录路径，值为 E:/springboot_save_file/
    private String filePath;

    // ===== 方法 1：打开上传页 =====
    // @GetMapping({"/upload", ""})：映射 GET 请求，访问 /upload 或根路径时调用下面的方法
    @GetMapping({"/upload", ""})
    // 方法名 goIndex，意思是"去首页（上传页）"
    public String goIndex() {
        // 返回页面名 upload，Thymeleaf 会去找 templates/upload.html 显示出来
        return "upload";
    }

    // ===== 方法 2：接收并保存上传文件 =====
    // @PostMapping("/upload")：映射 POST /upload，表单点"上传"时提交到这里
    @PostMapping("/upload")
    // 方法开始；第一个参数 file 接收单个文件框，名字必须和页面 name="file" 一致
    public String uploadAndGoDownLoad(@RequestPart("file") MultipartFile file,
    // 第二个参数 files 接收多个文件框，用 List 存；throws IOException 声明可能抛出的异常
                                      @RequestPart("files") List<MultipartFile> files) throws IOException {
        // 用配置的路径创建一个 File 对象，代表上传文件夹
        File directoryFile = new File(filePath);
        // 判断文件夹是否存在，! 是"不"的意思：如果不存在……
        if (!directoryFile.exists()) {
            // 那就创建文件夹，mkdirs 能一次创建多级目录
            directoryFile.mkdirs();
        }
        // 判断单个文件框是否选了文件：不是空的才保存
        if (!file.isEmpty()) {
            // 调用 saveFile 方法，把单个文件存到磁盘
            saveFile(file);
        }
        // 判断多个文件框里是否有文件
        if (files.size() > 0) {
            // 增强 for 循环，逐个取出每个文件
            for (MultipartFile multipartFile : files) {
                // 同样判断是否为空文件
                if (!multipartFile.isEmpty()) {
                    // 逐个保存文件
                    saveFile(multipartFile);
                }
            }
        }
        // 上传完成后重定向到 /goDownload，让浏览器跳转去下载页；用 redirect 可防止刷新时重复上传
        return "redirect:/goDownload";
    }

    // ===== 方法 3：列出文件，打开下载页 =====
    // @GetMapping("/goDownload")：映射 GET /goDownload，访问它就调用下面的方法
    @GetMapping("/goDownload")
    // 方法带一个 Model 参数，用来往页面传数据
    public String goDownload(Model model) {
        // 创建 File 对象，指向上传文件夹
        File file = new File(filePath);
        // 判断文件夹是否存在
        if (file.exists()) {
            // 列出文件夹下所有文件的名字，存到字符串数组里
            String[] list = file.list();
            // 把文件列表放进 Model，名字叫 fileNames，页面就能取到并显示
            model.addAttribute("fileNames", list);
        }
        // 返回页面名 download，去找 templates/download.html 显示
        return "download";
    }

    // ===== 方法 4：把文件写到磁盘 =====
    // 定义保存方法，void 表示不返回内容，throws IOException 声明可能抛出的异常
    public void saveFile(MultipartFile file) throws IOException {
        // 取得文件在用户电脑上的原始文件名，比如 photo.jpg
        String name = file.getOriginalFilename();
        // 核心一行：把上传的文件写到"目录 + 文件名"这个位置，真正落盘
        file.transferTo(new File(filePath + name));
    }
    // 注意：这里直接用原始文件名保存，同名文件后传的会覆盖先传的，这是课本写法

    // ===== 方法 5：实现文件下载 =====
    // @GetMapping("/download")：映射 GET /download，浏览器访问这个地址就触发下载
    @GetMapping("/download")
    // @ResponseBody：方法返回值直接作为响应内容输出，而不是当作页面名
    @ResponseBody
    // 方法开始；@RequestParam 接收地址栏里 fileName 参数，即要下载的文件名
    public void downloadByHutool(@RequestParam(value = "fileName") String fileName,
    // 第二个参数是响应对象，用来把文件内容写给浏览器
                                 HttpServletResponse response) {
        // 设置编码为 UTF-8，防止中文文件名乱码
        response.setCharacterEncoding("UTF-8");
        // 核心一行：Hutool 把"目录 + 文件名"对应的文件写进响应，浏览器收到后开始下载
        JakartaServletUtil.write(response, new File(filePath + fileName));
    }
    // 注意：教材用 javax.servlet 和 ServletUtil，本项目是 Spring Boot 3.x，
    //       改成 jakarta.servlet 和 JakartaServletUtil，其余完全一样
}
```

## upload.html

```html
<!-- 声明这是 HTML5 文档 -->
<!DOCTYPE html>
<!-- 根标签，xmlns:th 声明使用 Thymeleaf 模板语法 -->
<html xmlns:th="http://www.thymeleaf.org">
<!-- 网页头部，课本里留空 -->
<head></head>
<!-- 网页主体开始 -->
<body>
<!-- 三级标题，显示"文件上传页面" -->
<h3>文件上传页面</h3>
<!-- 表单：th:action 生成提交地址 /upload；method="post" 必须用 post；
     enctype 必须是 multipart/form-data，否则文件传不上去 -->
<form th:action="@{/upload}" method="post" enctype="multipart/form-data">
<!-- 单个文件选择框，name="file" 对应控制器第一个参数；br 是换行 -->
选择单个文件<input type="file" name="file"><br><br>
<!-- 多个文件选择框，name="files" 对应第二个参数；multiple 表示可同时选多个 -->
选择多个文件<input type="file" name="files" multiple><br><br>
<!-- 提交按钮，显示文字"上传" -->
<input type="submit" value="上传">
<!-- 表单结束 -->
</form>
<!-- 主体结束 -->
</body>
<!-- 网页结束 -->
</html>
```

## download.html

```html
<!-- 声明 HTML5 文档 -->
<!DOCTYPE html>
<!-- 根标签，声明 Thymeleaf 命名空间 -->
<html xmlns:th="http://www.thymeleaf.org">
<!-- 网页头部开始 -->
<head>
<!-- JavaScript 脚本开始 -->
<script>
<!-- 定义一个函数，参数是文件名 -->
function downloadFileByOpen(fileName) {
<!-- 打开新窗口访问下载地址，把文件名拼到地址后面传给控制器 -->
window.open("http://localhost:8080/download?fileName=" + fileName);
}
<!-- 脚本结束 -->
</script>
<!-- 头部结束 -->
</head>
<!-- 主体开始 -->
<body>
<!-- 标题"文件下载页面" -->
<h3>文件下载页面</h3>
<!-- 如果后台没传文件列表，就显示"没有文件可下载"，th:if 是条件判断 -->
<div th:if="${fileNames} == null">没有文件可下载</div>
<!-- 无序列表开始 -->
<ul>
<!-- 循环语句：把 fileNames 里每个文件名生成一个列表项，显示"文件名 下载" -->
<li th:each="fileName : ${fileNames}" th:text="${fileName} + ' 下载'"
<!-- 给每一项绑定点击事件：点击时调用上面的函数，传入当前文件名 -->
th:onclick="downloadFileByOpen([[${fileName}]])"></li>
</ul>
<!-- 列表、主体、网页依次结束 -->
</body>
</html>
```

## pom.xml

```xml
<!-- XML 声明：版本 1.0，编码 UTF-8 -->
<?xml version="1.0" encoding="UTF-8"?>
<!-- 根标签，声明 Maven 的命名空间和 schema -->
<project xmlns="http://maven.apache.org/POM/4.0.0" ...>
<!-- 模型版本，固定写 4.0.0 -->
<modelVersion>4.0.0</modelVersion>
<!-- 父项目：继承 Spring Boot 3.5.4 的版本管理，下面依赖不用写版本号 -->
<parent>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-parent</artifactId>
<version>3.5.4</version>
</parent>
<!-- 组织标识，一般是公司或作者域名倒写 -->
<groupId>com.example</groupId>
<!-- 项目标识，也是打包后 jar 文件的名字 -->
<artifactId>demo3</artifactId>
<!-- 项目版本，SNAPSHOT 表示开发中的快照版本 -->
<version>0.0.1-SNAPSHOT</version>
<!-- 项目名称和描述 -->
<name>demo3</name>
<description>demo3</description>
<!-- 属性配置，这里把 Java 版本设为 17 -->
<properties>
<java.version>17</java.version>
</properties>
<!-- 依赖列表开始 -->
<dependencies>
<!-- 依赖一：Spring Web，提供控制器、请求映射等 Web 能力 -->
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-web</artifactId>
</dependency>
<!-- 依赖二：Thymeleaf，让程序能渲染 HTML 模板页面 -->
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-thymeleaf</artifactId>
</dependency>
<!-- 依赖三：Hutool 工具库，提供文件下载的 JakartaServletUtil -->
<dependency>
<groupId>cn.hutool</groupId>
<artifactId>hutool-extra</artifactId>
<version>5.8.8</version>
</dependency>
<!-- 依赖四：测试库，scope 为 test，只在测试时生效 -->
<dependency>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-starter-test</artifactId>
<scope>test</scope>
</dependency>
</dependencies>
<!-- 构建配置：加入 spring-boot-maven-plugin 插件，把项目打成可直接运行的 jar -->
<build>
<plugins>
<plugin>
<groupId>org.springframework.boot</groupId>
<artifactId>spring-boot-maven-plugin</artifactId>
</plugin>
</plugins>
</build>
</project>
```
