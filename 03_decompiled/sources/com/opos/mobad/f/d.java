package com.opos.mobad.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.LruCache;
import com.opos.cmn.i.d;
import com.opos.mobad.d.a;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d implements com.opos.mobad.d.a {

    /* renamed from: a, reason: collision with root package name */
    private g f8230a;
    private LruCache<String, Buffer> b;
    private LruCache<String, WeakReference<Buffer>> c;
    private Context d;

    public d(Context context) {
        this(context, new i(context));
    }

    private static int a(BitmapFactory.Options options, int i, int i2) {
        int i3 = 1;
        if (options != null) {
            try {
                int i4 = options.outHeight;
                int i5 = options.outWidth;
                com.opos.cmn.an.f.a.b("fCache", "options.outHeight=" + i4 + ",options.outWidth=" + i5);
                if (i4 > i2 || i5 > i) {
                    int i6 = i4 / 2;
                    int i7 = i5 / 2;
                    while (i6 / i3 > i2 && i7 / i3 > i) {
                        i3 *= 2;
                    }
                }
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("fCache", "", e);
            }
        }
        com.opos.cmn.an.f.a.b("fCache", "calculateInSampleSize reqWidth=" + i + ",reqHeight=" + i2 + ",inSampleSize=" + i3);
        return i3;
    }

    public d(Context context, g gVar) {
        this.d = context.getApplicationContext();
        this.f8230a = gVar;
        this.c = new LruCache<>(50);
        this.b = new com.opos.cmn.i.d(20, new d.a<String, Buffer>() { // from class: com.opos.mobad.f.d.1
            @Override // com.opos.cmn.i.d.a
            public void a(String str, Buffer buffer) {
                d.this.c.put(str, new WeakReference(buffer));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File b(File file) {
        return new File(file.getParent(), file.getName() + ".tmp");
    }

    public int a(String str, BufferedSource bufferedSource, String str2, String str3) {
        return a(str, bufferedSource, new Buffer(), str2, str3);
    }

    public int a(String str, BufferedSource bufferedSource, Buffer buffer, String str2, String str3) {
        long read;
        File a2 = a(str, str3);
        if (a2 == null) {
            return 2;
        }
        if (a2.exists()) {
            a2.delete();
        }
        BufferedSink bufferedSink = null;
        try {
            try {
                File b = b(a2);
                if (b.exists()) {
                    b.delete();
                }
                BufferedSink buffer2 = Okio.buffer(Okio.sink(b));
                do {
                    read = bufferedSource.read(buffer, 8192L);
                    if (read >= 0) {
                        buffer2.write(buffer, read);
                    }
                } while (read >= 0);
                if (TextUtils.isEmpty(str2) || str2.equals(com.opos.cmn.an.b.c.a(b))) {
                    b.renameTo(a2);
                    a(bufferedSource);
                    a(buffer);
                    if (buffer2 == null) {
                        return 0;
                    }
                    try {
                        buffer2.flush();
                        buffer2.close();
                        return 0;
                    } catch (Exception e) {
                        com.opos.cmn.an.f.a.b("fCache", "close", e);
                        return 0;
                    }
                }
                com.opos.cmn.an.f.a.b("fCache", "write but md5 fail");
                b.delete();
                a(bufferedSource);
                a(buffer);
                if (buffer2 == null) {
                    return 1;
                }
                try {
                    buffer2.flush();
                    buffer2.close();
                    return 1;
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.b("fCache", "close", e2);
                    return 1;
                }
            } catch (Throwable th) {
                a(bufferedSource);
                a(buffer);
                if (0 != 0) {
                    try {
                        bufferedSink.flush();
                        bufferedSink.close();
                    } catch (Exception e3) {
                        com.opos.cmn.an.f.a.b("fCache", "close", e3);
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            com.opos.cmn.an.f.a.b("fCache", "is", e4);
            a(bufferedSource);
            a(buffer);
            if (0 != 0) {
                try {
                    bufferedSink.flush();
                    bufferedSink.close();
                } catch (Exception e5) {
                    com.opos.cmn.an.f.a.b("fCache", "close", e5);
                }
            }
            return 2;
        }
    }

    public void b(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
        File a2 = this.f8230a.a(str);
        if (a2 != null) {
            a(a2, str2, i, i2, interfaceC0929a);
        } else if (interfaceC0929a != null) {
            interfaceC0929a.a(2, null);
        }
    }

    public static Bitmap a(InputStream inputStream) {
        Bitmap bitmap = null;
        if (inputStream != null) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                bitmap = BitmapFactory.decodeStream(inputStream, null, options);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("fCache", "", e);
            }
        }
        com.opos.cmn.an.f.a.b("fCache", "decodeSampledBitmapFromStream res=" + inputStream + ",dst:" + bitmap);
        return bitmap;
    }

    public void b(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
        b(str, str2, -1, -1, interfaceC0929a);
    }

    public static Bitmap a(Buffer buffer, int i, int i2) {
        Bitmap bitmap = null;
        if (buffer != null) {
            try {
                Buffer clone = buffer.clone();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(buffer.inputStream(), null, options);
                options.inSampleSize = a(options, i, i2);
                options.inJustDecodeBounds = false;
                bitmap = com.opos.cmn.an.e.c.a.a(BitmapFactory.decodeStream(clone.inputStream(), null, options), i, i2, options.inSampleSize);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.c("BitmapTool", "", e);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("decodeSampledBitmapFromStream res=");
        Object obj = com.igexin.push.core.b.m;
        Object obj2 = buffer;
        if (buffer == null) {
            obj2 = com.igexin.push.core.b.m;
        }
        sb.append(obj2);
        sb.append(",reqWidth=");
        sb.append(i);
        sb.append(",reqHeight=");
        sb.append(i2);
        sb.append(",dst=");
        if (bitmap != null) {
            obj = bitmap;
        }
        sb.append(obj);
        com.opos.cmn.an.f.a.b("BitmapTool", sb.toString());
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(File file, String str, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
        Bitmap bitmap;
        com.opos.cmn.an.f.a.b("fCache", "decodeWidthFile:" + file.getAbsolutePath());
        for (int i3 = 0; i3 < 3 && !file.exists(); i3++) {
            try {
                Thread.sleep(10L);
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("fCache", "sleep fail", e);
            }
        }
        if (!file.exists()) {
            com.opos.cmn.an.f.a.b("fCache", "cache file no exits");
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            com.opos.cmn.an.f.a.b("fCache", "decode bf");
            Buffer buffer = new Buffer();
            BufferedSource bufferedSource = null;
            try {
                try {
                    bufferedSource = Okio.buffer(Okio.source(file));
                    bufferedSource.readAll(buffer);
                    boolean a2 = a(buffer, str, i, i2, interfaceC0929a);
                    try {
                        bufferedSource.close();
                    } catch (Exception unused) {
                    }
                    return a2;
                } catch (Exception e2) {
                    com.opos.cmn.an.f.a.b("fCache", "read file fail", e2);
                    if (bufferedSource != null) {
                        try {
                            bufferedSource.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (bufferedSource != null) {
                    try {
                        bufferedSource.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        }
        com.opos.cmn.an.f.a.b("fCache", "decode is");
        try {
            if (i <= 0 || i2 <= 0) {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                    try {
                        Bitmap a3 = a((InputStream) bufferedInputStream);
                        bufferedInputStream.close();
                        fileInputStream.close();
                        bitmap = a3;
                    } finally {
                    }
                } finally {
                }
            } else {
                bitmap = com.opos.cmn.an.e.c.a.a(file.getAbsolutePath(), i, i2);
            }
            if (bitmap != null) {
                if (interfaceC0929a == null) {
                    return true;
                }
                interfaceC0929a.a(0, bitmap);
                return true;
            }
        } catch (Throwable th2) {
            com.opos.cmn.an.f.a.b("fCache", "decode file fail:", th2);
        }
        return false;
    }

    private final File a(String str, String str2) {
        return TextUtils.isEmpty(str2) ? this.f8230a.a(str) : this.f8230a.a(str, str2);
    }

    public Buffer a(File file) throws Exception {
        Buffer buffer = new Buffer();
        Okio.buffer(Okio.source(file)).readAll(buffer);
        return buffer;
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("fCache", "close", e);
            }
        }
    }

    private void a(final File file, final String str, final int i, final int i2, final a.InterfaceC0929a interfaceC0929a) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.f.d.3
            @Override // java.lang.Runnable
            public void run() {
                WeakReference weakReference;
                try {
                    Buffer buffer = (Buffer) d.this.b.remove(file.getAbsolutePath());
                    if (buffer == null && (weakReference = (WeakReference) d.this.c.get(file.getAbsolutePath())) != null) {
                        buffer = (Buffer) weakReference.get();
                    }
                    Buffer buffer2 = buffer;
                    if (buffer2 != null) {
                        com.opos.cmn.an.f.a.b("fCache", "decode cache");
                        if (d.this.a(buffer2, str, i, i2, interfaceC0929a)) {
                            return;
                        } else {
                            com.opos.cmn.an.f.a.c("fCache", "decode cache fail");
                        }
                    }
                    com.opos.cmn.an.f.a.b("fCache", "decode file");
                    if (d.this.b(file, str, i, i2, interfaceC0929a)) {
                        return;
                    }
                } catch (Throwable unused) {
                }
                a.InterfaceC0929a interfaceC0929a2 = interfaceC0929a;
                if (interfaceC0929a2 != null) {
                    interfaceC0929a2.a(2, null);
                }
            }
        });
    }

    @Override // com.opos.mobad.d.a
    public void a(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
        a(new File(str), str2, i, i2, interfaceC0929a);
    }

    @Override // com.opos.mobad.d.a
    public void a(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
        a(str, str2, -1, -1, interfaceC0929a);
    }

    public void a(String str, Buffer buffer, String str2) throws Exception {
        File a2 = a(str, str2);
        if (a2 == null) {
            return;
        }
        this.b.put(a2.getAbsolutePath(), buffer.clone());
        a(buffer, a2);
    }

    private void a(final Buffer buffer, final File file) {
        com.opos.cmn.an.j.b.c(new Runnable() { // from class: com.opos.mobad.f.d.2
            @Override // java.lang.Runnable
            public void run() {
                BufferedSink bufferedSink = null;
                try {
                    try {
                        try {
                            if (file.exists()) {
                                file.delete();
                            }
                            File b = d.this.b(file);
                            if (b.exists()) {
                                b.delete();
                            }
                            bufferedSink = Okio.buffer(Okio.sink(b));
                            bufferedSink.writeAll(buffer);
                            b.renameTo(file);
                            bufferedSink.flush();
                            bufferedSink.close();
                            buffer.close();
                        } catch (Throwable th) {
                            if (bufferedSink != null) {
                                try {
                                    bufferedSink.flush();
                                    bufferedSink.close();
                                } catch (Exception e) {
                                    com.opos.cmn.an.f.a.b("fCache", "", e);
                                    throw th;
                                }
                            }
                            buffer.close();
                            throw th;
                        }
                    } catch (Exception e2) {
                        com.opos.cmn.an.f.a.b("fCache", "write fail", e2);
                        if (bufferedSink != null) {
                            bufferedSink.flush();
                            bufferedSink.close();
                        }
                        buffer.close();
                    }
                } catch (Exception e3) {
                    com.opos.cmn.an.f.a.b("fCache", "", e3);
                }
            }
        });
    }

    private boolean a(File file, String str) {
        if (file == null || !file.exists()) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Buffer buffer = null;
        try {
            try {
                buffer = a(file);
                boolean a2 = a(buffer, str);
                if (a2) {
                    this.b.put(file.getAbsolutePath(), buffer);
                }
                if (buffer != null) {
                    buffer.close();
                }
                return a2;
            } catch (Exception e) {
                com.opos.cmn.an.f.a.b("fCache", "check fail", e);
                if (buffer != null) {
                    buffer.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (buffer != null) {
                buffer.close();
            }
            throw th;
        }
    }

    public boolean a(String str) {
        File a2 = this.f8230a.a(str);
        return a2 != null && a2.exists();
    }

    public boolean a(String str, String str2, String str3) {
        return a(a(str, str3), str2);
    }

    private boolean a(Buffer buffer, String str) {
        return buffer.md5().hex().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(okio.Buffer r5, java.lang.String r6, int r7, int r8, com.opos.mobad.d.a.InterfaceC0929a r9) {
        /*
            r4 = this;
            r0 = 0
            r1 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L1a
            r3 = 1
            if (r2 != 0) goto L1c
            okio.Buffer r1 = r5.clone()     // Catch: java.lang.Throwable -> L1a
            okio.ByteString r2 = r1.md5()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r2.hex()     // Catch: java.lang.Throwable -> L1a
            boolean r6 = r2.equals(r6)     // Catch: java.lang.Throwable -> L1a
            goto L1d
        L1a:
            r6 = move-exception
            goto L49
        L1c:
            r6 = r3
        L1d:
            if (r7 <= 0) goto L27
            if (r8 > 0) goto L22
            goto L27
        L22:
            android.graphics.Bitmap r7 = a(r5, r7, r8)     // Catch: java.lang.Throwable -> L1a
            goto L2f
        L27:
            java.io.InputStream r7 = r5.inputStream()     // Catch: java.lang.Throwable -> L1a
            android.graphics.Bitmap r7 = a(r7)     // Catch: java.lang.Throwable -> L1a
        L2f:
            if (r7 == 0) goto L40
            if (r9 == 0) goto L37
            r6 = r6 ^ r3
            r9.a(r6, r7)     // Catch: java.lang.Throwable -> L1a
        L37:
            if (r1 == 0) goto L3c
            r1.close()
        L3c:
            r5.close()
            return r3
        L40:
            if (r1 == 0) goto L45
            r1.close()
        L45:
            r5.close()
            return r0
        L49:
            java.lang.String r7 = "fCache"
            java.lang.String r8 = "decode cache fail"
            com.opos.cmn.an.f.a.b(r7, r8, r6)     // Catch: java.lang.Throwable -> L59
            if (r1 == 0) goto L55
            r1.close()
        L55:
            r5.close()
            return r0
        L59:
            r6 = move-exception
            if (r1 == 0) goto L5f
            r1.close()
        L5f:
            r5.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.opos.mobad.f.d.a(okio.Buffer, java.lang.String, int, int, com.opos.mobad.d.a$a):boolean");
    }
}
