package com.byazt.qm;

import android.util.Pair;
import com.alibaba.idst.nui.FileUtil;
import com.bytedance.component.sdk.annotation.RestrictTo;
import com.bytedance.component.sdk.annotation.WorkerThread;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 1106, 75})
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public final eb st;

    public mi(eb ebVar) {
        this.st = ebVar;
    }

    private File ix(String str) throws FileNotFoundException {
        File file = new File(st(), st(str, l.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(st(), st(str, l.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    @WorkerThread
    public Pair<l, InputStream> st(String str) {
        try {
            File ix = ix(str);
            if (ix == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(ix);
            l lVar = ix.getAbsolutePath().endsWith(".zip") ? l.ZIP : l.JSON;
            com.byazt.fn.eb.st("Cache hit for " + str + " at " + ix.getAbsolutePath());
            return new Pair<>(lVar, fileInputStream);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public File st(String str, InputStream inputStream, l lVar) throws IOException {
        File file = new File(st(), st(str, lVar, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        fileOutputStream.write(bArr, 0, read);
                    } else {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } finally {
            inputStream.close();
        }
    }

    public void st(String str, l lVar) {
        File file = new File(st(), st(str, lVar, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean renameTo = file.renameTo(file2);
        com.byazt.fn.eb.st("Copying temp file to real file (" + file2 + ")");
        if (renameTo) {
            return;
        }
        com.byazt.fn.eb.ix("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + FileUtil.FILE_EXTENSION_SEPARATOR);
    }

    private File st() {
        File st = this.st.st();
        if (st.isFile()) {
            st.delete();
        }
        if (!st.exists()) {
            st.mkdirs();
        }
        return st;
    }

    private static String st(String str, l lVar, boolean z) {
        StringBuilder sb = new StringBuilder("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z ? lVar.st() : lVar.l);
        return sb.toString();
    }
}
