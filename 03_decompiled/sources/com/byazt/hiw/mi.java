package com.byazt.hiw;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.alipay.sdk.util.e;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

@com.byazt.od.st(st = {0, 1, 465, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class mi {

    @com.byazt.od.st(st = {0, 1, 465, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st extends File {
        public st(File file, String str) {
            super(file, str);
        }
    }

    private static int ix(String str, int i) {
        return st((str + "-" + i) + ".dex.number");
    }

    public static void st(File file, String str, int i) throws IOException {
        String str2 = ".dex";
        String str3 = "classes";
        if (!file.exists() || str == null) {
            throw new IOException("Could not check apk info " + file.getAbsolutePath());
        }
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(file);
            try {
                ArrayList arrayList = new ArrayList();
                File file2 = new File(com.byazt.flx.l.lg(str, i));
                st(file2);
                int i2 = 1;
                int i3 = 1;
                while (true) {
                    StringBuilder sb = new StringBuilder(str3);
                    Object obj = "";
                    sb.append(i3 == i2 ? "" : Integer.valueOf(i3));
                    sb.append(str2);
                    ZipEntry entry = zipFile2.getEntry(sb.toString());
                    if (entry == null) {
                        st(str, i, file.getName(), arrayList);
                        com.byazt.qi.mi.st(zipFile2);
                        return;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str3);
                    if (i3 != i2) {
                        obj = Integer.valueOf(i3);
                    }
                    sb2.append(obj);
                    sb2.append(str2);
                    st stVar = new st(file2, sb2.toString());
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < 3 && i5 == 0) {
                        try {
                            st(zipFile2, entry, stVar, str3);
                            i5 = i2;
                        } catch (IOException e) {
                            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to extract entry from " + stVar.getAbsolutePath(), e);
                        }
                        i4++;
                        StringBuilder sb3 = new StringBuilder("Plugin-MultiDex Extraction ");
                        sb3.append(i5 != 0 ? "succeeded" : e.f2397a);
                        sb3.append(" '");
                        sb3.append(stVar.getAbsolutePath());
                        sb3.append("': length ");
                        String str4 = str2;
                        String str5 = str3;
                        sb3.append(stVar.length());
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, sb3.toString());
                        if (i5 == 0) {
                            stVar.delete();
                            if (stVar.exists()) {
                                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to delete corrupted secondary dex '" + stVar.getPath() + "'");
                            }
                        }
                        str2 = str4;
                        str3 = str5;
                        i2 = 1;
                    }
                    String str6 = str2;
                    String str7 = str3;
                    if (i5 == 0) {
                        throw new IOException("Could not create zip file " + stVar.getAbsolutePath() + " for secondary dex (" + i3 + ")");
                    }
                    arrayList.add(stVar);
                    i3++;
                    str2 = str6;
                    str3 = str7;
                    i2 = 1;
                }
            } catch (Throwable th) {
                th = th;
                zipFile = zipFile2;
                com.byazt.qi.mi.st(zipFile);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String st(String str, int i) {
        int ix = ix(str, i);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 1; i2 <= ix; i2++) {
            sb.append(new st(new File(com.byazt.flx.l.lg(str, i)), i2 == 1 ? "classes.dex" : "classes" + i2 + ".dex").getAbsolutePath());
            sb.append(":");
        }
        if (sb.length() != 0) {
            sb.delete(sb.length() - 1, sb.length());
        }
        return sb.toString();
    }

    private static void st(ZipFile zipFile, ZipEntry zipEntry, st stVar, String str) throws IOException {
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        File createTempFile = File.createTempFile("tmp-".concat(String.valueOf(str)), ".dex", stVar.getParentFile());
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(createTempFile));
            try {
                byte[] bArr = new byte[1048576];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, read);
                    }
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (createTempFile.setReadOnly()) {
                    if (createTempFile.renameTo(stVar)) {
                        st(inputStream);
                        createTempFile.delete();
                        return;
                    }
                    throw new IOException("Failed to rename \"" + createTempFile.getAbsolutePath() + "\" to \"" + stVar.getAbsolutePath() + "\"");
                }
                throw new IOException("Failed to mark readonly \"" + createTempFile.getAbsolutePath() + "\" (tmp of \"" + stVar.getAbsolutePath() + "\")");
            } catch (Throwable th) {
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            st(inputStream);
            createTempFile.delete();
            throw th2;
        }
    }

    private static void st(Closeable closeable) {
        try {
            closeable.close();
        } catch (IOException e) {
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to close resource", e);
        }
    }

    private static void st(File file) {
        File[] listFiles;
        if (!file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return;
        }
        for (File file2 : listFiles) {
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Trying to delete old file " + file2.getPath() + " of size " + file2.length());
            if (!file2.delete()) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "Plugin-MultiDex Failed to delete old file " + file2.getPath());
            }
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static void st(String str, int i, String str2, List<st> list) {
        String str3 = str + "-" + i;
        SharedPreferences.Editor edit = st().edit();
        edit.putInt(str3 + ".dex.number", list.size());
        edit.commit();
    }

    private static SharedPreferences st() {
        return Zeus.getAppApplication().getSharedPreferences("plugin-multidex.version", 0);
    }

    private static int st(String str) {
        return st().getInt(str, 0);
    }
}
