package com.byazt.qh;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import com.byazt.hd.ax;
import com.byazt.hd.v;
import com.byazt.zp.GifView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.oO00o00;
import defpackage.oO00o000;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Arrays;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static final byte[] st = st("VP8X");

    public static void ix(ImageView imageView, byte[] bArr, int i, int i2) {
        try {
            if (imageView instanceof GifView) {
                ((GifView) imageView).st(bArr, false);
                return;
            }
            if (TextUtils.equals("png", v.st(Arrays.copyOfRange(bArr, 0, v.st())))) {
                l(imageView, bArr, i, i2);
            } else if (st(bArr, 0)) {
                st(imageView, bArr, i, i2);
            } else {
                k(imageView, bArr, i, i2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    private static void k(final ImageView imageView, byte[] bArr, int i, int i2) {
        final Bitmap st2 = new com.byazt.cq.st(i, i2, imageView.getScaleType(), Bitmap.Config.RGB_565, i, i2).st(bArr);
        if (st2 != null) {
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.qh.re.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(st2);
                }
            });
        }
    }

    private static void l(final ImageView imageView, byte[] bArr, int i, int i2) {
        if (!st(bArr)) {
            k(imageView, bArr, i, i2);
        } else {
            final com.byazt.vu.st st2 = com.byazt.vu.st.st(ByteBuffer.wrap(bArr));
            com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.qh.re.1
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageDrawable(st2);
                }
            });
        }
    }

    private static byte[] st(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException unused) {
            return new byte[1];
        }
    }

    public static boolean st(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return false;
        }
        return st.st(bArr);
    }

    public static void st(final ImageView imageView, byte[] bArr, int i, int i2) {
        ImageDecoder.Source createSource;
        final Drawable decodeDrawable;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(wrap);
            try {
                decodeDrawable = ImageDecoder.decodeDrawable(createSource);
                com.byazt.hd.lg.ix().post(new Runnable() { // from class: com.byazt.qh.re.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (oO00o000.OooO00o(decodeDrawable)) {
                            oO00o00.OooO00o(decodeDrawable).start();
                        }
                        imageView.setImageDrawable(decodeDrawable);
                    }
                });
                return;
            } catch (IOException e) {
                ax.st(e);
                return;
            }
        }
        k(imageView, bArr, i, i2);
    }

    public static boolean st(byte[] bArr, int i) {
        try {
            boolean st2 = st(bArr, i + 12, st);
            int i2 = i + 20;
            if (bArr.length <= i2) {
                return false;
            }
            return st2 && ((bArr[i2] & 2) == 2);
        } catch (Throwable th) {
            ax.st(th);
            return false;
        }
    }

    private static boolean st(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i2 + i] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
