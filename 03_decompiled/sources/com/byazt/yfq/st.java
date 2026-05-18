package com.byazt.yfq;

import com.byazt.qi.lg;
import com.byazt.qi.mi;
import com.byazt.uaa.k;
import com.byazt.uaa.l;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.zip.ZipException;

@com.byazt.od.st(st = {0, 1, 2124, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final com.byazt.php.ix ix = new com.byazt.php.ix();
    public final k st;

    public st(k kVar) {
        this.st = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(boolean r24, boolean r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yfq.st.st(boolean, boolean):void");
    }

    private boolean st(l lVar, boolean z, boolean z2) {
        if (z) {
            if (lg.re() && lVar.sl().equals("classes.dex")) {
                return false;
            }
            if (lVar.sl().startsWith("classes") && lVar.sl().endsWith(".dex")) {
                return true;
            }
        }
        return z2 && lVar.sl().startsWith("lib/") && lVar.sl().endsWith(".so");
    }

    public void st(File file) throws ZipException {
        if (file.exists() && !file.delete()) {
            throw new ZipException("Could not delete temporary file");
        }
    }

    public void st(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2, long j, long j2, String str) throws IOException {
        mi.st(randomAccessFile, randomAccessFile2, j, j + j2, str);
    }

    private void st(File file, File file2) throws ZipException {
        if (!file2.renameTo(file)) {
            throw new ZipException("cannot rename modified zip file");
        }
    }
}
