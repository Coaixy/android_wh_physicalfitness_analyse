package com.miui.zeus.mimo.sdk;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.base.BaseAdImpl;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k3 extends x8 {
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ BaseAdImpl e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(BaseAdImpl baseAdImpl, String str, String str2, String str3, boolean z) {
        super(str, str2);
        this.e = baseAdImpl;
        this.c = str3;
        this.d = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.miui.zeus.mimo.sdk.x8
    public void a() {
        y3 y3Var;
        boolean z = false;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        String str = this.c;
        int i = this.d ? 2 : 1;
        long currentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            y3Var = new y3((Exception) new NullPointerException(ijiami_1011.s.s.s.d(new byte[]{93, 84, 71, 7, 53, 94, Ascii.DC4, Ascii.ETB, 81, 85, Ascii.ETB, 15, 74, Ascii.NAK, 93, 19, 10, 93}, "953ff1")), i, currentTimeMillis);
        } else {
            try {
                try {
                    if (i == 1) {
                        mediaMetadataRetriever.setDataSource(str);
                    } else if (i == 2) {
                        mediaMetadataRetriever.setDataSource(str, new HashMap());
                    }
                    y3Var = new y3(mediaMetadataRetriever.getFrameAtTime(0L, 3), i, currentTimeMillis);
                } catch (Throwable th) {
                    try {
                        mediaMetadataRetriever.release();
                    } catch (Exception unused) {
                    }
                    throw th;
                }
            } catch (Exception e) {
                y3Var = new y3(e, i, currentTimeMillis);
            }
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused2) {
            }
        }
        String str2 = BaseAdImpl.k;
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{95, 13, 88, 92, 100, 88, 5, 0, 93, 118, 69, 7, 94, 7, 123, 81, 70, 92, 0, Ascii.NAK, Ascii.DC2, 82, 94, Ascii.DC2, 94, 3, 73, 106, 87, 66, Ascii.DC4, 9, 70, 16, 10, 70}, "3b9821"));
        if (y3Var.f6994a != 0 && y3Var.b == null) {
            z = true;
        }
        sb.append(z);
        m.a(str2, sb.toString());
        T t = y3Var.f6994a;
        if (t == 0 || y3Var.b != null) {
            return;
        }
        this.e.i = (Bitmap) t;
    }
}
