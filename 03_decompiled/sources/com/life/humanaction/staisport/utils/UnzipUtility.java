package com.life.humanaction.staisport.utils;

import com.alibaba.idst.nui.FileUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class UnzipUtility {
    private static final int BUFFER_SIZE = 4096;

    private static void extractFile(ZipInputStream zipInputStream, String str) throws IOException {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str));
        byte[] bArr = new byte[4096];
        while (true) {
            int read = zipInputStream.read(bArr);
            if (read == -1) {
                bufferedOutputStream.close();
                return;
            }
            bufferedOutputStream.write(bArr, 0, read);
        }
    }

    public static void unzip(String str, String str2) throws IOException {
        File file = new File(str2);
        if (!file.exists()) {
            file.mkdir();
        }
        String name = new File(str).getName();
        name.substring(name.lastIndexOf(FileUtil.FILE_EXTENSION_SEPARATOR));
        int i = 0;
        while (true) {
            File file2 = new File(str2, name + String.format(".z%02d", Integer.valueOf(i)));
            if (!file2.exists()) {
                return;
            }
            File file3 = new File(str2, name + String.format(".z%02d", Integer.valueOf(i)));
            if (!file3.exists()) {
                file3.mkdir();
            }
            unzipFile(file2.getAbsolutePath(), file3.getAbsolutePath());
            i++;
        }
    }

    private static void unzipFile(String str, String str2) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(Files.newInputStream(Paths.get(str, new String[0]), new OpenOption[0]));
        for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
            String str3 = str2 + File.separator + nextEntry.getName();
            if (nextEntry.isDirectory()) {
                new File(str3).mkdir();
            } else {
                extractFile(zipInputStream, str3);
            }
            zipInputStream.closeEntry();
        }
        zipInputStream.close();
    }
}
