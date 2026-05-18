package com.kwad.sdk.utils.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.common.primitives.SignedBytes;
import com.kwad.sdk.utils.a.a;
import io.flutter.embedding.android.KeyboardMap;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static final int PAGE_SIZE;
    private static final int[] bqO = {0, 1, 4, 4, 8, 8};
    private static final byte[] bqP = new byte[0];
    private static final int bqQ;
    private static final int bqR;
    private static final int bqS;
    private final String aoI;
    private final Map<String, b> bqT;
    private FileChannel bqV;
    private FileChannel bqW;
    private RandomAccessFile bqX;
    private RandomAccessFile bqY;
    private MappedByteBuffer bqZ;
    private MappedByteBuffer bra;
    private com.kwad.sdk.utils.a.b brb;
    private int brc;
    private long brd;
    private int brg;
    private int brh;
    private int bri;
    private boolean brj;
    private String brk;
    private int brl;
    private int brn;
    private final String name;
    private final d bqU = com.kwad.sdk.utils.a.d.bry;
    private final Map<String, a.b> bre = new HashMap();
    private boolean brf = false;
    private final ArrayList<e> brm = new ArrayList<>();
    private boolean bro = true;
    private final Executor brp = new f();

    public static class a {
        static int brr = 11;
        static final C0814c brs = new C0814c(11);
        private final String aoI;
        private int brn = 0;
        private b[] brt;
        private final String name;

        public a(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            if (!str.endsWith("/")) {
                str = str + JsonPointer.SEPARATOR;
            }
            this.aoI = str;
            this.name = str2;
        }

        public final c Xt() {
            String str = this.aoI + this.name;
            c iy = C0814c.iy(str);
            if (iy == null) {
                synchronized (a.class) {
                    try {
                        iy = C0814c.iy(str);
                        if (iy == null) {
                            iy = new c(this.aoI, this.name, this.brt, this.brn);
                            C0814c.b(str, iy);
                        }
                    } finally {
                    }
                }
            }
            Integer num = C0814c.brx.get(str);
            if (num != null) {
                C0814c.brx.put(str, Integer.valueOf(num.intValue() + 1));
            } else {
                C0814c.brx.put(str, 1);
            }
            return iy;
        }
    }

    public interface b<T> {
        String Xu();

        T f(byte[] bArr, int i, int i2);

        byte[] u(T t);
    }

    /* renamed from: com.kwad.sdk.utils.a.c$c, reason: collision with other inner class name */
    public static class C0814c {
        private static Map<String, c> bru;
        private static List<String> brv;
        private static int brw;
        public static Map<String, Integer> brx;

        public C0814c(int i) {
            int size = getSize(i);
            bru = new ConcurrentHashMap(size);
            brx = new HashMap(size);
            brv = new CopyOnWriteArrayList();
            brw = i;
        }

        public static void b(String str, c cVar) {
            if (bru == null) {
                bru = new ConcurrentHashMap(getSize(brw));
            }
            if (brv == null) {
                brv = new CopyOnWriteArrayList();
            }
            if (bru.containsKey(str)) {
                brv.remove(str);
                brv.add(str);
            } else {
                brv.add(str);
            }
            bru.put(str, cVar);
            if (bru.size() > brw) {
                Integer num = brx.get(brv.get(0));
                if (num != null && num.intValue() != 2) {
                    gg(brw + 1);
                    return;
                }
                c cVar2 = bru.get(brv.get(0));
                if (cVar2 != null) {
                    cVar2.release();
                }
                bru.remove(brv.get(0));
                brv.remove(0);
            }
        }

        private static int getSize(int i) {
            return (int) ((i / 0.75f) + 1.0f);
        }

        private static void gg(int i) {
            com.kwad.sdk.utils.a.d.bry.i("Ks_UnionKv", "reSize:" + i);
            brw = i;
        }

        public static c iy(String str) {
            if (bru == null) {
                bru = new ConcurrentHashMap(getSize(brw));
            }
            if (brv == null) {
                brv = new CopyOnWriteArrayList();
            }
            c cVar = bru.get(str);
            if (cVar == null) {
                return null;
            }
            brv.remove(str);
            brv.add(str);
            return cVar;
        }

        public static void remove(String str) {
            List<String> list = brv;
            if (list != null) {
                list.remove(str);
            }
            Map<String, c> map = bru;
            if (map != null) {
                map.remove(str);
            }
        }
    }

    public interface d {
        void a(String str, Exception exc);

        void e(String str, Throwable th);

        void i(String str, String str2);
    }

    public static class e implements Comparable<e> {
        int end;
        int start;

        public e(int i, int i2) {
            this.start = i;
            this.end = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.start - eVar.start;
        }
    }

    static {
        int Xw = h.Xw();
        PAGE_SIZE = Xw;
        bqQ = Xw - 192;
        int max = Math.max(Xw << 1, 16384);
        bqR = max;
        bqS = max << 1;
    }

    public c(String str, String str2, b[] bVarArr, int i) {
        this.aoI = str;
        this.name = str2;
        this.brn = i;
        HashMap hashMap = new HashMap();
        g gVar = g.brF;
        hashMap.put(gVar.Xu(), gVar);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                String Xu = bVar.Xu();
                if (hashMap.containsKey(Xu)) {
                    ix("duplicate encoder tag:" + Xu);
                } else {
                    hashMap.put(Xu, bVar);
                }
            }
        }
        this.bqT = hashMap;
        synchronized (this.bre) {
            com.kwad.sdk.utils.a.d.getExecutor().execute(new Runnable() { // from class: com.kwad.sdk.utils.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.Xb();
                }
            });
            while (!this.brf) {
                try {
                    this.bre.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    private int M(int i, int i2) {
        if (i2 > 536870912) {
            IllegalStateException illegalStateException = new IllegalStateException("data size out of limit");
            if (com.kwad.library.a.a.oF.booleanValue()) {
                throw illegalStateException;
            }
            z(illegalStateException);
        }
        int i3 = PAGE_SIZE;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            int i4 = bqR;
            i = i <= i4 ? i << 1 : i + i4;
        }
        return i;
    }

    private void N(int i, int i2) {
        this.brl += i2 - i;
        ArrayList<e> arrayList = this.brm;
        if (arrayList != null) {
            arrayList.add(new e(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Xb() {
        try {
            synchronized (this.bre) {
                this.brf = true;
                this.bre.notify();
            }
            long nanoTime = System.nanoTime();
            if (!Xe() && this.brn == 0) {
                Xc();
            }
            if (this.brb == null) {
                this.brb = new com.kwad.sdk.utils.a.b(PAGE_SIZE);
            }
            if (this.bqU != null) {
                info("loading finish, data len:" + this.brc + ", get keys:" + this.bre.size() + ", use time:" + ((System.nanoTime() - nanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void Xc() {
        c cVar = this;
        File file = new File(cVar.aoI, cVar.name + ".kva");
        File file2 = new File(cVar.aoI, cVar.name + ".kvb");
        try {
            if (h.ag(file) && h.ag(file2)) {
                cVar.bqX = new RandomAccessFile(file, "rw");
                cVar.bqY = new RandomAccessFile(file2, "rw");
                long length = cVar.bqX.length();
                long length2 = cVar.bqY.length();
                cVar.bqV = cVar.bqX.getChannel();
                cVar.bqW = cVar.bqY.getChannel();
                try {
                    FileChannel fileChannel = cVar.bqV;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : PAGE_SIZE);
                    cVar.bqZ = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = cVar.bqW.map(mapMode, 0L, length2 > 0 ? length2 : PAGE_SIZE);
                    cVar.bra = map2;
                    map2.order(byteOrder);
                    cVar.brb = new com.kwad.sdk.utils.a.b(cVar.bqZ.capacity());
                    if (length == 0 && length2 == 0) {
                        cVar.brc = 12;
                        return;
                    }
                    int i = cVar.bqZ.getInt();
                    long j = cVar.bqZ.getLong();
                    int i2 = cVar.bra.getInt();
                    long j2 = cVar.bra.getLong();
                    if (i >= 0) {
                        if (i <= length - 12) {
                            cVar = this;
                            cVar.brc = i + 12;
                            cVar.bqZ.rewind();
                            cVar.bqZ.get(cVar.brb.bqN, 0, cVar.brc);
                            if (j == cVar.brb.L(12, i) && Xf() == 0) {
                                cVar.brd = j;
                                if (length == length2 && Xd()) {
                                    return;
                                }
                                cVar.g(new Exception("B file error"));
                                cVar.a(cVar.bqZ, cVar.bra, cVar.brc);
                                return;
                            }
                        } else {
                            cVar = this;
                        }
                    }
                    if (i2 >= 0 && i2 <= length2 - 12) {
                        cVar.bre.clear();
                        Xs();
                        cVar.brc = i2 + 12;
                        if (cVar.brb.bqN.length != cVar.bra.capacity()) {
                            cVar.brb = new com.kwad.sdk.utils.a.b(cVar.bra.capacity());
                        }
                        cVar.bra.rewind();
                        cVar.bra.get(cVar.brb.bqN, 0, cVar.brc);
                        if (j2 == cVar.brb.L(12, i2) && Xf() == 0) {
                            cVar.g(new Exception("A file error"));
                            cVar.a(cVar.bra, cVar.bqZ, cVar.brc);
                            cVar.brd = j2;
                            return;
                        }
                    }
                    cVar.ix("both files error");
                    Xl();
                    return;
                } catch (IOException e2) {
                    cVar.z(e2);
                    Xk();
                    cVar.j(file, file2);
                    return;
                }
            }
            cVar.z(new Exception("open file failed"));
            Xk();
        } catch (Throwable th) {
            cVar.z(th);
            Xm();
            Xk();
        }
    }

    private boolean Xd() {
        com.kwad.sdk.utils.a.b bVar = new com.kwad.sdk.utils.a.b(this.brc);
        MappedByteBuffer mappedByteBuffer = this.bra;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.rewind();
            this.bra.get(bVar.bqN, 0, this.brc);
        }
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        if (bVar2 == null) {
            return true;
        }
        byte[] bArr = bVar2.bqN;
        byte[] bArr2 = bVar.bqN;
        for (int i = 0; i < this.brc; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean Xe() {
        File file = new File(this.aoI, this.name + ".kvc");
        File file2 = new File(this.aoI, this.name + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!af(file)) {
                    Xm();
                    Xj();
                    return false;
                }
                if (this.brn != 0) {
                    return false;
                }
                if (!a(this.brb)) {
                    this.brn = 1;
                    return false;
                }
                info("recover from c file");
                try {
                    Xj();
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    z(e);
                    return z;
                }
            }
            if (this.brn == 0) {
                return false;
            }
            File file3 = new File(this.aoI, this.name + ".kva");
            File file4 = new File(this.aoI, this.name + ".kvb");
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            j(file3, file4);
            return false;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0175, code lost:
    
        throw new java.lang.Exception("parse dara failed");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int Xf() {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwad.sdk.utils.a.c.Xf():int");
    }

    private void Xg() {
        if (this.brn == 0 || !this.bro) {
            return;
        }
        Xh();
    }

    private boolean Xh() {
        int i = this.brn;
        if (i == 1) {
            Executor executor = this.brp;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: com.kwad.sdk.utils.a.c.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.Xi();
                    }
                });
            }
        } else if (i == 2) {
            return Xi();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean Xi() {
        try {
            try {
                File file = new File(this.aoI, this.name + ".tmp");
                if (h.ag(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.brc);
                    randomAccessFile.write(this.brb.bqN, 0, this.brc);
                    randomAccessFile.close();
                    File file2 = new File(this.aoI, this.name + ".kvc");
                    if (file2.exists()) {
                        if (file2.delete()) {
                        }
                    }
                    if (file.renameTo(file2)) {
                        return true;
                    }
                    g(new Exception("rename failed"));
                }
            } catch (Exception e2) {
                z(e2);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void Xj() {
        try {
            h.h(new File(this.aoI, this.name + ".kvc"));
            h.h(new File(this.aoI, this.name + ".tmp"));
        } catch (Exception e2) {
            z(e2);
        }
    }

    private void Xk() {
        this.brn = 1;
        h.closeQuietly(this.bqV);
        h.closeQuietly(this.bqW);
        this.bqV = null;
        this.bqW = null;
        this.bqZ = null;
        this.bra = null;
    }

    private void Xl() {
        if (this.brn == 0) {
            try {
                a(this.bqZ);
                a(this.bra);
            } catch (Throwable unused) {
                Xk();
            }
        }
        Xm();
        h.h(new File(this.aoI + this.name));
    }

    private void Xm() {
        this.brc = 12;
        this.brd = 0L;
        Xs();
        this.bre.clear();
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar == null || bVar.bqN.length != PAGE_SIZE) {
            this.brb = new com.kwad.sdk.utils.a.b(PAGE_SIZE);
        } else {
            bVar.J(0, 0);
            this.brb.h(4, 0L);
        }
    }

    private void Xn() {
        com.kwad.sdk.utils.a.b bVar;
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        if (bVar2 != null) {
            this.brd ^= bVar2.L(this.brg, this.brh);
        }
        if (this.brn == 0) {
            MappedByteBuffer mappedByteBuffer = this.bqZ;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putInt(0, -1);
                b(this.bqZ);
                this.bqZ.putInt(0, this.brc - 12);
            }
            MappedByteBuffer mappedByteBuffer2 = this.bra;
            if (mappedByteBuffer2 != null) {
                b(mappedByteBuffer2);
            }
        } else {
            if (this.brj && (bVar = this.brb) != null) {
                bVar.J(0, this.brc - 12);
            }
            com.kwad.sdk.utils.a.b bVar3 = this.brb;
            if (bVar3 != null) {
                bVar3.h(4, this.brd);
            }
        }
        this.brj = false;
        this.bri = 0;
        this.brh = 0;
    }

    private int Xo() {
        int i = this.brc;
        if (i <= 16384) {
            return 4096;
        }
        return i <= 65536 ? 8192 : 16384;
    }

    private void Xp() {
        gd(this.brh);
        int i = this.brc;
        this.brg = i;
        this.brc = this.brh + i;
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar != null) {
            bVar.position = i;
        }
        this.brj = true;
    }

    private void Xq() {
        if (this.brl < (Xo() << 1)) {
            if (this.brm.size() < (this.brc < 16384 ? 80 : 160)) {
                return;
            }
        }
        ge(0);
    }

    private void Xr() {
        ArrayList<e> arrayList = this.brm;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size() - 1;
        e eVar = this.brm.get(size);
        while (size > 0) {
            int i = size - 1;
            e eVar2 = this.brm.get(i);
            if (eVar.start == eVar2.end) {
                eVar2.end = eVar.end;
                this.brm.remove(size);
            }
            eVar = eVar2;
            size = i;
        }
    }

    private void Xs() {
        this.brl = 0;
        ArrayList<e> arrayList = this.brm;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    private boolean af(File file) {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i = (int) length;
            int M = M(PAGE_SIZE, i);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar == null || bVar.bqN.length != M) {
                bVar = new com.kwad.sdk.utils.a.b(new byte[M]);
                this.brb = bVar;
            } else {
                bVar.position = 0;
            }
            h.a(file, bVar.bqN, i);
            int i2 = bVar.getInt();
            long j = bVar.getLong();
            this.brc = i2 + 12;
            if (i2 >= 0 && i2 <= i - 12 && j == bVar.L(12, i2) && Xf() == 0) {
                this.brd = j;
                return true;
            }
        }
        return false;
    }

    private static void f(int i, boolean z) {
        if (z) {
            if (i != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i < 0 || i >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private static long g(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    private static void gc(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    private void gd(int i) {
        if (this.brb == null) {
            this.brb = new com.kwad.sdk.utils.a.b(PAGE_SIZE);
        }
        int length = this.brb.bqN.length;
        int i2 = this.brc + i;
        if (i2 >= length) {
            int i3 = this.brl;
            if (i3 > i && i3 > Xo()) {
                ge(i);
                return;
            }
            int M = M(length, i2);
            byte[] bArr = new byte[M];
            System.arraycopy(this.brb.bqN, 0, bArr, 0, this.brc);
            this.brb.bqN = bArr;
            if (this.brn == 0) {
                try {
                    FileChannel fileChannel = this.bqV;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = M;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.bqZ = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bqW.map(mapMode, 0L, j);
                    this.bra = map2;
                    map2.order(byteOrder);
                } catch (Throwable th) {
                    z(new Exception("map failed", th));
                    this.brb.J(0, this.brc - 12);
                    this.brb.h(4, this.brd);
                    Xk();
                }
            }
        }
    }

    private void ge(int i) {
        int i2;
        ArrayList<e> arrayList = this.brm;
        if (arrayList == null || this.brb == null) {
            return;
        }
        Collections.sort(arrayList);
        Xr();
        e eVar = this.brm.get(0);
        int i3 = eVar.start;
        int i4 = this.brc;
        int i5 = i4 - this.brl;
        int i6 = i5 - 12;
        int i7 = i5 - i3;
        int i8 = i4 - i3;
        boolean z = i6 < i8 + i7;
        if (!z) {
            this.brd ^= this.brb.L(i3, i8);
        }
        int size = this.brm.size();
        int i9 = size - 1;
        int i10 = this.brc - this.brm.get(i9).end;
        int[] iArr = new int[(i10 > 0 ? size : i9) << 1];
        int i11 = eVar.start;
        int i12 = eVar.end;
        for (int i13 = 1; i13 < size; i13++) {
            e eVar2 = this.brm.get(i13);
            int i14 = eVar2.start - i12;
            byte[] bArr = this.brb.bqN;
            System.arraycopy(bArr, i12, bArr, i11, i14);
            int i15 = (i13 - 1) << 1;
            iArr[i15] = i12;
            iArr[i15 + 1] = i12 - i11;
            i11 += i14;
            i12 = eVar2.end;
        }
        if (i10 > 0) {
            byte[] bArr2 = this.brb.bqN;
            System.arraycopy(bArr2, i12, bArr2, i11, i10);
            int i16 = i9 << 1;
            iArr[i16] = i12;
            iArr[i16 + 1] = i12 - i11;
        }
        Xs();
        if (z) {
            this.brd = this.brb.L(12, i6);
        } else {
            this.brd ^= this.brb.L(i3, i7);
        }
        this.brc = i5;
        if (this.brn == 0) {
            MappedByteBuffer mappedByteBuffer = this.bqZ;
            if (mappedByteBuffer != null) {
                i2 = 0;
                mappedByteBuffer.putInt(0, -1);
                this.bqZ.putLong(4, this.brd);
                this.bqZ.position(i3);
                this.bqZ.put(this.brb.bqN, i3, i7);
                this.bqZ.putInt(0, i6);
            } else {
                i2 = 0;
            }
            MappedByteBuffer mappedByteBuffer2 = this.bra;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putInt(i2, i6);
                this.bra.putLong(4, this.brd);
                this.bra.position(i3);
                this.bra.put(this.brb.bqN, i3, i7);
            }
        } else {
            this.brb.J(0, i6);
            this.brb.h(4, this.brd);
        }
        a(i3, iArr);
        int i17 = i5 + i;
        if (this.brb.bqN.length - i17 > bqS) {
            gf(i17);
        }
        info("gc finish");
    }

    private void gf(int i) {
        int i2 = PAGE_SIZE;
        int M = M(i2, i + i2);
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar != null) {
            byte[] bArr = bVar.bqN;
            if (M >= bArr.length) {
                return;
            }
            byte[] bArr2 = new byte[M];
            System.arraycopy(bArr, 0, bArr2, 0, this.brc);
            this.brb.bqN = bArr2;
        }
        if (this.brn == 0) {
            try {
                long j = M;
                this.bqV.truncate(j);
                FileChannel fileChannel = this.bqV;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.bqZ = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.bqW.truncate(j);
                MappedByteBuffer map2 = this.bqW.map(mapMode, 0L, j);
                this.bra = map2;
                map2.order(byteOrder);
            } catch (Throwable th) {
                z(new Exception("map failed", th));
                Xk();
            }
        }
        info("truncate finish");
    }

    private void info(String str) {
        d dVar = this.bqU;
        if (dVar != null) {
            dVar.i(this.name, str);
        }
    }

    private static void iw(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    private void ix(String str) {
        d dVar = this.bqU;
        if (dVar != null) {
            dVar.e(this.name, new Exception(str));
        }
    }

    private void j(File file, File file2) {
        try {
            if (af(file)) {
                return;
            }
        } catch (IOException e2) {
            g(e2);
        }
        Xm();
        try {
            if (af(file2)) {
                return;
            }
        } catch (Exception e3) {
            g(e3);
        }
        Xm();
    }

    private synchronized void putDouble(String str, double d2) {
        try {
            iw(str);
            a.d dVar = (a.d) this.bre.get(str);
            if (dVar != null) {
                if (dVar.value != d2) {
                    long doubleToRawLongBits = Double.doubleToRawLongBits(d2);
                    long doubleToRawLongBits2 = Double.doubleToRawLongBits(dVar.value) ^ doubleToRawLongBits;
                    dVar.value = d2;
                    b(doubleToRawLongBits, doubleToRawLongBits2, dVar.offset);
                    Xg();
                }
                return;
            }
            a(str, (byte) 5);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                int i = bVar.position;
                bVar.bd(Double.doubleToRawLongBits(d2));
                Xn();
                Map<String, a.b> map = this.bre;
                if (map != null) {
                    map.put(str, new a.d(i, d2));
                }
            }
            Xg();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void putFloat(String str, float f) {
        try {
            iw(str);
            a.e eVar = (a.e) this.bre.get(str);
            if (eVar != null) {
                if (eVar.value != f) {
                    int floatToRawIntBits = Float.floatToRawIntBits(f);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(eVar.value) ^ floatToRawIntBits) & KeyboardMap.kValueMask;
                    eVar.value = f;
                    b(floatToRawIntBits, floatToRawIntBits2, eVar.offset);
                    Xg();
                }
                return;
            }
            a(str, (byte) 3);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                int i = bVar.position;
                bVar.fV(Float.floatToRawIntBits(f));
                Xn();
                Map<String, a.b> map = this.bre;
                if (map != null) {
                    map.put(str, new a.e(i, f));
                }
            }
            Xg();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void putStringSet(String str, Set<String> set) {
        if (set == null) {
            remove(str);
        } else {
            a(str, (String) set, (b<String>) g.brF);
        }
    }

    private void u(String str, int i) {
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar == null) {
            return;
        }
        bVar.e((byte) i);
        if (i != str.length()) {
            this.brb.is(str);
            return;
        }
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        a(str, 0, i, bVar2.bqN, bVar2.position);
        this.brb.position += i;
    }

    private void updateBytes(int i, byte[] bArr) {
        int length = bArr.length;
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar != null) {
            this.brd ^= bVar.L(i, length);
            com.kwad.sdk.utils.a.b bVar2 = this.brb;
            bVar2.position = i;
            bVar2.p(bArr);
            this.brd ^= this.brb.L(i, length);
        }
        if (this.brn != 0) {
            com.kwad.sdk.utils.a.b bVar3 = this.brb;
            if (bVar3 != null) {
                bVar3.h(4, this.brd);
                return;
            }
            return;
        }
        MappedByteBuffer mappedByteBuffer = this.bqZ;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.putInt(0, -1);
            this.bqZ.putLong(4, this.brd);
            this.bqZ.position(i);
            this.bqZ.put(bArr);
            this.bqZ.putInt(0, this.brc - 12);
        }
        MappedByteBuffer mappedByteBuffer2 = this.bra;
        if (mappedByteBuffer2 != null) {
            mappedByteBuffer2.putLong(4, this.brd);
            this.bra.position(i);
            this.bra.put(bArr);
        }
    }

    private void v(String str, int i) {
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar == null) {
            return;
        }
        bVar.a((short) i);
        if (i != str.length()) {
            this.brb.is(str);
        } else {
            com.kwad.sdk.utils.a.b bVar2 = this.brb;
            a(str, 0, i, bVar2.bqN, bVar2.position);
        }
    }

    private void z(Throwable th) {
        d dVar = this.bqU;
        if (dVar != null) {
            dVar.e(this.name, th);
        }
    }

    public final synchronized boolean contains(String str) {
        return this.bre.containsKey(str);
    }

    public final synchronized Map<String, Object> getAll() {
        Object valueOf;
        int size = this.bre.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, a.b> entry : this.bre.entrySet()) {
            String key = entry.getKey();
            a.b value = entry.getValue();
            switch (value.WZ()) {
                case 1:
                    valueOf = Boolean.valueOf(((a.c) value).value);
                    break;
                case 2:
                    valueOf = Integer.valueOf(((a.f) value).value);
                    break;
                case 3:
                    valueOf = Float.valueOf(((a.e) value).value);
                    break;
                case 4:
                    valueOf = Long.valueOf(((a.g) value).value);
                    break;
                case 5:
                    valueOf = Double.valueOf(((a.d) value).value);
                    break;
                case 6:
                    a.i iVar = (a.i) value;
                    if (iVar.bqL) {
                        valueOf = a(iVar);
                        break;
                    } else {
                        valueOf = iVar.value;
                        break;
                    }
                case 7:
                    a.C0813a c0813a = (a.C0813a) value;
                    if (c0813a.bqL) {
                        valueOf = a(c0813a);
                        break;
                    } else {
                        valueOf = c0813a.value;
                        break;
                    }
                case 8:
                    a.h hVar = (a.h) value;
                    if (hVar.bqL) {
                        valueOf = a(hVar);
                        break;
                    } else {
                        valueOf = ((a.h) value).value;
                        break;
                    }
                default:
                    valueOf = null;
                    break;
            }
            hashMap.put(key, valueOf);
        }
        return hashMap;
    }

    public final synchronized boolean getBoolean(String str, boolean z) {
        a.c cVar = (a.c) this.bre.get(str);
        if (cVar == null) {
            return z;
        }
        return cVar.value;
    }

    public final synchronized int getInt(String str, int i) {
        a.f fVar = (a.f) this.bre.get(str);
        if (fVar == null) {
            return i;
        }
        return fVar.value;
    }

    public final synchronized long getLong(String str, long j) {
        a.g gVar = (a.g) this.bre.get(str);
        if (gVar == null) {
            return j;
        }
        return gVar.value;
    }

    public final synchronized String getString(String str, String str2) {
        a.i iVar = (a.i) this.bre.get(str);
        if (iVar == null) {
            return str2;
        }
        if (iVar.bqL) {
            return a(iVar);
        }
        return (String) iVar.value;
    }

    public final void putAll(Map<String, Object> map) {
        a(map, (Map<Class, b>) null);
    }

    public final synchronized void putBoolean(String str, boolean z) {
        try {
            iw(str);
            a.c cVar = (a.c) this.bre.get(str);
            if (cVar != null) {
                if (cVar.value != z) {
                    cVar.value = z;
                    a(z ? (byte) 1 : (byte) 0, cVar.offset);
                    Xg();
                }
                return;
            }
            a(str, (byte) 1);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                int i = bVar.position;
                bVar.e(z ? (byte) 1 : (byte) 0);
                Xn();
                Map<String, a.b> map = this.bre;
                if (map != null) {
                    map.put(str, new a.c(i, z));
                }
            }
            Xg();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putInt(String str, int i) {
        try {
            iw(str);
            a.f fVar = (a.f) this.bre.get(str);
            if (fVar != null) {
                if (fVar.value != i) {
                    long j = (r6 ^ i) & KeyboardMap.kValueMask;
                    fVar.value = i;
                    b(i, j, fVar.offset);
                    Xg();
                }
                return;
            }
            a(str, (byte) 2);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                int i2 = bVar.position;
                bVar.fV(i);
                Xn();
                Map<String, a.b> map = this.bre;
                if (map != null) {
                    map.put(str, new a.f(i2, i));
                }
            }
            Xg();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putLong(String str, long j) {
        try {
            iw(str);
            a.g gVar = (a.g) this.bre.get(str);
            if (gVar != null) {
                long j2 = gVar.value;
                if (j2 != j) {
                    gVar.value = j;
                    b(j, j ^ j2, gVar.offset);
                    Xg();
                }
                return;
            }
            a(str, (byte) 4);
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                int i = bVar.position;
                bVar.bd(j);
                Xn();
                Map<String, a.b> map = this.bre;
                if (map != null) {
                    map.put(str, new a.g(i, j));
                }
            }
            Xg();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putString(String str, String str2) {
        byte[] iv;
        byte[] bArr;
        byte[] bArr2;
        iw(str);
        if (str2 == null) {
            remove(str);
            return;
        }
        a.i iVar = (a.i) this.bre.get(str);
        if (str2.length() * 3 < 2048) {
            a(str, str2, iVar);
            return;
        }
        if (!str2.isEmpty()) {
            if (iVar == null && str2.length() < 2048) {
                int it = com.kwad.sdk.utils.a.b.it(str2);
                bArr = new byte[it];
                if (it == str2.length()) {
                    a(str2, 0, it, bArr, 0);
                    bArr2 = bArr;
                } else {
                    iv = com.kwad.sdk.utils.a.b.iv(str2);
                }
            } else if (iVar == null || iVar.bqL) {
                iv = com.kwad.sdk.utils.a.b.iv(str2);
            } else {
                int it2 = com.kwad.sdk.utils.a.b.it(str2);
                bArr = new byte[it2];
                if (it2 == str2.length()) {
                    a(str2, 0, it2, bArr, 0);
                    bArr2 = bArr;
                } else {
                    iv = com.kwad.sdk.utils.a.b.iv(str2);
                }
            }
            a(str, str2, bArr2, iVar, (byte) 6);
        }
        iv = bqP;
        bArr2 = iv;
        a(str, str2, bArr2, iVar, (byte) 6);
    }

    public final void release() {
        h.closeQuietly(this.bqX);
        h.closeQuietly(this.bqY);
        h.closeQuietly(this.bqV);
        h.closeQuietly(this.bqW);
        this.bqV = null;
        this.bqW = null;
        this.bqZ = null;
        this.bra = null;
        String str = this.aoI + this.name;
        C0814c c0814c = a.brs;
        C0814c.remove(str);
    }

    public final synchronized void remove(String str) {
        try {
            a.b bVar = this.bre.get(str);
            if (bVar != null) {
                this.bre.remove(str);
                byte WZ = bVar.WZ();
                String str2 = null;
                if (WZ <= 5) {
                    int it = com.kwad.sdk.utils.a.b.it(str);
                    int i = bVar.offset;
                    a(WZ, i - (it + 2), i + bqO[WZ]);
                } else {
                    a.j jVar = (a.j) bVar;
                    a(WZ, jVar.start, jVar.offset + jVar.bqK);
                    if (jVar.bqL) {
                        str2 = (String) jVar.value;
                    }
                }
                byte b2 = (byte) (WZ | Byte.MIN_VALUE);
                if (this.brn == 0) {
                    MappedByteBuffer mappedByteBuffer = this.bqZ;
                    if (mappedByteBuffer != null) {
                        mappedByteBuffer.putLong(4, this.brd);
                        this.bqZ.put(this.bri, b2);
                    }
                    MappedByteBuffer mappedByteBuffer2 = this.bra;
                    if (mappedByteBuffer2 != null) {
                        mappedByteBuffer2.putLong(4, this.brd);
                        this.bra.put(this.bri, b2);
                    }
                } else {
                    com.kwad.sdk.utils.a.b bVar2 = this.brb;
                    if (bVar2 != null) {
                        bVar2.h(4, this.brd);
                    }
                }
                this.bri = 0;
                if (str2 != null) {
                    h.h(new File(this.aoI + this.name, str2));
                }
                Xq();
                Xg();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String toString() {
        return "FastKV: path:" + this.aoI + " name:" + this.name;
    }

    private boolean a(com.kwad.sdk.utils.a.b bVar) {
        int length = bVar.bqN.length;
        File file = new File(this.aoI, this.name + ".kva");
        File file2 = new File(this.aoI, this.name + ".kvb");
        try {
            if (!h.ag(file) || !h.ag(file2)) {
                throw new Exception("open file failed");
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j = length;
            randomAccessFile.setLength(j);
            randomAccessFile2.setLength(j);
            this.bqV = randomAccessFile.getChannel();
            this.bqW = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.bqV;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
            this.bqZ = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.bqW.map(mapMode, 0L, j);
            this.bra = map2;
            map2.order(byteOrder);
            this.bqZ.put(bVar.bqN, 0, this.brc);
            this.bra.put(bVar.bqN, 0, this.brc);
            return true;
        } catch (Exception e2) {
            z(e2);
            return false;
        }
    }

    private synchronized void b(String str, byte[] bArr) {
        iw(str);
        if (bArr == null) {
            remove(str);
        } else {
            a(str, bArr, bArr, (a.C0813a) this.bre.get(str), (byte) 7);
        }
    }

    private void g(Exception exc) {
        d dVar = this.bqU;
        if (dVar != null) {
            dVar.a(this.name, exc);
        }
    }

    private void b(MappedByteBuffer mappedByteBuffer) {
        if (mappedByteBuffer == null) {
            return;
        }
        if (this.brj && mappedByteBuffer != this.bqZ) {
            mappedByteBuffer.putInt(0, this.brc - 12);
        }
        mappedByteBuffer.putLong(4, this.brd);
        int i = this.bri;
        if (i != 0) {
            mappedByteBuffer.put(i, this.brb.bqN[i]);
        }
        if (this.brh != 0) {
            mappedByteBuffer.position(this.brg);
            mappedByteBuffer.put(this.brb.bqN, this.brg, this.brh);
        }
    }

    private void b(int i, long j, int i2) {
        long g = g(j, i2) ^ this.brd;
        this.brd = g;
        if (this.brn == 0) {
            MappedByteBuffer mappedByteBuffer = this.bqZ;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, g);
                this.bqZ.putInt(i2, i);
            }
            MappedByteBuffer mappedByteBuffer2 = this.bra;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.brd);
                this.bra.putInt(i2, i);
            }
        } else {
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                bVar.h(4, g);
            }
        }
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        if (bVar2 != null) {
            bVar2.J(i2, i);
        }
    }

    private void a(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.bra ? this.bqW : this.bqV).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bra) {
                    this.bra = map;
                } else {
                    this.bqZ = map;
                }
                mappedByteBuffer2 = map;
            } catch (Exception e2) {
                z(e2);
                Xk();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void b(long j, long j2, int i) {
        long g = g(j2, i) ^ this.brd;
        this.brd = g;
        if (this.brn == 0) {
            MappedByteBuffer mappedByteBuffer = this.bqZ;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, g);
                this.bqZ.putLong(i, j);
            }
            MappedByteBuffer mappedByteBuffer2 = this.bra;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.brd);
                this.bra.putLong(i, j);
            }
        } else {
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                bVar.h(4, g);
            }
        }
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        if (bVar2 != null) {
            bVar2.h(i, j);
        }
    }

    private String a(a.i iVar) {
        byte[] bytes;
        try {
            byte[] ah = h.ah(new File(this.aoI + this.name, (String) iVar.value));
            String str = new String(ah);
            return (ah == null || TextUtils.isEmpty(str) || (bytes = com.kwad.sdk.utils.a.b.j(ah, com.kwad.sdk.utils.a.b.it(str)).getBytes()) == null || bytes.length == 0) ? "" : new String(bytes, com.kwad.sdk.utils.a.b.UTF_8);
        } catch (Exception e2) {
            z(e2);
        }
        return "";
    }

    private int b(String str, byte[] bArr, byte b2) {
        a(str, b2, bArr.length + 2);
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar == null) {
            return 0;
        }
        bVar.a((short) bArr.length);
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        int i = bVar2.position;
        bVar2.p(bArr);
        return i;
    }

    private byte[] a(a.C0813a c0813a) {
        try {
            byte[] ah = h.ah(new File(this.aoI + this.name, (String) c0813a.value));
            return ah != null ? ah : bqP;
        } catch (Exception e2) {
            z(e2);
            return bqP;
        }
    }

    private Object a(a.h hVar) {
        try {
            byte[] ah = h.ah(new File(this.aoI + this.name, (String) hVar.value));
            if (ah != null) {
                int i = ah[0] & 255;
                String str = new String(ah, 1, i, com.kwad.sdk.utils.a.b.UTF_8);
                b bVar = this.bqT.get(str);
                if (bVar != null) {
                    int i2 = i + 1;
                    return bVar.f(ah, i2, ah.length - i2);
                }
                g(new Exception("No encoder for tag:" + str));
                return null;
            }
            g(new Exception("Read object data failed"));
            return null;
        } catch (Exception e2) {
            z(e2);
            return null;
        }
    }

    private synchronized <T> void a(String str, T t, b<T> bVar) {
        byte[] bArr;
        iw(str);
        if (bVar == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Encoder is null");
            if (!com.kwad.library.a.a.oF.booleanValue()) {
                z(illegalArgumentException);
                return;
            }
            throw illegalArgumentException;
        }
        String Xu = bVar.Xu();
        if (!Xu.isEmpty() && Xu.length() <= 50) {
            if (!this.bqT.containsKey(Xu)) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Encoder hasn't been registered");
                if (!com.kwad.library.a.a.oF.booleanValue()) {
                    z(illegalArgumentException2);
                    return;
                }
                throw illegalArgumentException2;
            }
            if (t == null) {
                remove(str);
                return;
            }
            try {
                bArr = bVar.u(t);
            } catch (Exception e2) {
                z(e2);
                bArr = null;
            }
            if (bArr == null) {
                remove(str);
                return;
            }
            int it = com.kwad.sdk.utils.a.b.it(Xu);
            com.kwad.sdk.utils.a.b bVar2 = new com.kwad.sdk.utils.a.b(it + 1 + bArr.length);
            bVar2.e((byte) it);
            bVar2.is(Xu);
            bVar2.p(bArr);
            a(str, t, bVar2.bqN, (a.h) this.bre.get(str), (byte) 8);
            return;
        }
        IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Invalid encoder tag:" + Xu);
        if (!com.kwad.library.a.a.oF.booleanValue()) {
            z(illegalArgumentException3);
            return;
        }
        throw illegalArgumentException3;
    }

    private synchronized void a(Map<String, Object> map, Map<Class, b> map2) {
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, (Set) value);
                        }
                    } else if (value instanceof byte[]) {
                        b(key, (byte[]) value);
                    } else {
                        g(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(MappedByteBuffer mappedByteBuffer) {
        if (mappedByteBuffer == null) {
            return;
        }
        int capacity = mappedByteBuffer.capacity();
        int i = PAGE_SIZE;
        if (capacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.bqZ ? this.bqV : this.bqW;
            if (fileChannel == null) {
                return;
            }
            fileChannel.truncate(i);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.bqZ) {
                this.bqZ = map;
            } else {
                this.bra = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void a(String str, byte b2) {
        a(str, b2, bqO[b2]);
    }

    private void a(String str, byte b2, int i) {
        int it = com.kwad.sdk.utils.a.b.it(str);
        gc(it);
        this.brh = it + 2 + i;
        Xp();
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar != null) {
            bVar.e(b2);
        }
        u(str, it);
    }

    private void a(byte b2, int i) {
        long g = this.brd ^ g(1L, i);
        this.brd = g;
        if (this.brn == 0) {
            MappedByteBuffer mappedByteBuffer = this.bqZ;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, g);
                this.bqZ.put(i, b2);
            }
            MappedByteBuffer mappedByteBuffer2 = this.bra;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.brd);
                this.bra.put(i, b2);
            }
        } else {
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                bVar.h(4, g);
            }
        }
        com.kwad.sdk.utils.a.b bVar2 = this.brb;
        if (bVar2 != null) {
            bVar2.bqN[i] = b2;
        }
    }

    private static void a(String str, int i, int i2, byte[] bArr, int i3) {
        int i4;
        if (i2 <= str.length() && i2 >= 0) {
            int i5 = 0;
            while (i5 < i2) {
                int i6 = i5 + 1;
                char charAt = str.charAt(i5);
                if (charAt < 128) {
                    i4 = i3 + 1;
                    bArr[i3] = (byte) (((byte) charAt) ^ 1);
                } else {
                    i4 = i3 + 1;
                    bArr[i3] = (byte) charAt;
                }
                i5 = i6;
                i3 = i4;
            }
        }
    }

    private void a(String str, String str2, a.i iVar) {
        int it = com.kwad.sdk.utils.a.b.it(str2);
        if (iVar == null) {
            int it2 = com.kwad.sdk.utils.a.b.it(str);
            gc(it2);
            int i = it2 + 4;
            this.brh = i + it;
            Xp();
            com.kwad.sdk.utils.a.b bVar = this.brb;
            if (bVar != null) {
                bVar.e((byte) 6);
            }
            u(str, it2);
            v(str2, it);
            Map<String, a.b> map = this.bre;
            int i2 = this.brg;
            map.put(str, new a.i(i2, i2 + i, str2, it, false));
            Xn();
        } else {
            int i3 = iVar.offset;
            int i4 = i3 - iVar.start;
            int i5 = iVar.bqK;
            boolean z = false;
            if (i5 == it) {
                this.brd ^= this.brb.L(i3, i5);
                if (it == str2.length()) {
                    a(str2, 0, it, this.brb.bqN, iVar.offset);
                } else {
                    com.kwad.sdk.utils.a.b bVar2 = this.brb;
                    if (bVar2 != null) {
                        bVar2.position = iVar.offset;
                        bVar2.is(str2);
                    }
                }
                this.brg = iVar.offset;
                this.brh = it;
            } else {
                this.brh = i4 + it;
                Xp();
                com.kwad.sdk.utils.a.b bVar3 = this.brb;
                if (bVar3 != null) {
                    bVar3.e((byte) 6);
                }
                int i6 = i4 - 3;
                com.kwad.sdk.utils.a.b bVar4 = this.brb;
                if (bVar4 != null) {
                    byte[] bArr = bVar4.bqN;
                    System.arraycopy(bArr, iVar.start + 1, bArr, bVar4.position, i6);
                }
                com.kwad.sdk.utils.a.b bVar5 = this.brb;
                if (bVar5 != null) {
                    bVar5.position += i6;
                }
                v(str2, it);
                a((byte) 6, iVar.start, iVar.offset + iVar.bqK);
                r5 = iVar.bqL ? (String) iVar.value : null;
                iVar.bqL = false;
                int i7 = this.brg;
                iVar.start = i7;
                iVar.offset = i7 + i4;
                iVar.bqK = it;
                z = true;
            }
            iVar.value = str2;
            Xn();
            if (z) {
                Xq();
            }
            if (r5 != null) {
                h.h(new File(this.aoI + this.name, r5));
            }
        }
        Xg();
    }

    private void a(String str, Object obj, byte[] bArr, a.j jVar, byte b2) {
        if (jVar == null) {
            a(str, obj, bArr, b2);
        } else if (!jVar.bqL && jVar.bqK == bArr.length) {
            updateBytes(jVar.offset, bArr);
            jVar.value = obj;
        } else {
            a(str, obj, bArr, jVar);
        }
        Xg();
    }

    private void a(String str, Object obj, byte[] bArr, byte b2) {
        Object obj2;
        int length;
        a.b hVar;
        int a2 = a(str, bArr, b2);
        if (a2 != 0) {
            String str2 = this.brk;
            boolean z = str2 != null;
            if (z) {
                this.brk = null;
                length = 32;
                obj2 = str2;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            if (b2 == 6) {
                hVar = new a.i(this.brg, a2, (String) obj2, length, z);
            } else if (b2 == 7) {
                hVar = new a.C0813a(this.brg, a2, obj2, length, z);
            } else {
                hVar = new a.h(this.brg, a2, obj2, length, z);
            }
            this.bre.put(str, hVar);
            Xn();
        }
    }

    private void a(String str, Object obj, byte[] bArr, @NonNull a.j jVar) {
        int a2 = a(str, bArr, jVar.WZ());
        if (a2 != 0) {
            String str2 = jVar.bqL ? (String) jVar.value : null;
            a(jVar.WZ(), jVar.start, jVar.offset + jVar.bqK);
            String str3 = this.brk;
            boolean z = str3 != null;
            jVar.start = this.brg;
            jVar.offset = a2;
            jVar.bqL = z;
            if (z) {
                jVar.value = str3;
                jVar.bqK = 32;
                this.brk = null;
            } else {
                jVar.value = obj;
                jVar.bqK = bArr.length;
            }
            Xn();
            Xq();
            if (str2 != null) {
                h.h(new File(this.aoI + this.name, str2));
            }
        }
    }

    private int a(String str, byte[] bArr, byte b2) {
        this.brk = null;
        if (bArr.length < 2048) {
            return b(str, bArr, b2);
        }
        info("large value, key: " + str + ", size: " + bArr.length);
        String Xv = h.Xv();
        if (h.a(new File(this.aoI + this.name, Xv), bArr)) {
            this.brk = Xv;
            byte[] bArr2 = new byte[32];
            Xv.getBytes(0, 32, bArr2, 0);
            return b(str, bArr2, (byte) (b2 | SignedBytes.MAX_POWER_OF_TWO));
        }
        ix("save large value failed");
        return 0;
    }

    private void a(byte b2, int i, int i2) {
        byte[] bArr;
        N(i, i2);
        byte b3 = (byte) (b2 | Byte.MIN_VALUE);
        com.kwad.sdk.utils.a.b bVar = this.brb;
        if (bVar != null && (bArr = bVar.bqN) != null) {
            this.brd = (((bArr[i] ^ b3) & 255) << ((i & 7) << 3)) ^ this.brd;
            bArr[i] = b3;
        }
        this.bri = i;
    }

    private void a(int i, int[] iArr) {
        Map<String, a.b> map = this.bre;
        if (map == null) {
            return;
        }
        for (a.b bVar : map.values()) {
            int i2 = bVar.offset;
            if (i2 > i) {
                int i3 = iArr[(h.binarySearch(iArr, i2) << 1) + 1];
                bVar.offset -= i3;
                if (bVar.WZ() >= 6) {
                    ((a.j) bVar).start -= i3;
                }
            }
        }
    }
}
