package cn.gdsdxy.studyRoom.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
public class ImageUploadController {
    private static final String UPLOAD_DIR = "uploads/";
    @Autowired
    @Qualifier("dirPath")//注入Spring容器中名称为dirPath的Bean对象
    String dirPath;
    @PostMapping("/api/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("image") MultipartFile file) {
        try {
            // 将文件保存到服务器
            saveFile(file);
            return ResponseEntity.ok("文件上传成功");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("文件上传失败: " + e.getMessage());
        }
    }

    @GetMapping("/images/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            Path path = Paths.get(UPLOAD_DIR + filename);
            Resource resource = new UrlResource(path.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG).body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    private void saveFile(MultipartFile file) throws IOException {
        if (!file.isEmpty()) {
            byte[] bytes = file.getBytes();
            Path path = Paths.get(UPLOAD_DIR + file.getOriginalFilename());
            Files.write(path, bytes);
        }
    }
//----------------------------------------------------------------------------------

//private static final String UPLOAD_DIR = "uploads/";
//    @Autowired
//    @Qualifier("dirPath")//注入Spring容器中名称为dirPath的Bean对象
//    String dirPath;
//    @PostMapping("/uploads")
//    @ResponseBody//前端用Vue开发的，都要在控制类的方法或控制器类上方添加@ResponseBody
//    public ResponseEntity<String> handleImageUpload(@RequestParam("image") MultipartFile file) {
//        try {
//            // 保存文件到服务器
//            byte[] bytes = dirPath.getBytes();
//            String fileName = file.getOriginalFilename();
//            fileName = UUID.randomUUID()+"_"+fileName;
//            Path path = Paths.get(UUID.randomUUID()+"_" + file.getOriginalFilename());
//            Files.write(path, bytes);
//            System.out.println(bytes);
//
//            // 构建图片URL
//
//            dirPath = URLDecoder.decode(dirPath, "utf-8");//处理空格转化为%20
//            String imageUrl =" 上传成功";
//            file.transferTo(new File(dirPath+"/"+fileName));
//            return ResponseEntity.ok(imageUrl);
//
//        } catch (IOException e) {
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().body("上传失败");
//        }
//    }
}

