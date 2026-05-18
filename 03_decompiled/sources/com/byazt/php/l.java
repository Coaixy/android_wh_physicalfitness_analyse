package com.byazt.php;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

@com.byazt.od.st(st = {0, 1, 1009, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public final byte[] st = new byte[2];
    public final byte[] ix = new byte[4];

    public int ix(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.st);
        return st(this.st);
    }

    public int st(RandomAccessFile randomAccessFile) throws IOException {
        randomAccessFile.readFully(this.ix);
        return ix(this.ix);
    }

    private int ix(byte[] bArr) {
        return ((((bArr[3] & 255) << 8) | (bArr[2] & 255)) << 16) | (bArr[0] & 255) | ((bArr[1] & 255) << 8);
    }

    public void st(RandomAccessFile randomAccessFile, int i) throws IOException {
        st(this.st, i);
        randomAccessFile.write(this.st);
    }

    private void ix(byte[] bArr, int i) {
        bArr[3] = (byte) (i >>> 24);
        bArr[2] = (byte) (i >>> 16);
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }

    public void st(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        st(this.st, i);
        byteArrayOutputStream.write(this.st);
    }

    public void st(OutputStream outputStream, int i) throws IOException {
        ix(this.ix, i);
        outputStream.write(this.ix);
    }

    private int st(byte[] bArr) {
        return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
    }

    private void st(byte[] bArr, int i) {
        bArr[1] = (byte) (i >>> 8);
        bArr[0] = (byte) (i & 255);
    }
}
