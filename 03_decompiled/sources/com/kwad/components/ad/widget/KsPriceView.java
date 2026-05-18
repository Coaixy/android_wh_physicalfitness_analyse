package com.kwad.components.ad.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.components.core.widget.d;
import com.kwad.components.core.widget.e;
import com.kwad.sdk.R;
import com.kwad.sdk.core.d.c;

@SuppressLint({"AppCompatCustomView"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KsPriceView extends TextView implements d {
    private static String NE = "¥%s 到手约 ¥%s";
    private static String NF = "¥%s  ¥%s";
    private static String NG = "¥%s";
    private a ND;
    private String NH;
    private String NI;
    private boolean NJ;

    public static class a {
        private int NK;
        private int NL;
        private int NM;
        private int NN;
        private int NO;
        private int NP;

        public final a au(int i) {
            this.NL = i;
            return this;
        }

        public final a av(int i) {
            this.NO = i;
            return this;
        }

        public final a aw(int i) {
            this.NP = i;
            return this;
        }

        public final int oh() {
            return this.NM;
        }

        public final int oi() {
            return this.NO;
        }

        public final int oj() {
            return this.NN;
        }

        public final int ok() {
            return this.NP;
        }

        public final int ol() {
            return this.NK;
        }

        public final int om() {
            return this.NL;
        }
    }

    public KsPriceView(Context context) {
        super(context);
        this.ND = new a();
        A(context);
    }

    private void A(Context context) {
        setMaxLines(1);
        this.ND.NM = context.getResources().getColor(R.color.ksad_reward_main_color);
        this.ND.NN = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_price_size);
        this.ND.NO = context.getResources().getColor(R.color.ksad_reward_original_price);
        this.ND.NP = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_original_price_size);
        this.ND.NK = context.getResources().getColor(R.color.ksad_reward_main_color);
        this.ND.NL = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_order_price_size);
    }

    @Nullable
    private static SpannableString a(String str, @Nullable String str2, boolean z, a aVar) {
        String format;
        if (str2 == null) {
            format = String.format(NG, str);
        } else {
            format = String.format(z ? NF : NE, str, str2);
        }
        SpannableString spannableString = new SpannableString(format);
        if (format.startsWith("¥")) {
            spannableString.setSpan(new ForegroundColorSpan(aVar.ol()), 0, 1, 17);
            spannableString.setSpan(new AbsoluteSizeSpan(aVar.om()), 0, 1, 17);
        }
        int indexOf = format.indexOf(str);
        if (indexOf < 0) {
            return null;
        }
        int length = str.length() + indexOf;
        spannableString.setSpan(new ForegroundColorSpan(aVar.oh()), indexOf, length, 18);
        spannableString.setSpan(new AbsoluteSizeSpan(aVar.oj()), indexOf, length, 18);
        if (str2 != null) {
            int lastIndexOf = format.lastIndexOf(str2) - 1;
            int length2 = str2.length() + 1 + lastIndexOf;
            spannableString.setSpan(new ForegroundColorSpan(aVar.oi()), lastIndexOf, length2, 18);
            spannableString.setSpan(new AbsoluteSizeSpan(aVar.ok()), lastIndexOf, length2, 18);
            spannableString.setSpan(new StrikethroughSpan(), lastIndexOf, length2, 18);
        }
        return spannableString;
    }

    public final void d(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        this.NH = str;
        this.NI = str2;
        this.NJ = z;
        SpannableString spannableString = null;
        if (TextUtils.isEmpty(str2)) {
            this.NI = null;
        }
        if (str != null && str.startsWith("¥")) {
            str = str.replaceFirst("¥", "");
        }
        setTextColor(this.ND.oh());
        try {
            spannableString = a(str, this.NI, z, this.ND);
        } catch (Exception e) {
            c.printStackTraceOnly(e);
        }
        if (spannableString != null) {
            setText(spannableString);
        }
    }

    @NonNull
    public a getConfig() {
        return this.ND;
    }

    public final void h(String str, String str2) {
        d(str, str2, false);
    }

    public KsPriceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ND = new a();
        A(context);
    }

    public KsPriceView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ND = new a();
        A(context);
    }

    @RequiresApi(api = 21)
    public KsPriceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.ND = new a();
        A(context);
    }

    @Override // com.kwad.components.core.widget.d
    public final void a(e eVar) {
        this.ND.NM = eVar.zW();
        d(this.NH, this.NI, this.NJ);
    }
}
