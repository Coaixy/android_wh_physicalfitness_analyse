package com.byazt.php;

import com.byazt.uaa.k;
import com.kuaishou.weapon.p0.t;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.ArrayList;

@com.byazt.od.st(st = {0, 1, 1009, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    private void ix(RandomAccessFile randomAccessFile, k kVar) throws IOException {
        com.byazt.uaa.st stVar = new com.byazt.uaa.st();
        ArrayList arrayList = new ArrayList();
        long ix = kVar.ix().ix();
        long st = kVar.ix().st();
        randomAccessFile.seek(ix);
        for (int i = 0; i < st; i++) {
            com.byazt.uaa.l lVar = new com.byazt.uaa.l();
            if (kVar.k().st(randomAccessFile) != 33639248) {
                throw new IOException("Expected central directory entry not found (#" + (i + 1) + ")");
            }
            randomAccessFile.skipBytes(6);
            lVar.st(kVar.k().ix(randomAccessFile));
            randomAccessFile.skipBytes(4);
            lVar.st(kVar.k().st(randomAccessFile));
            lVar.ix(kVar.k().st(randomAccessFile));
            lVar.l(kVar.k().st(randomAccessFile));
            int ix2 = kVar.k().ix(randomAccessFile);
            lVar.l(ix2);
            lVar.k(kVar.k().ix(randomAccessFile));
            int ix3 = kVar.k().ix(randomAccessFile);
            randomAccessFile.skipBytes(8);
            lVar.k(kVar.k().st(randomAccessFile));
            if (ix2 <= 0) {
                throw new IOException("Invalid entry name in file header");
            }
            byte[] bArr = new byte[ix2];
            randomAccessFile.readFully(bArr);
            lVar.st(st(bArr));
            randomAccessFile.skipBytes(lVar.v());
            if (ix3 > 0) {
                randomAccessFile.skipBytes(ix3);
            }
            long filePointer = randomAccessFile.getFilePointer();
            randomAccessFile.seek(lVar.t() + 28);
            lVar.ix(kVar.k().ix(randomAccessFile));
            randomAccessFile.seek(filePointer);
            arrayList.add(lVar);
        }
        stVar.st(arrayList);
        kVar.st(stVar);
    }

    private long k(RandomAccessFile randomAccessFile, k kVar) throws IOException {
        long length = randomAccessFile.length() - 22;
        for (long length2 = randomAccessFile.length() < 65536 ? randomAccessFile.length() : 65536L; length2 > 0 && length > 0; length2--) {
            length--;
            randomAccessFile.seek(length);
            if (kVar.k().st(randomAccessFile) == 101010256) {
                return length;
            }
        }
        throw new IOException("Zip headers not found. Probably not a zip file");
    }

    private long l(RandomAccessFile randomAccessFile, k kVar) throws IOException {
        long length = randomAccessFile.length();
        if (length < 22) {
            throw new IOException("Zip file size less than size of zip headers. Probably not a zip file.");
        }
        long j = length - 22;
        randomAccessFile.seek(j);
        return ((long) kVar.k().st(randomAccessFile)) == 101010256 ? j : k(randomAccessFile, kVar);
    }

    public k st(String str) throws IOException {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(str, t.k);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (randomAccessFile.length() < 22) {
                throw new IOException("Zip file size less than minimum expected zip file size. Probably not a zip file or a corrupted zip file");
            }
            k kVar = new k(str);
            st(randomAccessFile, kVar);
            if (kVar.ix().st() == 0) {
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                }
                return kVar;
            }
            ix(randomAccessFile, kVar);
            try {
                randomAccessFile.close();
            } catch (IOException unused2) {
            }
            return kVar;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    private void st(RandomAccessFile randomAccessFile, k kVar) throws IOException {
        randomAccessFile.seek(l(randomAccessFile, kVar) + 4);
        com.byazt.uaa.ix ixVar = new com.byazt.uaa.ix();
        randomAccessFile.skipBytes(6);
        ixVar.st(kVar.k().ix(randomAccessFile));
        randomAccessFile.skipBytes(4);
        ixVar.st(kVar.k().st(randomAccessFile));
        kVar.st(ixVar);
    }

    private String st(byte[] bArr) {
        return new String(bArr, Charset.forName("UTF-8"));
    }
}
