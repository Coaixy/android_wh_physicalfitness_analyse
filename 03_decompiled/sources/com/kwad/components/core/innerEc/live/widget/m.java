package com.kwad.components.core.innerEc.live.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class m {

    @NonNull
    private final SpannableStringBuilder ZF;
    private boolean ZG = true;
    private Context mContext;

    public static class a {

        @ColorInt
        private int EY;

        @NonNull
        private CharSequence ZJ;

        @ColorInt
        private int ZK;
        private int ZL;
        private boolean ZM;
        private Typeface ZN;
        private View.OnClickListener ZO;
        private Context mContext;

        public a(@NonNull CharSequence charSequence, Context context) {
            this.ZJ = charSequence;
            this.mContext = context;
        }

        private a bb(@ColorInt int i) {
            this.ZK = i;
            return this;
        }

        private a bd(@ColorInt int i) {
            this.EY = i;
            return this;
        }

        public final a ba(@ColorRes int i) {
            bb(ContextCompat.getColor(this.mContext, i));
            return this;
        }

        public final a bc(@ColorRes int i) {
            if (i != 0) {
                bd(ContextCompat.getColor(this.mContext, i));
            }
            return this;
        }

        public final int length() {
            return this.ZJ.length();
        }
    }

    public m(Context context, @Nullable SpannableStringBuilder spannableStringBuilder) {
        this.ZF = spannableStringBuilder;
        this.mContext = context;
    }

    private m b(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return this;
        }
        this.ZF.append(charSequence);
        return this;
    }

    private int length() {
        return this.ZF.length();
    }

    public final m a(@Nullable final a aVar) {
        if (aVar != null && !TextUtils.isEmpty(aVar.ZJ)) {
            b(aVar.ZJ);
            int length = length();
            int length2 = length - aVar.length();
            if (aVar.ZK != 0) {
                a(new ForegroundColorSpan(aVar.ZK) { // from class: com.kwad.components.core.innerEc.live.widget.m.1
                    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(@NonNull TextPaint textPaint) {
                        super.updateDrawState(textPaint);
                        if (aVar.ZM) {
                            textPaint.setFakeBoldText(true);
                        }
                        if (aVar.ZN != null) {
                            textPaint.setTypeface(aVar.ZN);
                        }
                    }
                }, length2, length);
            }
            if (aVar.EY != 0) {
                o oVar = new o(3.0f, 0.0f, 3.0f, aVar.EY);
                oVar.aO(true);
                a(oVar, length2, length);
            }
            if (aVar.ZL > 0) {
                a(new AbsoluteSizeSpan(aVar.ZL), length2, length);
            }
            if (aVar.ZO != null) {
                a(new n(aVar.ZO), length2, length);
            }
        }
        return this;
    }

    public final SpannableStringBuilder th() {
        return this.ZF;
    }

    private m a(Object obj, int i, int i2) {
        this.ZF.setSpan(obj, i, i2, 33);
        return this;
    }
}
