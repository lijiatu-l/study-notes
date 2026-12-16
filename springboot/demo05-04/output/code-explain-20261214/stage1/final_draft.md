# 任务 4　代码逐行详解

> 模块五　Spring Boot 文件上传与下载
>
> 本文档对配套项目 demo05-4 的全部代码逐行讲解，适合带同学一行一行敲、边敲边讲。

## 一、读代码前的整体认识

这个项目一共 6 个代码文件，按作用分成三组：

| 分组 | 文件 | 作用 |
|------|------|------|
| 启动与配置 | Demo0504Application.java、application.properties、pom.xml | 启动程序、配置上传路径、声明依赖 |
| 页面 | upload.html、download.html | 用户看到的上传页和下载页 |
| 控制器 | FileController.java | 核心：接收上传、列文件、实现下载 |

一次完整运行的调用顺序是：打开上传页 → 选文件提交 → 控制器保存到磁盘 → 跳转到下载页 → 点击文件名下载。带着这条主线去看每一行，就不容易迷路。

## 二、Demo0504Application.java　逐行讲解

文件位置：`src/main/java/com/example/demo0504/Demo0504Application.java`

整体作用：这是整个 Spring Boot 程序的入口，双击运行时就是从这里开始。

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `package com.example.demo0504;` | 声明包名。包相当于文件夹，把本项目代码归到 com.example.demo0504 下面。 |
| 3 | `import org.springframework.boot.SpringApplication;` | 导入 SpringApplication 类，它是启动 Spring Boot 程序的核心工具。 |
| 4 | `import org.springframework.boot.autoconfigure.SpringBootApplication;` | 导入 @SpringBootApplication 注解的定义。 |
| 6 | `@SpringBootApplication` | 打上这个注解，告诉 Spring：“这是主程序”。它会自动扫描本包及子包下的控制器等组件。 |
| 7 | `public class Demo0504Application {` | 定义主类，类名与文件名一致。 |
| 9 | `public static void main(String[] args) {` | 程序的 main 方法，Java 程序运行的起点。 |
| 10 | `SpringApplication.run(Demo0504Application.class, args);` | 真正启动程序的一行：启动内置 Tomcat 服务器、加载各种组件。 |
| 11 | `}` | main 方法结束。 |
| 12 | `}` | 类结束。 |

## 三、application.properties　逐行讲解

文件位置：`src/main/resources/application.properties`

整体作用：项目的配置文件，用“键 = 值”的形式保存参数，Java 代码通过 @Value 来读取。

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `# 文件上传地址` | 以 # 开头的是注释，程序不执行，只给人看。 |
| 2 | `filePath = E:/springboot_save_file/` | 定义上传目录。文件最终存到这个磁盘文件夹里，放在项目外面，重新部署项目时文件不会丢。 |
| 3 | `# 配置单个文件的最大大小` | 注释。 |
| 4 | `spring.servlet.multipart.max-file-size = 20MB` | 限制单个上传文件最大 20MB，超过会报错。 |
| 5 | `# 设置文件的总大小` | 注释。 |
| 6 | `spring.servlet.multipart.max-request-size = 100MB` | 限制一次请求的文件总大小 100MB，多文件上传时是所有文件相加。 |

## 四、FileController.java　逐行讲解

文件位置：`../../../src/main/java/com/example/demo0504/controller`

整体作用：这是整个任务最核心的类，5 个方法对应 5 个网址请求：打开上传页、处理上传、打开下载页、保存文件、下载文件。下面按代码顺序逐行讲。

### 1. 包声明与导入（第 1—13 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `package com.example.demo0504.controller;` | 声明本类在 controller 包下。主程序会自动扫描这个包。 |
| 3 | `import cn.hutool.extra.servlet.JakartaServletUtil;` | 导入 Hutool 的工具类，下载时用它把文件写进响应，一行搞定。 |
| 4 | `import org.springframework.beans.factory.annotation.Value;` | 导入 @Value 注解，用来读取配置文件里的值。 |
| 5 | `import org.springframework.stereotype.Controller;` | 导入 @Controller 注解，把本类标记为控制器。 |
| 6 | `import org.springframework.ui.Model;` | 导入 Model，用来往页面传数据（比如文件列表）。 |
| 7 | `import org.springframework.web.bind.annotation.*;` | 导入 Web 相关注解，星号表示这一包下全部导入，省得一个个写。 |
| 8 | `import org.springframework.web.multipart.MultipartFile;` | 导入 MultipartFile，它代表一个上传上来的文件。 |
| 10 | `import jakarta.servlet.http.HttpServletResponse;` | 导入响应对象，下载时用。注意新版本 Spring Boot 用 jakarta 这个包名。 |
| 11 | `import java.io.File;` | 导入 File 类，用来操作文件和文件夹。 |
| 12 | `import java.io.IOException;` | 导入输入输出异常，文件读写出错时会用到。 |
| 13 | `import java.util.List;` | 导入 List，用来接收多个文件。 |

### 2. 类声明与配置读取（第 15—20 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 15 | `@Controller` | 声明这是一个控制器类，Spring 启动时会自动发现它。 |
| 16 | `public class FileController {` | 类定义开始。 |
| 18 | `// 读取 application.properties 文件中的 filePath 属性` | 注释，说明下面两句的作用。 |
| 19 | `@Value("${filePath}")` | 关键注解：把配置文件里 filePath 的值自动填到下面的变量里。 |
| 20 | `private String filePath;` | 一个字符串变量，保存上传目录路径，值为 E:/springboot_save_file/。 |

### 3. goIndex 方法：打开上传页（第 26—29 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 26 | `@GetMapping({"/upload", ""})` | 映射 GET 请求。浏览器访问 /upload 或根路径时，调用下面的方法。花括号里放两个地址。 |
| 27 | `public String goIndex() {` | 方法名 goIndex，意思是“去首页（上传页）”。 |
| 28 | `return "upload";` | 返回页面名 upload，Thymeleaf 会去找 templates/upload.html 显示出来。 |
| 29 | `}` | 方法结束。 |

### 4. uploadAndGoDownLoad 方法：接收并保存上传文件（第 38—61 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 38 | `@PostMapping("/upload")` | 映射 POST /upload。表单点“上传”时以 post 方式提交到这里。 |
| 39 | `public String uploadAndGoDownLoad(@RequestPart("file") MultipartFile file,` | 方法开始。第一个参数 file 接收页面上的单个文件框，名字必须和页面 name="file" 一致。 |
| 40 | `@RequestPart("files") List<MultipartFile> files) throws IOException {` | 第二个参数 files 接收多个文件框，用 List 存。throws IOException 表示文件操作可能抛异常，先声明出来。 |
| 42 | `File directoryFile = new File(filePath);` | 用配置的路径创建一个 File 对象，代表上传文件夹。 |
| 43 | `if (!directoryFile.exists()) {` | 判断文件夹是否存在。! 是“不”的意思：如果不存在…… |
| 45 | `directoryFile.mkdirs();` | 那就创建文件夹。mkdirs 能一次创建多级目录。 |
| 46 | `}` | if 结束。 |
| 49 | `if (!file.isEmpty()) {` | 判断单个文件框是否选了文件：不是空的才保存。 |
| 50 | `saveFile(file);` | 调用下面的 saveFile 方法，把单个文件存到磁盘。 |
| 51 | `}` | if 结束。 |
| 53 | `if (files.size() > 0) {` | 判断多个文件框里是否有文件。 |
| 54 | `for (MultipartFile multipartFile : files) {` | 增强 for 循环，逐个取出每个文件。 |
| 55 | `if (!multipartFile.isEmpty()) {` | 同样判断是否为空文件。 |
| 56 | `saveFile(multipartFile);` | 逐个保存文件。 |
| 57 | `}` | 内层 if 结束。 |
| 58 | `}` | for 循环结束。 |
| 59 | `}` | 外层 if 结束。 |
| 60 | `return "redirect:/goDownload";` | 上传完成后重定向到 /goDownload，让浏览器跳转去下载页。用 redirect 可防止刷新页面时重复上传。 |
| 61 | `}` | 方法结束。 |

### 5. goDownload 方法：列出文件，打开下载页（第 68—78 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 68 | `@GetMapping("/goDownload")` | 映射 GET /goDownload，访问它就调用下面的方法。 |
| 69 | `public String goDownload(Model model) {` | 方法带一个 Model 参数，用来往页面传数据。 |
| 70 | `File file = new File(filePath);` | 创建 File 对象，指向上传文件夹。 |
| 72 | `if (file.exists()) {` | 判断文件夹是否存在。 |
| 74 | `String[] list = file.list();` | 列出文件夹下所有文件的名字，存到字符串数组里。 |
| 75 | `model.addAttribute("fileNames", list);` | 把文件列表放进 Model，名字叫 fileNames，页面就能取到并显示。 |
| 76 | `}` | if 结束。 |
| 77 | `return "download";` | 返回页面名 download，去找 templates/download.html 显示。 |
| 78 | `}` | 方法结束。 |

### 6. saveFile 方法：把文件写到磁盘（第 85—89 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 85 | `public void saveFile(MultipartFile file) throws IOException {` | 定义保存方法。void 表示不返回内容。throws IOException 声明可能抛出的异常。 |
| 87 | `String name = file.getOriginalFilename();` | 取得文件在用户电脑上的原始文件名，比如 photo.jpg。 |
| 88 | `file.transferTo(new File(filePath + name));` | 核心一行：把上传的文件写到“目录 + 文件名”这个位置，真正落盘。 |
| 89 | `}` | 方法结束。 |

> 教学提醒：这里直接用原始文件名保存，两个同名的文件后传的会覆盖先传的。这是课本的写法，先照着做，可作为课堂讨论点。

### 7. downloadByHutool 方法：实现文件下载（第 97—104 行）

| 行 | 代码 | 讲解 |
|----|------|------|
| 97 | `@GetMapping("/download")` | 映射 GET /download，浏览器访问这个地址就触发下载。 |
| 98 | `@ResponseBody` | 表示方法的返回值直接作为响应内容输出，而不是当作页面名。 |
| 99 | `public void downloadByHutool(@RequestParam(value = "fileName") String fileName,` | 方法开始。@RequestParam 接收地址栏里 fileName 参数，即要下载的文件名。 |
| 100 | `HttpServletResponse response) {` | 第二个参数是响应对象，用来把文件内容写给浏览器。 |
| 102 | `response.setCharacterEncoding("UTF-8");` | 设置编码为 UTF-8，防止中文文件名乱码。 |
| 103 | `JakartaServletUtil.write(response, new File(filePath + fileName));` | 核心一行：Hutool 把“目录 + 文件名”对应的文件写进响应，浏览器收到后开始下载。 |
| 104 | `}` | 方法结束。 |
| 105 | `}` | 类结束。 |

> 教学提醒：教材基于 Spring Boot 2.x 写的是 javax.servlet 和 ServletUtil；本项目用 Spring Boot 3.5.4，改为 jakarta.servlet 和 JakartaServletUtil，其余完全一样。

## 五、upload.html　逐行讲解

文件位置：`src/main/resources/templates/upload.html`

整体作用：给用户看的上传页面，两个文件选择框加一个上传按钮。

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `&lt;!DOCTYPE html&gt;` | 声明这是 HTML5 文档。 |
| 2 | `&lt;html xmlns:th="http://www.thymeleaf.org"&gt;` | 根标签，xmlns:th 声明使用 Thymeleaf 模板语法。 |
| 3 | `&lt;head&gt;&lt;/head&gt;` | 网页头部，课本里留空。 |
| 4 | `&lt;body&gt;` | 网页主体开始。 |
| 5 | `&lt;h3&gt;文件上传页面&lt;/h3&gt;` | 三级标题，显示“文件上传页面”。 |
| 6 | `&lt;form th:action="@{/upload}" method="post" enctype="multipart/form-data"&gt;` | 表单：th:action 生成提交地址 /upload；method="post" 必须用 post；enctype 必须是 multipart/form-data，否则文件传不上去。 |
| 7 | `选择单个文件&lt;input type="file" name="file"&gt;&lt;br&gt;&lt;br&gt;` | 单个文件选择框，name="file" 对应控制器第一个参数；br 是换行。 |
| 8 | `选择多个文件&lt;input type="file" name="files" multiple&gt;&lt;br&gt;&lt;br&gt;` | 多个文件选择框，name="files" 对应第二个参数；multiple 表示可以同时选多个。 |
| 9 | `&lt;input type="submit" value="上传"&gt;` | 提交按钮，显示文字“上传”。 |
| 10 | `&lt;/form&gt;` | 表单结束。 |
| 11 | `&lt;/body&gt;` | 主体结束。 |
| 12 | `&lt;/html&gt;` | 网页结束。 |

## 六、download.html　逐行讲解

文件位置：`src/main/resources/templates/download.html`

整体作用：列出所有已上传文件，点击文件名即可下载。

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `&lt;!DOCTYPE html&gt;` | 声明 HTML5 文档。 |
| 2 | `&lt;html xmlns:th="http://www.thymeleaf.org"&gt;` | 根标签，声明 Thymeleaf 命名空间。 |
| 3 | `&lt;head&gt;` | 网页头部开始。 |
| 4 | `&lt;script&gt;` | JavaScript 脚本开始。 |
| 5 | `function downloadFileByOpen(fileName) {` | 定义一个函数，参数是文件名。 |
| 6 | `window.open("http://localhost:8080/download?fileName=" + fileName);` | 打开一个新窗口访问下载地址，并把文件名拼到地址后面传给控制器。 |
| 7 | `}` | 函数结束。 |
| 8 | `&lt;/script&gt;` | 脚本结束。 |
| 9 | `&lt;/head&gt;` | 头部结束。 |
| 10 | `&lt;body&gt;` | 主体开始。 |
| 11 | `&lt;h3&gt;文件下载页面&lt;/h3&gt;` | 标题“文件下载页面”。 |
| 12 | `&lt;div th:if="${fileNames} == null"&gt;没有文件可下载&lt;/div&gt;` | 如果后台没传文件列表，就显示“没有文件可下载”。th:if 是条件判断。 |
| 13 | `&lt;ul&gt;` | 无序列表开始。 |
| 14 | `&lt;li th:each="fileName : ${fileNames}" th:text="${fileName} + ' 下载'"&gt;` | 循环语句：把 fileNames 里每个文件名生成一个列表项，显示“文件名 下载”。 |
| 15 | `th:onclick="downloadFileByOpen([[${fileName}]])"&gt;&lt;/li&gt;` | 给每一项绑定点击事件：点击时调用上面的函数，传入当前文件名。 |
| 16 | `&lt;/ul&gt;` | 列表结束。 |
| 17 | `&lt;/body&gt;` | 主体结束。 |
| 18 | `&lt;/html&gt;` | 网页结束。 |

> 说明：课本没有独立的“下载”按钮，而是把“下载”两个字拼在文件名后面，点击这一整行文字触发下载，与教材效果一致。

## 七、pom.xml　逐行讲解

文件位置：`pom.xml`

整体作用：Maven 的项目描述文件，声明项目信息和需要下载的依赖库。

| 行 | 代码 | 讲解 |
|----|------|------|
| 1 | `&lt;?xml version="1.0" encoding="UTF-8"?&gt;` | XML 声明：版本 1.0，编码 UTF-8。 |
| 2—3 | `&lt;project ...&gt;` | 根标签，声明 Maven 的命名空间和 schema。 |
| 4 | `&lt;modelVersion&gt;4.0.0&lt;/modelVersion&gt;` | 模型版本，固定写 4.0.0。 |
| 5—10 | `&lt;parent&gt;...&lt;/parent&gt;` | 父项目：继承 Spring Boot 3.5.4 的版本管理，这样下面的依赖不用写版本号。 |
| 11 | `&lt;groupId&gt;com.example&lt;/groupId&gt;` | 组织标识，一般是公司或作者域名倒写。 |
| 12 | `&lt;artifactId&gt;demo3&lt;/artifactId&gt;` | 项目标识，也是打包后 jar 文件的名字。 |
| 13 | `&lt;version&gt;0.0.1-SNAPSHOT&lt;/version&gt;` | 项目版本，SNAPSHOT 表示开发中的快照版本。 |
| 14—15 | `&lt;name&gt;`、`&lt;description&gt;` | 项目名称和描述。 |
| 16—18 | `&lt;properties&gt;...&lt;/properties&gt;` | 属性配置，这里把 Java 版本设为 17。 |
| 19 | `&lt;dependencies&gt;` | 依赖列表开始。 |
| 21—24 | `spring-boot-starter-web` | 依赖一：Spring Web，提供控制器、请求映射等 Web 能力。 |
| 27—30 | `spring-boot-starter-thymeleaf` | 依赖二：Thymeleaf，让程序能渲染 HTML 模板页面。 |
| 33—37 | `hutool-extra 5.8.8` | 依赖三：Hutool 工具库，提供文件下载的 JakartaServletUtil。 |
| 40—44 | `spring-boot-starter-test` | 依赖四：测试库，scope 为 test，只在测试时生效。 |
| 45 | `&lt;/dependencies&gt;` | 依赖列表结束。 |
| 47—54 | `&lt;build&gt;...&lt;/build&gt;` | 构建配置：加入 spring-boot-maven-plugin 插件，用来把项目打成可直接运行的 jar 包。 |
| 56 | `&lt;/project&gt;` | 根标签结束。 |

## 八、课堂串讲建议

按这个顺序带同学过一遍，边敲边讲：

1. 先启动类：main 方法怎么把程序跑起来。
2. 再配置：application.properties 里的路径和大小限制。
3. 然后页面：upload.html 表单三要素（action、post、enctype）。
4. 重点控制器：按 goIndex → uploadAndGoDownLoad → saveFile → goDownload → downloadByHutool 的顺序，对应一次完整的上传下载。
5. 最后下载页：th:each 如何把文件列表变成一行行。

这样从头到尾一条线走完，同学就能把每一行的作用串起来了。
