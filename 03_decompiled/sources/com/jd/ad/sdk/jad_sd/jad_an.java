package com.jd.ad.sdk.jad_sd;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.jd.ad.sdk.jad_gr.jad_ly;
import com.jd.ad.sdk.jad_ju.jad_jw;
import com.jd.ad.sdk.jad_ju.jad_kx;
import com.jd.ad.sdk.jad_te.jad_iv;
import com.jd.ad.sdk.jad_te.jad_na;
import com.jd.ad.sdk.logger.Logger;

@RequiresApi(api = 28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class jad_an implements ImageDecoder$OnHeaderDecodedListener {
    public final jad_na jad_an = jad_na.jad_an();
    public final int jad_bo;
    public final int jad_cp;
    public final com.jd.ad.sdk.jad_ju.jad_bo jad_dq;
    public final jad_iv jad_er;
    public final boolean jad_fs;
    public final jad_kx jad_jt;

    /* renamed from: com.jd.ad.sdk.jad_sd.jad_an$jad_an, reason: collision with other inner class name */
    public class C0627jad_an implements ImageDecoder$OnPartialImageListener {
        public C0627jad_an(jad_an jad_anVar) {
        }

        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public jad_an(int i, int i2, @NonNull jad_jw jad_jwVar) {
        this.jad_bo = i;
        this.jad_cp = i2;
        this.jad_dq = (com.jd.ad.sdk.jad_ju.jad_bo) jad_jwVar.jad_an(com.jd.ad.sdk.jad_te.jad_jw.jad_fs);
        this.jad_er = (jad_iv) jad_jwVar.jad_an(jad_iv.jad_dq);
        com.jd.ad.sdk.jad_ju.jad_iv<Boolean> jad_ivVar = com.jd.ad.sdk.jad_te.jad_jw.jad_iv;
        this.jad_fs = jad_jwVar.jad_an(jad_ivVar) != null && ((Boolean) jad_jwVar.jad_an(jad_ivVar)).booleanValue();
        this.jad_jt = (jad_kx) jad_jwVar.jad_an(com.jd.ad.sdk.jad_te.jad_jw.jad_jt);
    }

    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        Size size;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        imageDecoder.setAllocator(this.jad_an.jad_an(this.jad_bo, this.jad_cp, this.jad_fs, false) ? 3 : 1);
        if (this.jad_dq == com.jd.ad.sdk.jad_ju.jad_bo.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C0627jad_an(this));
        size = imageInfo.getSize();
        int i = this.jad_bo;
        if (i == Integer.MIN_VALUE) {
            i = size.getWidth();
        }
        int i2 = this.jad_cp;
        if (i2 == Integer.MIN_VALUE) {
            i2 = size.getHeight();
        }
        float jad_bo = this.jad_er.jad_bo(size.getWidth(), size.getHeight(), i, i2);
        int round = Math.round(size.getWidth() * jad_bo);
        int round2 = Math.round(size.getHeight() * jad_bo);
        if (Log.isLoggable("ImageDecoder", 2)) {
            StringBuilder jad_an = jad_ly.jad_an("Resizing from [");
            jad_an.append(size.getWidth());
            jad_an.append("x");
            jad_an.append(size.getHeight());
            jad_an.append("] to [");
            jad_an.append(round);
            jad_an.append("x");
            jad_an.append(round2);
            jad_an.append("] scaleFactor: ");
            jad_an.append(jad_bo);
            Logger.v("ImageDecoder", jad_an.toString());
        }
        imageDecoder.setTargetSize(round, round2);
        jad_kx jad_kxVar = this.jad_jt;
        if (jad_kxVar != null) {
            if (Build.VERSION.SDK_INT >= 28 && jad_kxVar == jad_kx.DISPLAY_P3) {
                colorSpace = imageInfo.getColorSpace();
                if (colorSpace != null) {
                    colorSpace2 = imageInfo.getColorSpace();
                    if (colorSpace2.isWideGamut()) {
                        named = ColorSpace.Named.DISPLAY_P3;
                        imageDecoder.setTargetColorSpace(ColorSpace.get(named));
                    }
                }
            }
            named = ColorSpace.Named.SRGB;
            imageDecoder.setTargetColorSpace(ColorSpace.get(named));
        }
    }
}
