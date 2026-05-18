package com.byazt.t;

import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

@com.byazt.od.st(st = {0, 1, 71, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public final RandomAccessFile st;

    @com.byazt.od.st(st = {0, 1, 71, 163})
    public static class st extends Exception {
        public st(Throwable th) {
            super(th);
        }
    }

    public eb(File file, String str) throws st {
        try {
            this.st = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e) {
            throw new st(e);
        }
    }

    public void st(long j) throws st {
        try {
            this.st.seek(j);
        } catch (IOException e) {
            throw new st(e);
        }
    }

    public void st(byte[] bArr, int i, int i2) throws st {
        try {
            this.st.write(bArr, i, i2);
        } catch (IOException e) {
            throw new st(e);
        }
    }

    public void st() {
        com.byazt.s.st.st(this.st);
    }
}
