package com.byazt.jl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.byazt.bk.lg;
import com.byazt.eox.re;
import com.byazt.hd.ax;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static volatile l ix = null;
    public static int st = 8;
    public st<Integer, Bitmap> l;

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st<K, T> extends LinkedHashMap<K, T> {
        public final int st;

        public st(int i, int i2) {
            super(i2, 0.75f, true);
            this.st = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, T> entry) {
            return size() > this.st;
        }
    }

    private l() {
        this.l = null;
        int i = st;
        this.l = new st<>(i, i / 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteArrayOutputStream ix(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public static l st() {
        if (ix == null) {
            synchronized (l.class) {
                try {
                    if (ix == null) {
                        ix = new l();
                    }
                } finally {
                }
            }
        }
        return ix;
    }

    public Bitmap st(int i) {
        return this.l.get(Integer.valueOf(i));
    }

    public void st(final int i, final String str) {
        if (TextUtils.isEmpty(str) || st(i) != null) {
            return;
        }
        com.byazt.juy.l.t().submit(new Runnable() { // from class: com.byazt.jl.l.1
            @Override // java.lang.Runnable
            public void run() {
                ByteArrayOutputStream byteArrayOutputStream;
                ByteArrayInputStream byteArrayInputStream;
                ByteArrayInputStream byteArrayInputStream2;
                Throwable th;
                InputStream inputStream;
                Exception e;
                try {
                    lg st2 = com.byazt.juy.l.st(true, 0, str, null);
                    if (st2 == null) {
                        re.st(null, null, null, null);
                        return;
                    }
                    inputStream = st2.st();
                    try {
                        byteArrayOutputStream = l.ix(inputStream);
                        try {
                            byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                            try {
                                byteArrayInputStream2 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                                try {
                                    try {
                                        BitmapFactory.Options options = new BitmapFactory.Options();
                                        options.inJustDecodeBounds = true;
                                        BitmapFactory.decodeStream(byteArrayInputStream, null, options);
                                        int st3 = com.byazt.hx.l.st(com.byazt.juy.l.zw(), 44.0f);
                                        options.inSampleSize = l.st(st3, st3, options);
                                        options.inJustDecodeBounds = false;
                                        l.this.l.put(Integer.valueOf(i), BitmapFactory.decodeStream(byteArrayInputStream2, null, options));
                                        re.st(inputStream, byteArrayOutputStream, byteArrayInputStream, byteArrayInputStream2);
                                    } catch (Exception e2) {
                                        e = e2;
                                        ax.st(e);
                                        re.st(inputStream, byteArrayOutputStream, byteArrayInputStream, byteArrayInputStream2);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    re.st(inputStream, byteArrayOutputStream, byteArrayInputStream, byteArrayInputStream2);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                byteArrayInputStream2 = null;
                                e = e3;
                            } catch (Throwable th3) {
                                byteArrayInputStream2 = null;
                                th = th3;
                                re.st(inputStream, byteArrayOutputStream, byteArrayInputStream, byteArrayInputStream2);
                                throw th;
                            }
                        } catch (Exception e4) {
                            byteArrayInputStream2 = null;
                            e = e4;
                            byteArrayInputStream = null;
                        } catch (Throwable th4) {
                            byteArrayInputStream2 = null;
                            th = th4;
                            byteArrayInputStream = null;
                        }
                    } catch (Exception e5) {
                        byteArrayInputStream = null;
                        byteArrayInputStream2 = null;
                        e = e5;
                        byteArrayOutputStream = null;
                    } catch (Throwable th5) {
                        byteArrayInputStream = null;
                        byteArrayInputStream2 = null;
                        th = th5;
                        byteArrayOutputStream = null;
                    }
                } catch (Exception e6) {
                    byteArrayOutputStream = null;
                    byteArrayInputStream = null;
                    byteArrayInputStream2 = null;
                    e = e6;
                    inputStream = null;
                } catch (Throwable th6) {
                    byteArrayOutputStream = null;
                    byteArrayInputStream = null;
                    byteArrayInputStream2 = null;
                    th = th6;
                    inputStream = null;
                }
            }
        });
    }

    public static int st(int i, int i2, BitmapFactory.Options options) {
        int i3 = options.outWidth;
        if (i3 > i || options.outHeight > i2) {
            return Math.min(Math.round(i3 / i), Math.round(options.outHeight / i2));
        }
        return 1;
    }
}
