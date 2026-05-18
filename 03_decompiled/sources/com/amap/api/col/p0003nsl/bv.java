package com.amap.api.col.p0003nsl;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class bv {

    /* renamed from: a, reason: collision with root package name */
    private b f2498a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f2500a = false;
    }

    public interface c {
        void a();

        void a(long j);
    }

    public bv(bs bsVar, br brVar) {
        this.f2498a = new b(bsVar, brVar);
    }

    public final void a() {
        b bVar = this.f2498a;
        if (bVar != null) {
            bVar.f();
        }
    }

    public final void b() {
        b bVar = this.f2498a;
        if (bVar != null) {
            a(bVar);
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f2501a;
        private String b;
        private br c;
        private a d = new a();
        private String e;

        public b(bs bsVar, br brVar) {
            this.c = null;
            this.f2501a = bsVar.x();
            this.b = bsVar.y();
            this.c = brVar;
        }

        public final void a(String str) {
            if (str.length() > 1) {
                this.e = str;
            }
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.e;
        }

        public final br d() {
            return this.c;
        }

        public final a e() {
            return this.d;
        }

        public final void f() {
            this.d.f2500a = true;
        }

        public final String a() {
            return this.f2501a;
        }
    }

    private static void a(b bVar) {
        if (bVar == null) {
            return;
        }
        final br d = bVar.d();
        if (d != null) {
            d.p();
        }
        String a2 = bVar.a();
        String b2 = bVar.b();
        if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(b2)) {
            File file = new File(a2);
            if (!file.exists()) {
                if (bVar.e().f2500a) {
                    if (d != null) {
                        d.r();
                        return;
                    }
                    return;
                } else {
                    if (d != null) {
                        d.q();
                        return;
                    }
                    return;
                }
            }
            File file2 = new File(b2);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            c cVar = new c() { // from class: com.amap.api.col.3nsl.bv.1
                @Override // com.amap.api.col.3nsl.bv.c
                public final void a(long j) {
                    try {
                        br brVar = br.this;
                        if (brVar != null) {
                            brVar.a(j);
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // com.amap.api.col.3nsl.bv.c
                public final void a() {
                    br brVar = br.this;
                    if (brVar != null) {
                        brVar.q();
                    }
                }
            };
            try {
                if (bVar.e().f2500a && d != null) {
                    d.r();
                }
                a(file, file2, cVar, bVar);
                if (bVar.e().f2500a) {
                    if (d != null) {
                        d.r();
                        return;
                    }
                    return;
                } else {
                    if (d != null) {
                        d.b(bVar.c());
                        return;
                    }
                    return;
                }
            } catch (Throwable unused) {
                if (bVar.e().f2500a) {
                    if (d != null) {
                        d.r();
                        return;
                    }
                    return;
                } else {
                    if (d != null) {
                        d.q();
                        return;
                    }
                    return;
                }
            }
        }
        if (bVar.e().f2500a) {
            if (d != null) {
                d.r();
            }
        } else if (d != null) {
            d.q();
        }
    }

    private static void a(File file, File file2, c cVar, b bVar) throws Exception {
        StringBuffer stringBuffer = new StringBuffer();
        a e = bVar.e();
        long j = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            CheckedInputStream checkedInputStream = new CheckedInputStream(fileInputStream, new CRC32());
            ZipInputStream zipInputStream = new ZipInputStream(checkedInputStream);
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    if (e != null && e.f2500a) {
                        zipInputStream.closeEntry();
                        zipInputStream.close();
                        checkedInputStream.close();
                        fileInputStream.close();
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        if (!a(nextEntry.getName())) {
                            cVar.a();
                            break;
                        } else {
                            stringBuffer.append(nextEntry.getName());
                            stringBuffer.append(";");
                        }
                    }
                    j += nextEntry.getSize();
                    zipInputStream.closeEntry();
                } else {
                    break;
                }
            }
            bVar.a(stringBuffer.toString());
            zipInputStream.close();
            checkedInputStream.close();
            fileInputStream.close();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        long j2 = j;
        FileInputStream fileInputStream2 = new FileInputStream(file);
        CheckedInputStream checkedInputStream2 = new CheckedInputStream(fileInputStream2, new CRC32());
        ZipInputStream zipInputStream2 = new ZipInputStream(checkedInputStream2);
        a(file2, zipInputStream2, j2, cVar, e);
        zipInputStream2.close();
        checkedInputStream2.close();
        fileInputStream2.close();
    }

    private static void a(File file, ZipInputStream zipInputStream, long j, c cVar, a aVar) throws Exception {
        int i = 0;
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            if (nextEntry == null) {
                return;
            }
            if (aVar != null && aVar.f2500a) {
                zipInputStream.closeEntry();
                return;
            }
            String str = file.getPath() + File.separator + nextEntry.getName();
            if (!a(nextEntry.getName())) {
                if (cVar != null) {
                    cVar.a();
                    return;
                }
                return;
            } else {
                File file2 = new File(str);
                a(file2);
                if (nextEntry.isDirectory()) {
                    file2.mkdirs();
                } else {
                    i += a(file2, zipInputStream, i, j, cVar, aVar);
                }
                zipInputStream.closeEntry();
            }
        }
    }

    private static boolean a(String str) {
        return (str.contains("..") || str.contains("/") || str.contains("\\") || str.contains("%")) ? false : true;
    }

    private static int a(File file, ZipInputStream zipInputStream, long j, long j2, c cVar, a aVar) throws Exception {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
        byte[] bArr = new byte[1024];
        int i = 0;
        while (true) {
            int read = zipInputStream.read(bArr, 0, 1024);
            if (read != -1) {
                if (aVar != null && aVar.f2500a) {
                    bufferedOutputStream.close();
                    return i;
                }
                bufferedOutputStream.write(bArr, 0, read);
                i += read;
                if (j2 > 0 && cVar != null) {
                    long j3 = ((i + j) * 100) / j2;
                    if (aVar == null || !aVar.f2500a) {
                        cVar.a(j3);
                    }
                }
            } else {
                bufferedOutputStream.close();
                return i;
            }
        }
    }

    private static void a(File file) {
        File parentFile = file.getParentFile();
        if (parentFile.exists()) {
            return;
        }
        a(parentFile);
        parentFile.mkdir();
    }
}
