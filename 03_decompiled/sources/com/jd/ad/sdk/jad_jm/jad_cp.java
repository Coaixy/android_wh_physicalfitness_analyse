package com.jd.ad.sdk.jad_jm;

import com.baidu.mobads.sdk.internal.cn;
import java.io.Closeable;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jad_cp {
    public static final /* synthetic */ int jad_an = 0;

    public class jad_an extends ThreadLocal<DecimalFormat> {
        @Override // java.lang.ThreadLocal
        public DecimalFormat initialValue() {
            try {
                DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(Locale.ENGLISH);
                decimalFormat.applyPattern(cn.d);
                return decimalFormat;
            } catch (Exception unused) {
                return new DecimalFormat(cn.d);
            }
        }
    }

    static {
        new jad_an();
    }

    public static void jad_an(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
