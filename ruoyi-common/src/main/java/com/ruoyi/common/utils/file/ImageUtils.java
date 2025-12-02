package com.ruoyi.common.utils.file;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.util.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.FileImageInputStream;
import javax.imageio.stream.ImageInputStream;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Iterator;

/**
 * 圖片處理工具類
 *
 * @author ruoyi
 */
public class ImageUtils {
    private static final Logger log = LoggerFactory.getLogger(ImageUtils.class);

    public static FileInputStream getNetImg(String imgUrl) throws IOException {
        File file = new File("img");
        FileInputStream fileInputStream = null;
        try {
            OutputStream output = Files.newOutputStream(file.toPath());
            BufferedOutputStream bufferedOutput = new BufferedOutputStream(output);
            byte[] bytes = getImage(imgUrl);
            if (bytes != null) {
                bufferedOutput.write(bytes);
            }
            fileInputStream = new FileInputStream(file);
            file.deleteOnExit();
            return fileInputStream;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return fileInputStream;
    }

    public static byte[] getImage(String imagePath) {
        InputStream is = getFile(imagePath);
        try {
            return IOUtils.toByteArray(is);
        } catch (Exception e) {
            log.error("圖片加載異常 {}", e);
            return null;
        } finally {
            IOUtils.closeQuietly(is);
        }
    }

    public static InputStream getFile(String imagePath) {
        try {
            byte[] result = readFile(imagePath);
            result = Arrays.copyOf(result, result.length);
            return new ByteArrayInputStream(result);
        } catch (Exception e) {
            log.error("獲取圖片異常 {}", e);
        }
        return null;
    }

    /**
     * 讀取文件為字節數據
     *
     * @param url 地址
     * @return 字節數據
     */
    public static byte[] readFile(String url) {
        InputStream in = null;
        try {
            if (url.startsWith("http")) {
                // 網絡地址
                URL urlObj = new URL(url);
                URLConnection urlConnection = urlObj.openConnection();
                urlConnection.setConnectTimeout(30 * 1000);
                urlConnection.setReadTimeout(60 * 1000);
                urlConnection.setDoInput(true);
                in = urlConnection.getInputStream();
            } else {
                // 本機地址
                String localPath = RuoYiConfig.getProfile();
                String downloadPath = localPath + StringUtils.substringAfter(url, Constants.RESOURCE_PREFIX);
                in = new FileInputStream(downloadPath);
            }
            return IOUtils.toByteArray(in);
        } catch (Exception e) {
            log.error("獲取文件路徑異常 {}", e);
            return null;
        } finally {
            IOUtils.closeQuietly(in);
        }
    }


    public static String cropImage(String srcImg, String uploadPath, int x, int y, int width, int height) throws IOException {
        FileInputStream fileInputStream = null;
        ImageInputStream imageInputStream = null;
        try {
            fileInputStream = getNetImg(srcImg);
            String extension = FilenameUtils.getExtension(srcImg);
            Iterator<ImageReader> it = ImageIO.getImageReadersByFormatName(extension);
//            Iterator<ImageReader> it = ImageIO.getImageReaders(new FileImageInputStream(new File(extension)));
            ImageReader reader = it.next();
            imageInputStream = ImageIO.createImageInputStream(fileInputStream);
            reader.setInput(imageInputStream, true);
            ImageReadParam param = reader.getDefaultReadParam();
            Rectangle rect = new Rectangle(x, y, width, height);
            param.setSourceRegion(rect);
            BufferedImage bi = reader.read(0, param);
            ImageIO.write(bi, extension, new File(uploadPath));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (fileInputStream != null)
                fileInputStream.close();
            if (imageInputStream != null)
                imageInputStream.close();
        }
        return uploadPath;
    }

    public static String getFileType(String filePath) {
        FileInputStream fis = null;
        /**
         * 根据文件名称，获取后缀名的方式，但是不保险
         */
        String extension = FilenameUtils.getExtension(filePath);
        try {
            fis = new FileInputStream(filePath);
            byte[] bs = new byte[1];
            fis.read(bs);
            String type = Integer.toHexString(bs[0]&0xFF);
            if("ff".equalsIgnoreCase(type))  extension = "JPEG";
            if("89".equalsIgnoreCase(type)) extension = "PNG";
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("获取图片类型出错 : " +  filePath);
        } finally {
            try{
                if(fis != null) fis.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return extension;
    }
}
