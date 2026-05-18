package com.tianmu.e.r.s;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tianmu.e.r.j;
import com.tianmu.e.r.k;
import com.tianmu.e.r.s.d.l;
import com.tianmu.e.r.s.d.m;
import com.tianmu.e.r.s.d.r;

@RequiresApi(api = 28)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a implements ImageDecoder$OnHeaderDecodedListener {

    /* renamed from: a, reason: collision with root package name */
    private final r f11024a = r.c();
    private final int b;
    private final int c;
    private final com.tianmu.e.r.b d;
    private final l e;
    private final boolean f;
    private final com.tianmu.e.r.l g;

    /* renamed from: com.tianmu.e.r.s.a$a, reason: collision with other inner class name */
    public class C1123a implements ImageDecoder$OnPartialImageListener {
        public C1123a(a aVar) {
        }

        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public a(int i, int i2, @NonNull k kVar) {
        this.b = i;
        this.c = i2;
        this.d = (com.tianmu.e.r.b) kVar.a(m.f);
        this.e = (l) kVar.a(l.f);
        j<Boolean> jVar = m.i;
        this.f = kVar.a(jVar) != null && ((Boolean) kVar.a(jVar)).booleanValue();
        this.g = (com.tianmu.e.r.l) kVar.a(m.g);
    }

    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        Size size;
        ColorSpace.Named named;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        imageDecoder.setAllocator(this.f11024a.a(this.b, this.c, this.f, false) ? 3 : 1);
        if (this.d == com.tianmu.e.r.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C1123a(this));
        size = imageInfo.getSize();
        int i = this.b;
        if (i == Integer.MIN_VALUE) {
            i = size.getWidth();
        }
        int i2 = this.c;
        if (i2 == Integer.MIN_VALUE) {
            i2 = size.getHeight();
        }
        float b = this.e.b(size.getWidth(), size.getHeight(), i, i2);
        int round = Math.round(size.getWidth() * b);
        int round2 = Math.round(size.getHeight() * b);
        if (Log.isLoggable("ImageDecoder", 2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Resizing from [");
            sb.append(size.getWidth());
            sb.append("x");
            sb.append(size.getHeight());
            sb.append("] to [");
            sb.append(round);
            sb.append("x");
            sb.append(round2);
            sb.append("] scaleFactor: ");
            sb.append(b);
        }
        imageDecoder.setTargetSize(round, round2);
        com.tianmu.e.r.l lVar = this.g;
        if (lVar != null) {
            if (Build.VERSION.SDK_INT >= 28 && lVar == com.tianmu.e.r.l.DISPLAY_P3) {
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
