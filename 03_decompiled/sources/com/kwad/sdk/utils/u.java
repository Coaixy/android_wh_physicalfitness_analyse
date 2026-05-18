package com.kwad.sdk.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class u {
    private static boolean O(File file) {
        File[] listFiles;
        if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (!O(file2)) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    private static int P(File file) {
        File[] listFiles;
        if (file == null || !file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i = 0;
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                i++;
            } else if (file2.isDirectory()) {
                i += P(file2);
            }
        }
        return i;
    }

    private static void a(File file, File file2, int[] iArr, int i) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return;
        }
        for (File file3 : listFiles) {
            com.kwad.sdk.core.d.c.d("DirectoryMover", "moveDirectoryContents file " + file3.getAbsolutePath());
            File file4 = new File(file2, file3.getName());
            if (file3.isDirectory()) {
                if (!file4.mkdirs()) {
                    com.kwad.sdk.core.d.c.d("DirectoryMover", "无法创建目录: " + file4.getAbsolutePath());
                }
                a(file3, file4, iArr, i);
                if (!file3.delete()) {
                    com.kwad.sdk.core.d.c.d("DirectoryMover", "无法删除目录: " + file3.getAbsolutePath());
                }
            } else {
                if (!f(file3, file4)) {
                    com.kwad.sdk.core.d.c.d("DirectoryMover", "无法移动文件: " + file3.getAbsolutePath());
                }
                iArr[0] = iArr[0] + 1;
            }
        }
    }

    public static void e(File file, File file2) {
        if (file.exists() && file.isDirectory()) {
            if (file2.exists()) {
                O(file2);
            }
            if (file2.mkdirs()) {
                a(file, file2, new int[]{0}, P(file));
                O(file);
            }
        }
    }

    private static boolean f(File file, File file2) {
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(file2).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    boolean delete = file.delete();
                    channel2.close();
                    channel.close();
                    return delete;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }
}
