package com.opos.mobad.service.b;

import android.text.TextUtils;
import java.io.File;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    private static int a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return c(new File(str));
        } catch (Exception e) {
            com.opos.cmn.an.f.a.a("MobFileTool", "", (Throwable) e);
            return 0;
        }
    }

    public static long b(File file) {
        long j = 0;
        if (!com.opos.cmn.an.e.b.a.a(file)) {
            return 0L;
        }
        try {
        } catch (Exception e) {
            com.opos.cmn.an.f.a.c("FileTool", "", e);
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return 0L;
        }
        for (File file2 : listFiles) {
            j += file2.isDirectory() ? b(file2) : file2.length();
        }
        return j;
    }

    private static int c(File file) {
        File[] listFiles;
        int i = 0;
        if (file != null) {
            try {
                if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                    i = listFiles.length;
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MobFileTool", "", (Throwable) e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getFolderFilesCount folderFile=");
        sb.append(file != null ? file.getAbsolutePath() : com.igexin.push.core.b.m);
        sb.append(",count=");
        sb.append(i);
        com.opos.cmn.an.f.a.b("MobFileTool", sb.toString());
        return i;
    }

    private static void d(File file) {
        StringBuilder sb;
        String str;
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles.length > 0) {
                for (File file2 : listFiles) {
                    d(file2);
                }
            }
            sb = new StringBuilder();
            str = "removeDirectory = ";
        } else {
            sb = new StringBuilder();
            str = "removeFile = ";
        }
        sb.append(str);
        sb.append(file.getAbsolutePath());
        com.opos.cmn.an.f.a.b("MobFileTool", sb.toString());
        file.delete();
    }

    public static void a(File file) {
        String str;
        if (file != null && file.exists() && file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (e.a(file2)) {
                        a(file2, false);
                    }
                }
                return;
            }
            str = "clearEmptyDir but null listFiles";
        } else {
            str = "clearEmptyDir but folder not exist";
        }
        com.opos.cmn.an.f.a.b("MobFileTool", str);
    }

    public static void a(File file, long j, int i) {
        a(file, j, i, false);
    }

    private static void a(File file, long j, int i, boolean z) {
        File[] listFiles;
        if (!file.exists() || !file.isDirectory()) {
            com.opos.cmn.an.f.a.b("MobFileTool", "folder not exist");
            return;
        }
        long b = b(file);
        int a2 = a(file.getAbsolutePath());
        if (b < j && a2 < i) {
            com.opos.cmn.an.f.a.b("MobFileTool", "video cache size not over max size or over max count,don't need clear video cache.");
            return;
        }
        com.opos.cmn.an.f.a.b("MobFileTool", "video cache size over max size or over max count,start clear video cache.");
        if (!file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length <= 0) {
            return;
        }
        Arrays.sort(listFiles, new Comparator<File>() { // from class: com.opos.mobad.service.b.c.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(File file2, File file3) {
                long lastModified = file2.lastModified() - file3.lastModified();
                if (lastModified > 0) {
                    return 1;
                }
                return lastModified == 0 ? 0 : -1;
            }

            @Override // java.util.Comparator
            public boolean equals(Object obj) {
                return true;
            }
        });
        for (int i2 = 0; i2 < listFiles.length / 2; i2++) {
            a(listFiles[i2], z);
        }
    }

    public static void a(File file, File file2) {
        if (file != null) {
            try {
                if (file.exists()) {
                    if (!file.isDirectory()) {
                        com.opos.cmn.an.f.a.b("MobFileTool", "dir not directory");
                        return;
                    }
                    File[] listFiles = file.listFiles();
                    if (listFiles != null && listFiles.length > 0) {
                        for (File file3 : listFiles) {
                            if (!file3.isDirectory()) {
                                String name = file3.getName();
                                if (TextUtils.isEmpty(name) || file2 == null || !name.equals(file2.getName())) {
                                    a(file3, true);
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.a("MobFileTool", "", (Throwable) e);
                return;
            }
        }
        com.opos.cmn.an.f.a.b("MobFileTool", "clear but null file");
    }

    private static final void a(File file, boolean z) {
        if (file == null || !file.exists()) {
            com.opos.cmn.an.f.a.b("MobFileTool", "dirtyFile not exists");
            return;
        }
        if (z && file.isDirectory()) {
            com.opos.cmn.an.f.a.b("MobFileTool", "skip for directFile", file.getAbsolutePath());
            return;
        }
        File file2 = new File(file.getAbsolutePath() + "_dirty");
        if (file2.exists()) {
            com.opos.cmn.an.f.a.b("MobFileTool", "dirtyFile exist");
            d(file2);
        } else if (file.renameTo(file2)) {
            d(file2);
        } else {
            com.opos.cmn.an.f.a.b("MobFileTool", "rn fail");
        }
    }
}
