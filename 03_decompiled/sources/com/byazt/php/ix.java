package com.byazt.php;

import com.byazt.uaa.k;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 1009, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public void st(k kVar, RandomAccessFile randomAccessFile) throws IOException {
        if (kVar == null || randomAccessFile == null) {
            throw new IOException("input parameters is null, cannot finalize zip file");
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                long filePointer = randomAccessFile.getFilePointer();
                st(kVar, byteArrayOutputStream2);
                st(kVar, byteArrayOutputStream2.size(), (int) filePointer, byteArrayOutputStream2);
                randomAccessFile.write(byteArrayOutputStream2.toByteArray());
                byteArrayOutputStream2.close();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void st(k kVar, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (kVar.st() == null || kVar.st().st() == null || kVar.st().st().size() <= 0) {
            return;
        }
        Iterator<com.byazt.uaa.l> it = kVar.st().st().iterator();
        while (it.hasNext()) {
            st(it.next(), byteArrayOutputStream, kVar.k());
        }
    }

    private void st(com.byazt.uaa.l lVar, ByteArrayOutputStream byteArrayOutputStream, l lVar2) throws IOException {
        if (lVar != null) {
            byte[] bArr = {0, 0};
            lVar2.st((OutputStream) byteArrayOutputStream, 33639248);
            lVar2.st(byteArrayOutputStream, 0);
            lVar2.st(byteArrayOutputStream, 0);
            lVar2.st(byteArrayOutputStream, 0);
            lVar2.st(byteArrayOutputStream, lVar.st());
            lVar2.st(byteArrayOutputStream, 2081);
            lVar2.st(byteArrayOutputStream, 545);
            lVar2.st((OutputStream) byteArrayOutputStream, (int) lVar.mi());
            lVar2.st((OutputStream) byteArrayOutputStream, (int) lVar.dm());
            lVar2.st((OutputStream) byteArrayOutputStream, (int) lVar.lg());
            byte[] bArr2 = new byte[0];
            if (lVar.sl() != null && lVar.sl().trim().length() > 0) {
                bArr2 = st(lVar.sl());
            }
            lVar2.st(byteArrayOutputStream, bArr2.length);
            int v = lVar.v();
            lVar2.st(byteArrayOutputStream, v);
            lVar2.st(byteArrayOutputStream, 0);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            byteArrayOutputStream.write(bArr);
            lVar2.st((OutputStream) byteArrayOutputStream, (int) lVar.t());
            if (bArr2.length > 0) {
                byteArrayOutputStream.write(bArr2);
            }
            if (v > 0) {
                byteArrayOutputStream.write(new byte[v]);
                return;
            }
            return;
        }
        throw new IOException("input parameters is null, cannot write local file header");
    }

    private void st(k kVar, int i, int i2, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        kVar.k().st((OutputStream) byteArrayOutputStream, 101010256);
        kVar.k().st(byteArrayOutputStream, 0);
        kVar.k().st(byteArrayOutputStream, 0);
        int size = kVar.st().st().size();
        kVar.k().st(byteArrayOutputStream, size);
        kVar.k().st(byteArrayOutputStream, size);
        kVar.k().st((OutputStream) byteArrayOutputStream, i);
        kVar.k().st((OutputStream) byteArrayOutputStream, i2);
        kVar.k().st(byteArrayOutputStream, 0);
    }

    private byte[] st(String str) {
        return str.getBytes(Charset.forName("UTF-8"));
    }
}
