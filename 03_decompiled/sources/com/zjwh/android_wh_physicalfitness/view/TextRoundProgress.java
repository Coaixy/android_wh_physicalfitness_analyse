package com.zjwh.android_wh_physicalfitness.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import com.zjwh.android_wh_physicalfitness.R;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010 \u001a\u00020\nJ\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0015J\u000e\u0010&\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/TextRoundProgress;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mTypedArray", "Landroid/content/res/TypedArray;", "max", "", "numSize", "", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint$delegate", "Lkotlin/Lazy;", NotificationCompat.CATEGORY_PROGRESS, "progressColor", "progressWidth", "roundColor", "roundWidth", "startAngle", "text", "", "textColor", "textShow", "", "textSize", "useCustomFont", "getProgress", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setMax", "setProgress", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextRoundProgress.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextRoundProgress.kt\ncom/zjwh/android_wh_physicalfitness/view/TextRoundProgress\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class TextRoundProgress extends View {

    @NotNull
    private final TypedArray mTypedArray;
    private int max;
    private float numSize;

    /* renamed from: paint$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy paint;
    private int progress;
    private int progressColor;
    private float progressWidth;
    private int roundColor;
    private float roundWidth;
    private int startAngle;

    @Nullable
    private String text;
    private int textColor;
    private boolean textShow;
    private float textSize;
    private boolean useCustomFont;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextRoundProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = LazyKt.lazy(new Function0<Paint>() { // from class: com.zjwh.android_wh_physicalfitness.view.TextRoundProgress$paint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Paint invoke() {
                return new Paint();
            }
        });
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TextRoundProgress);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mTypedArray = obtainStyledAttributes;
        this.text = "质量压缩";
        this.max = 100;
        this.startAngle = 90;
        if (attributeSet != null) {
            init();
        }
    }

    private final Paint getPaint() {
        return (Paint) this.paint.getValue();
    }

    private final void init() {
        TypedArray typedArray = this.mTypedArray;
        this.roundColor = typedArray.getColor(R.styleable.TextRoundProgress_trp_roundColor, SupportMenu.CATEGORY_MASK);
        this.roundWidth = typedArray.getDimension(R.styleable.TextRoundProgress_trp_roundWidth, 5.0f);
        this.progressColor = typedArray.getColor(R.styleable.TextRoundProgress_trp_progressColor, -16711936);
        this.progressWidth = typedArray.getDimension(R.styleable.TextRoundProgress_trp_progressWidth, this.roundWidth);
        String string = typedArray.getString(R.styleable.TextRoundProgress_trp_text);
        Intrinsics.checkNotNull(string);
        this.text = string;
        this.textColor = typedArray.getColor(R.styleable.TextRoundProgress_trp_textColor, -16711936);
        this.textSize = typedArray.getDimension(R.styleable.TextRoundProgress_trp_textSize, 11.0f);
        this.numSize = typedArray.getDimension(R.styleable.TextRoundProgress_trp_numSize, 14.0f);
        this.max = typedArray.getInteger(R.styleable.TextRoundProgress_trp_max, 100);
        this.startAngle = typedArray.getInt(R.styleable.TextRoundProgress_trp_startAngle, 90);
        this.textShow = typedArray.getBoolean(R.styleable.TextRoundProgress_trp_textShow, true);
        this.useCustomFont = typedArray.getBoolean(R.styleable.TextRoundProgress_trp_userCustomFont, false);
        typedArray.recycle();
    }

    public final synchronized int getProgress() {
        return this.progress;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        String str;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth() / 2.0f;
        float f = 2;
        float f2 = width - (this.roundWidth / f);
        getPaint().setStrokeWidth(this.roundWidth);
        getPaint().setColor(this.roundColor);
        getPaint().setAntiAlias(true);
        getPaint().setStyle(Paint.Style.STROKE);
        canvas.drawCircle(width, width, f2, getPaint());
        getPaint().setStrokeWidth(this.progressWidth);
        getPaint().setColor(this.progressColor);
        float f3 = width - f2;
        float f4 = f2 + width;
        canvas.drawArc(new RectF(f3, f3, f4, f4), this.startAngle, (this.progress * 360.0f) / this.max, false, getPaint());
        getPaint().setStrokeWidth(0.0f);
        getPaint().setColor(this.textColor);
        getPaint().setTextSize(this.textSize);
        int i = (int) ((this.progress / this.max) * 100);
        if (!this.textShow || (str = this.text) == null) {
            return;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() <= 0 || i < 0) {
            return;
        }
        float measureText = getPaint().measureText(this.text);
        String str2 = this.text;
        Intrinsics.checkNotNull(str2);
        canvas.drawText(str2, width - (measureText / f), this.textSize + width + 5, getPaint());
        getPaint().setTextSize(this.numSize);
        canvas.drawText(i + "%", width - (getPaint().measureText(i + "%") / f), width, getPaint());
    }

    public final synchronized void setMax(int max) {
        if (max < 0) {
            throw new IllegalArgumentException("max not less than 0");
        }
        this.max = max;
    }

    public final synchronized void setProgress(int progress) {
        try {
            if (progress < 0) {
                throw new IllegalArgumentException("progress not less than 0");
            }
            int i = this.max;
            if (progress > i) {
                this.progress = i;
            }
            this.progress = progress;
            postInvalidate();
        } catch (Throwable th) {
            throw th;
        }
    }
}
