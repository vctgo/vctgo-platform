package com.vctgo.file.controller.service;

import com.alibaba.nacos.common.utils.IoUtils;
import com.vctgo.common.core.utils.file.FileTypeUtils;
import com.vctgo.common.core.utils.file.MimeTypeUtils;
import com.vctgo.common.core.exception.file.InvalidExtensionException;
import com.vctgo.file.utils.FileUploadUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.github.tobato.fastdfs.domain.fdfs.StorePath;
import com.github.tobato.fastdfs.service.FastFileStorageClient;

import java.io.InputStream;

/**
 * FastDFS 文件存储
 *
 * @author vctgo
 */
@Service
public class FastDfsSysFileServiceImpl implements ISysFileService
{
    /**
     * 域名或本机访问地址
     */
    @Value("${fdfs.domain}")
    public String domain;

    @Autowired
    private FastFileStorageClient storageClient;

    /**
     * FastDfs文件上传接口
     *
     * @param file 上传的文件
     * @return 访问地址
     * @throws Exception
     */
    @Override
    public String uploadFile(MultipartFile file) throws Exception
    {
        // 校验上传文件后缀,和本地存储保持一致
        String extension = FileTypeUtils.getExtension(file);
        if (!FileUploadUtils.isAllowedExtension(extension, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION))
        {
            throw new InvalidExtensionException(MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION, extension, file.getOriginalFilename());
        }
        InputStream inputStream = file.getInputStream();
        StorePath storePath = storageClient.uploadFile(inputStream, file.getSize(),
                FileTypeUtils.getExtension(file), null);
        IoUtils.closeQuietly(inputStream);
        return domain + "/" + storePath.getFullPath();
    }
}
