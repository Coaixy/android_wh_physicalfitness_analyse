package com.jd.ad.sdk.jad_mv;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_an extends Paint {
    public jad_an() {
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }

    public jad_an(int i) {
        super(i);
    }

    public jad_an(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public jad_an(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }
}
