package com.xiaomi.push.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ae {

    /* renamed from: a, reason: collision with root package name */
    private static long f12342a = 0;

    /* renamed from: a, reason: collision with other field name */
    private static boolean f947a = false;
    private static long b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        int f12343a;

        /* renamed from: a, reason: collision with other field name */
        byte[] f948a;

        public a(byte[] bArr, int i) {
            this.f948a = bArr;
            this.f12343a = i;
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public long f12344a;

        /* renamed from: a, reason: collision with other field name */
        public Bitmap f949a;

        public b(Bitmap bitmap, long j) {
            this.f949a = bitmap;
            this.f12344a = j;
        }
    }

    private static int a(Context context, InputStream inputStream) {
        int i;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(inputStream, null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            com.xiaomi.channel.commonutils.logger.b.m131a("decode dimension failed for bitmap.");
            return 1;
        }
        int round = Math.round((context.getResources().getDisplayMetrics().densityDpi / 160.0f) * 48.0f);
        int i2 = options.outWidth;
        if (i2 <= round || (i = options.outHeight) <= round) {
            return 1;
        }
        return Math.min(i2 / round, i / round);
    }

    private static synchronized Bitmap b(Context context, String str) {
        Bitmap bitmap;
        File file;
        synchronized (ae.class) {
            FileInputStream fileInputStream = null;
            Bitmap bitmap2 = null;
            try {
                file = new File(a(context), com.xiaomi.push.bc.a(str));
            } catch (Throwable th) {
                th = th;
                bitmap = null;
            }
            if (!file.exists()) {
                return null;
            }
            if (System.currentTimeMillis() - file.lastModified() > 1209600000) {
                com.xiaomi.channel.commonutils.logger.b.m131a("The pic cache has expired.");
                return null;
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                bitmap2 = BitmapFactory.decodeStream(fileInputStream2);
                file.setLastModified(System.currentTimeMillis());
                com.xiaomi.push.x.a((Closeable) fileInputStream2);
            } catch (Throwable th2) {
                Bitmap bitmap3 = bitmap2;
                fileInputStream = fileInputStream2;
                th = th2;
                bitmap = bitmap3;
                try {
                    com.xiaomi.channel.commonutils.logger.b.d("Load bmp from cache error: ".concat(String.valueOf(th)));
                    bitmap2 = bitmap;
                    return bitmap2;
                } finally {
                    com.xiaomi.push.x.a((Closeable) fileInputStream);
                }
            }
            return bitmap2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    public static Bitmap a(Context context, String str) {
        InputStream inputStream;
        InputStream inputStream2;
        Uri parse = Uri.parse(str);
        ?? r0 = 0;
        r0 = 0;
        try {
            try {
                inputStream = context.getContentResolver().openInputStream(parse);
            } catch (Throwable th) {
                th = th;
                r0 = context;
            }
            try {
                int a2 = a(context, inputStream);
                inputStream2 = context.getContentResolver().openInputStream(parse);
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = a2;
                    Bitmap decodeStream = BitmapFactory.decodeStream(inputStream2, null, options);
                    com.xiaomi.push.x.a((Closeable) inputStream2);
                    com.xiaomi.push.x.a((Closeable) inputStream);
                    return decodeStream;
                } catch (IOException e) {
                    e = e;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    com.xiaomi.push.x.a((Closeable) inputStream2);
                    com.xiaomi.push.x.a((Closeable) inputStream);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
                inputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                com.xiaomi.push.x.a((Closeable) r0);
                com.xiaomi.push.x.a((Closeable) inputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            inputStream2 = null;
            inputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    private static synchronized void b(Context context) {
        synchronized (ae.class) {
            if (f947a) {
                return;
            }
            f12342a = 0L;
            b = 0L;
            try {
                File file = new File(a(context));
                if (file.exists()) {
                    File[] listFiles = file.listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            f12342a += file2.length();
                            long j = b;
                            b = j <= 0 ? file2.lastModified() : Math.min(j, file2.lastModified());
                        }
                    }
                }
            } catch (Throwable th) {
                try {
                    com.xiaomi.channel.commonutils.logger.b.d("Init pic cache error: ".concat(String.valueOf(th)));
                } finally {
                    f947a = true;
                    com.xiaomi.channel.commonutils.logger.b.b("Init pic cache finish.");
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ee, code lost:
    
        if (r1 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d8, code lost:
    
        r1.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
    
        if (r1 == null) goto L55;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00a0: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:59:0x00a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.xiaomi.push.service.ae.a a(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ae.a(java.lang.String, boolean):com.xiaomi.push.service.ae$a");
    }

    public static b a(Context context, String str, boolean z) {
        Bitmap b2;
        ByteArrayInputStream byteArrayInputStream = null;
        b bVar = new b(null, 0L);
        try {
            try {
                b2 = b(context, str);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        if (b2 != null) {
            bVar.f949a = b2;
            com.xiaomi.push.x.a((Closeable) null);
            return bVar;
        }
        a a2 = a(str, z);
        if (a2 == null) {
            com.xiaomi.push.x.a((Closeable) null);
            return bVar;
        }
        bVar.f12344a = a2.f12343a;
        byte[] bArr = a2.f948a;
        if (bArr != null) {
            if (z) {
                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
                try {
                    int a3 = a(context, byteArrayInputStream2);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = a3;
                    bVar.f949a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
                    byteArrayInputStream = byteArrayInputStream2;
                } catch (Exception e2) {
                    e = e2;
                    byteArrayInputStream = byteArrayInputStream2;
                    com.xiaomi.channel.commonutils.logger.b.a(e);
                    com.xiaomi.push.x.a((Closeable) byteArrayInputStream);
                    return bVar;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayInputStream = byteArrayInputStream2;
                    com.xiaomi.push.x.a((Closeable) byteArrayInputStream);
                    throw th;
                }
            } else {
                bVar.f949a = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            }
        }
        a(context, a2.f948a, str);
        com.xiaomi.push.x.a((Closeable) byteArrayInputStream);
        return bVar;
    }

    private static String a(Context context) {
        return context.getCacheDir().getPath() + File.separator + "mipush_icon";
    }

    /* renamed from: a, reason: collision with other method in class */
    private static synchronized void m760a(Context context) {
        long j;
        synchronized (ae.class) {
            b(context);
            if (f12342a >= 62914560 || System.currentTimeMillis() - b >= 1209600000) {
                try {
                    File file = new File(a(context));
                    if (!file.exists()) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("The pic cache dir do not exists.");
                        return;
                    }
                    File[] listFiles = file.listFiles();
                    if (listFiles == null) {
                        com.xiaomi.channel.commonutils.logger.b.m131a("The pic cache file list is null.");
                        return;
                    }
                    a(listFiles);
                    long j2 = f12342a;
                    int length = listFiles.length - 1;
                    while (true) {
                        if (length < 0) {
                            j = 0;
                            break;
                        }
                        File file2 = listFiles[length];
                        if (file2 != null) {
                            if (j2 <= 31457280 && System.currentTimeMillis() - file2.lastModified() <= 864000000) {
                                j = file2.lastModified();
                                break;
                            }
                            j2 -= file2.length();
                            file2.delete();
                        }
                        length--;
                    }
                    f12342a = Math.max(j2, 0L);
                    b = j;
                } catch (Throwable th) {
                    com.xiaomi.channel.commonutils.logger.b.d("Clear pic cache error: ".concat(String.valueOf(th)));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.Closeable, java.io.FileOutputStream, java.io.OutputStream] */
    private static void a(Context context, byte[] bArr, String str) {
        File file;
        BufferedOutputStream bufferedOutputStream;
        if (bArr == null) {
            com.xiaomi.channel.commonutils.logger.b.m131a("cannot save small icon cause bitmap is null");
            return;
        }
        m760a(context);
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                File file2 = new File(a(context));
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file = new File(file2, com.xiaomi.push.bc.a((String) str));
                if (!file.exists()) {
                    file.createNewFile();
                }
                str = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(str);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
                f12342a += file.length();
                long j = b;
                b = j <= 0 ? file.lastModified() : Math.min(j, file.lastModified());
                com.xiaomi.push.x.a(bufferedOutputStream);
                com.xiaomi.push.x.a((Closeable) str);
            } catch (Exception e2) {
                e = e2;
                bufferedOutputStream2 = bufferedOutputStream;
                com.xiaomi.channel.commonutils.logger.b.d("Save pic error: ".concat(String.valueOf(e)));
                com.xiaomi.push.x.a(bufferedOutputStream2);
                com.xiaomi.push.x.a((Closeable) str);
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream2 = bufferedOutputStream;
                com.xiaomi.push.x.a(bufferedOutputStream2);
                com.xiaomi.push.x.a((Closeable) str);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            str = 0;
        } catch (Throwable th3) {
            th = th3;
            str = 0;
        }
    }

    private static void a(File[] fileArr) {
        if (fileArr != null) {
            try {
                if (fileArr.length > 1) {
                    Arrays.sort(fileArr, new Comparator<File>() { // from class: com.xiaomi.push.service.ae.1
                        @Override // java.util.Comparator
                        /* renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final int compare(File file, File file2) {
                            if (file == file2) {
                                return 0;
                            }
                            if (file == null) {
                                return 1;
                            }
                            if (file2 == null) {
                                return -1;
                            }
                            long lastModified = file.lastModified() - file2.lastModified();
                            if (lastModified == 0) {
                                return 0;
                            }
                            return lastModified < 0 ? 1 : -1;
                        }
                    });
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.d("Sort pic cache error: ".concat(String.valueOf(th)));
            }
        }
    }
}
