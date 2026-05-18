package com.hihonor.adsdk.common.f;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class b0 {
    private static final String hnadsa = "ToastUtil";
    private static final int hnadsb = 1000;
    private static long hnadsc = -1;

    public class a implements Runnable {
        final /* synthetic */ Context hnadsd;
        final /* synthetic */ CharSequence hnadse;
        final /* synthetic */ int hnadsf;

        public a(Context context, CharSequence charSequence, int i) {
            this.hnadsd = context;
            this.hnadse = charSequence;
            this.hnadsf = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(this.hnadsd, this.hnadse, this.hnadsf).show();
        }
    }

    public static void hnadsa(@NonNull String str) {
        hnadsa(str, 1);
    }

    public static void hnadsb(@NonNull String str) {
        hnadsa(str, 0);
    }

    public static void hnadsc(@StringRes int i) {
        hnadsa(i, 0);
    }

    public static void hnadsa(@StringRes int i) {
        hnadsa(i, 1);
    }

    public static void hnadsb(@StringRes int i) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - hnadsc > 1000) {
            hnadsc = currentTimeMillis;
            hnadsa(i, 0);
        }
    }

    private static void hnadsa(@StringRes int i, int i2) {
        Context hnadsb2 = com.hihonor.adsdk.common.a.hnadsa().hnadsb();
        if (hnadsb2 == null) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "realShowToast, context is null, can not be displayed messageId", new Object[0]);
        } else {
            hnadsa(hnadsb2.getResources().getText(i), i2);
        }
    }

    private static void hnadsa(@NonNull CharSequence charSequence, int i) {
        Context hnadsb2 = com.hihonor.adsdk.common.a.hnadsa().hnadsb();
        if (hnadsb2 == null) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "realShowToast, context is null, can not be displayed text", new Object[0]);
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            com.hihonor.adsdk.common.b.b.hnadsb(hnadsa, "realShowToast, text is isEmpty, can not be displayed text", new Object[0]);
        } else if (a0.hnadsd()) {
            Toast.makeText(hnadsb2, charSequence, i).show();
        } else {
            a0.hnadsc(new a(hnadsb2, charSequence, i));
        }
    }
}
