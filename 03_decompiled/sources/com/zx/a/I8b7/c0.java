package com.zx.a.I8b7;

import android.content.Context;
import com.zx.a.I8b7.i4;
import com.zx.a.I8b7.w2;
import com.zx.module.base.ZXModule;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class c0 {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final c0 f12617a = new c0();
    }

    public ZXModule a(Context context) {
        ZXModule zXModule = null;
        try {
            x3.f12732a = context;
            w2.a.f12724a.f12723a.a("3.3.7.58976");
            StringBuilder sb = new StringBuilder();
            sb.append(context.getFilesDir().getAbsolutePath());
            String str = File.separator;
            sb.append(str);
            sb.append("zx-core-3.3.7.58976.zip");
            String sb2 = sb.toString();
            String str2 = context.getFilesDir().getAbsolutePath() + str + "zx-core-3.3.7.58976";
            File file = new File(str2);
            File file2 = new File(sb2);
            if (file2.exists()) {
                file.delete();
                a(file2, file);
                File file3 = new File(str2 + str + "classes.jar");
                ZXModule zXModule2 = (ZXModule) new a0(file3.getAbsolutePath(), str2, null).b().newInstance();
                String str3 = str2 + str + "libzx-core-d.so";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("path", str3);
                zXModule2.invoke("loadLib", jSONObject.toString());
                i4.f.f12665a.b.execute(new b0(this, file3, str3, file2, file));
                zXModule = zXModule2;
            }
        } catch (Throwable th) {
            c3.a(th);
        }
        return zXModule == null ? new u2() : zXModule;
    }

    public static void a(File file, File file2) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file)));
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    File file3 = new File(file2, nextEntry.getName().replaceFirst("^\\./", ""));
                    File parentFile = nextEntry.isDirectory() ? file3 : file3.getParentFile();
                    if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                        throw new FileNotFoundException("Failed to ensure directory: " + parentFile.getAbsolutePath());
                    }
                    if (!nextEntry.isDirectory()) {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        while (true) {
                            try {
                                int read = zipInputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, read);
                                }
                            } finally {
                            }
                        }
                        fileOutputStream.close();
                    }
                } else {
                    zipInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                zipInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
