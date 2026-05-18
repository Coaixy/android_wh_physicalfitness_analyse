package com.miui.zeus.mimo.sdk;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class w5 extends ReplacementSpan {

    /* renamed from: a, reason: collision with root package name */
    public int f6980a;

    public w5(int i) {
        this.f6980a = i;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        int i6 = this.f6980a;
        if (i6 != -1) {
            textPaint.setTextSize(i6 * textPaint.density);
        }
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        canvas.drawText(charSequence, i, i2, f, i4 - (((((fontMetricsInt.ascent + i4) + i4) + fontMetricsInt.descent) / 2) - ((i3 + i5) / 2)), textPaint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        TextPaint textPaint = new TextPaint(paint);
        int i3 = this.f6980a;
        if (i3 != -1) {
            textPaint.setTextSize(i3 * textPaint.density);
        }
        return (int) textPaint.measureText(charSequence, i, i2);
    }
}
