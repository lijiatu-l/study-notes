# 任务 4　文件上传与下载

> 模块五　Spring Boot 实现 Web 开发
>
> 本讲稿严格依据教材（第 111—117 页）编写，代码与配套项目 `demo05-4` 完全一致，可边讲边带同学逐行敲。

## 一、任务描述

在 Java Web 应用程序设计过程中，很多场景需要实现文件的上传和下载功能，如考试系统用户注册时要求上传个人照片和下载合格证书、电子邮件中添加附件和下载附件、办公系统中各种格式文件的上传和下载等。本任务将详细讲解 Java Web 应用中文件上传与下载的实现。

学完本任务，同学能够独立完成三件事：

- 做一个上传页面，支持**单文件**和**多文件**上传；
- 把上传的文件保存到项目外的指定文件夹；
- 做一个下载页面，把文件夹里的文件下载到本地。

## 二、任务实施

整个任务分两步：**先做上传，再做下载**。

### 步骤 1　上传文件

#### 1. 创建项目，引入依赖

创建新的 Spring Boot 项目 `demo05-4`，引入 **Spring Web** 和 **Thymeleaf** 两个依赖。

> 讲课提示：Spring Web 提供 `@Controller`、`@GetMapping` 这些 Web 能力；Thymeleaf 用来渲染 `templates` 目录下的 HTML 页面。少了 Thymeleaf，后面 `return "upload"` 会找不到页面。

#### 2. 创建上传页面 upload.html

文件上传分为单文件上传和多文件上传。首先在 `templates` 目录下创建上传页面 `upload.html`，具体代码如下。

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
    <head></head>
    <body>
        <h3>文件上传页面</h3>
        <form th:action="@{/upload}" method="post" enctype="multipart/form-data">
            选择单个文件<input type="file" name="file"><br><br>
            选择多个文件<input type="file" name="files" multiple><br><br>
            <input type="submit" value="上传">
        </form>
    </body>
</html>
```

> 讲课提示：讲这一页时重点敲三处——`th:action="@{/upload}"` 生成提交地址；`method="post"` 必须是 post；`enctype="multipart/form-data"` 少了这一行文件永远传不上去。两个文件框的 `name` 分别是 `file` 和 `files`，要和后面 Java 里的 `@RequestPart` 名字对上。

#### 3. 配置文件上传地址及大小限制

在 `application.properties` 中配置文件上传地址及文件大小限制，具体代码如下。

```properties
# 文件上传地址
filePath = E:/springboot_save_file/
# 配置单个文件的最大大小
spring.servlet.multipart.max-file-size = 20MB
# 设置文件的总大小
spring.servlet.multipart.max-request-size = 100MB
```

> 讲课提示：`filePath` 是文件真正保存的位置，放在项目外面，重新部署项目时文件不会丢。20MB 和 100MB 分别是单个文件和一次请求的总上限。

#### 4. 创建应用类 FileController

在 `controller` 目录下创建应用类 `FileController`，用于处理文件上传和下载的请求。先写上传相关的三个方法。

```java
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
}
```

> 讲课提示：`saveFile` 直接用原始文件名保存，所以同名文件会被覆盖——这是课本的写法，先照着做，课堂最后可以留作讨论。`transferTo` 才是真正把文件写到磁盘的那一句。

#### 5. 上传环节的小提示

教材在本步末尾给出三条提示，讲课时逐条念给同学：

- 前端向后端传递的 form 表单的 `enctype` 属性的值必须为 `multipart/form-data`。
- 前后端请求方式要一致，且必须为 post。
- `@RequestPart` 注解最好加上，但是不加也可以。

> 补充一句：`@RequestPart("file")` 括号里的名字必须和前端 input 的 `name` 完全一致，否则 Spring 找不到，直接报 400 错误。这里两个文件框都要选文件；如果只想选一个，会报 `Required part is not present`，这是课本写法的一个已知限制，照课本演示时两个框都选上即可。

### 步骤 2　下载文件

#### 1. 创建下载页面 download.html

首先在 `templates` 目录下创建下载页面 `download.html`，具体代码如下。

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
    <head>
        <script>
            function downloadFileByOpen(fileName) {
                window.open("http://localhost:8080/download?fileName=" + fileName);
            }
        </script>
    </head>
    <body>
        <h3>文件下载页面</h3>
        <div th:if="${fileNames} == null">没有文件可下载</div>
        <ul>
            <li th:each="fileName : ${fileNames}" th:text="${fileName} + ' 下载'"
                  th:onclick="downloadFileByOpen([[${fileName}]])"></li>
        </ul>
    </body>
</html>
```

> 讲课提示：`th:each` 把后台传来的文件名列表循环显示成一行一行；点击时调用 `downloadFileByOpen`，把文件名作为 `fileName` 参数拼到下载地址后面。

#### 2. 在 pom.xml 中引入 Hutool

后端实现文件下载方式，可以引用国内开源的 Hutool 工具类库。在 `pom.xml` 中引入 Hutool，具体代码如下。

```xml
<dependency>
    <groupId>cn.hutool</groupId>
    <artifactId>hutool-extra</artifactId>
    <version>5.8.8</version>
</dependency>
```

> 讲课提示：Hutool 是国产工具库，这里用它的 `ServletUtil.write` 一行代码就能把文件写进响应，不用自己手写文件流。

#### 3. 在 FileController 中增加下载方法

在 `FileController` 中增加下载功能，具体代码如下。

```java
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
```

> 讲课提示：`@RequestParam("fileName")` 接收页面传来的文件名，和 `filePath` 拼成完整路径，`JakartaServletUtil.write` 把文件写到浏览器。

#### 4. 一处版本适配说明

教材基于 Spring Boot 2.x 编写，代码中导入的是 `javax.servlet.http.HttpServletResponse`，下载工具类是 `ServletUtil`。本项目使用 Spring Boot 3.5.4，对应的包换成了 `jakarta.servlet.http.HttpServletResponse`，工具类换成 `JakartaServletUtil`，其余写法完全一致。讲课时点明这一处即可，避免同学照抄教材时报编译错误。

## 三、验证效果

接下来启动服务，验证文件上传与下载功能。

1. 在浏览器中访问 `http://localhost:8080/upload`，出现文件上传页面（教材图 5-4-1）。
2. 随意选择几个文件进行上传，上传成功后会进入下载页面，可以看到已经上传的文件（教材图 5-4-2）。
3. 打开文件上传的目录，查看是否有上传的文件（教材图 5-4-3）。
4. 单击文件名后面的"下载"链接，文件开始下载（教材图 5-4-4）。

| 验证步骤 | 访问地址 / 操作 | 看到的效果 |
|---------|----------------|-----------|
| 打开上传页 | `http://localhost:8080/upload` | 文件上传页面，两个选择框和一个上传按钮 |
| 上传文件 | 选择文件后点"上传" | 跳转到下载页，列出文件名 |
| 查看磁盘 | 打开 `E:/springboot_save_file/` | 出现刚刚上传的文件 |
| 下载文件 | 点击文件名后的"下载" | 浏览器下载该文件 |

## 四、总结反思

文件上传与下载是非常常见的功能，使用 Hutool 工具库可以让文件上传和下载的实现更加高效和简单，同时提高代码的可维护性。熟练掌握 Hutool 工具库的使用对于 Spring Boot 项目的文件操作是非常有帮助的。
