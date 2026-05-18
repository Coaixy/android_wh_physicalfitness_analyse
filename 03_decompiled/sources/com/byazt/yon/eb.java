package com.byazt.yon;

import com.byazt.eox.re;
import com.byazt.leu.BaseException;
import com.tencent.smtt.sdk.TbsListener;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

@com.byazt.od.st(st = {0, 1, 144, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb implements Closeable {
    public FileDescriptor ix;
    public RandomAccessFile l;
    public BufferedOutputStream st;

    public eb(File file, int i) throws BaseException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            this.l = randomAccessFile;
            this.ix = randomAccessFile.getFD();
            if (i <= 0) {
                this.st = new BufferedOutputStream(new FileOutputStream(this.l.getFD()));
                return;
            }
            int i2 = 8192;
            if (i >= 8192) {
                i2 = 131072;
                if (i > 131072) {
                }
                this.st = new BufferedOutputStream(new FileOutputStream(this.l.getFD()), i);
            }
            i = i2;
            this.st = new BufferedOutputStream(new FileOutputStream(this.l.getFD()), i);
        } catch (IOException e) {
            throw new BaseException(1039, e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        re.st(this.l, this.st);
    }

    public void ix() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.st;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
    }

    public void l() throws IOException {
        FileDescriptor fileDescriptor = this.ix;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    public void st(byte[] bArr, int i, int i2) throws IOException {
        this.st.write(bArr, i, i2);
    }

    public void st() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.st;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        FileDescriptor fileDescriptor = this.ix;
        if (fileDescriptor != null) {
            fileDescriptor.sync();
        }
    }

    public void ix(long j) throws IOException {
        this.l.setLength(j);
    }

    public void st(long j) throws IOException {
        this.l.seek(j);
    }
}
