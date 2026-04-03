package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/*
通用的controller,可以用来文件上传等操作
 */
@RestController
@RequestMapping("/admin/common")
@Api(tags = "通用接口")
@Slf4j
public class CommonController {

    // 本地文件存储路径，可通过配置文件覆盖
    @Value("${sky.upload.local-path:D:/springboottakefood/sky-take-out/sky-take-out/sky-server/uploads}")
    private String localUploadPath;

    @ApiOperation("文件上传")
    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file){
        log.info("文件上传：{}",file);
        try {
            // 创建上传目录（如果不存在）
            File uploadDir = new File(localUploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + suffix;

            // 保存到本地
            Path targetPath = Paths.get(localUploadPath, newFilename);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            // 返回访问URL（相对于下载接口）
            String fileUrl = "/admin/common/download?name=" + newFilename;
            log.info("文件上传成功：{}", fileUrl);
            return Result.success(fileUrl);
        } catch (IOException e) {
            log.error("文件上传失败：{}", e);
        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }

    @ApiOperation("图片下载")
    @GetMapping("/download")
    public void download(String name, HttpServletResponse response) {
        log.info("图片下载请求：{}", name);
        try {
            // 本地文件路径
            Path filePath = Paths.get(localUploadPath, name);
            // 如果本地文件不存在，尝试加上 .svg 后缀（placeholder 图片）
            if (!Files.exists(filePath)) {
                filePath = Paths.get(localUploadPath, name + ".svg");
            }
            // 如果还不存在，返回默认占位图
            if (!Files.exists(filePath)) {
                filePath = Paths.get(localUploadPath, "default.svg");
            }

            File file = filePath.toFile();
            if (!file.exists()) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }

            // 根据扩展名设置 Content-Type
            String fname = file.getName();
            MediaType mediaType;
            if (fname.endsWith(".svg")) {
                mediaType = MediaType.valueOf("image/svg+xml");
            } else if (fname.endsWith(".png")) {
                mediaType = MediaType.IMAGE_PNG;
            } else if (fname.endsWith(".jpg") || fname.endsWith(".jpeg")) {
                mediaType = MediaType.IMAGE_JPEG;
            } else if (fname.endsWith(".gif")) {
                mediaType = MediaType.IMAGE_GIF;
            } else {
                mediaType = MediaType.APPLICATION_OCTET_STREAM;
            }

            response.setContentType(mediaType.toString());
            response.setHeader("Content-Disposition", "inline; filename=" + file.getName());
            response.setContentLengthLong(file.length());

            try (InputStream in = Files.newInputStream(filePath);
                 ServletOutputStream out = response.getOutputStream()) {
                byte[] buffer = new byte[4096];
                int len;
                while ((len = in.read(buffer)) != -1) {
                    out.write(buffer, 0, len);
                }
                out.flush();
            }
        } catch (Exception e) {
            log.error("图片下载失败：{}", e);
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
