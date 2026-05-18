package com.zjwh.android_wh_physicalfitness.view.running;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.CountDownTimer;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.running.RunningButtonView;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001`B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010C\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$H\u0002J\u0018\u0010G\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$H\u0002J\u0018\u0010H\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$H\u0002J\u0018\u0010I\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$H\u0002J\u0018\u0010J\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020$H\u0002J(\u0010K\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020$H\u0002J(\u0010O\u001a\u0002052\u0006\u0010D\u001a\u00020E2\u0006\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020$H\u0002J\b\u0010P\u001a\u000205H\u0014J\u0010\u0010Q\u001a\u0002052\u0006\u0010D\u001a\u00020EH\u0014J\u0018\u0010R\u001a\u0002052\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u0007H\u0014J\u000e\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020WJ\u0014\u0010X\u001a\u0002052\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020504J\b\u0010Z\u001a\u000205H\u0002J\b\u0010[\u001a\u000205H\u0002J\b\u0010\\\u001a\u000205H\u0002J\b\u0010]\u001a\u000205H\u0002J\b\u0010^\u001a\u000205H\u0002J\b\u0010_\u001a\u000205H\u0002R$\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020$@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010,\u001a\u00020$2\u0006\u0010\t\u001a\u00020$@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010'\"\u0004\b.\u0010)R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00103\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010?\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u001e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010!\"\u0004\bA\u0010#R\u000e\u0010B\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006a"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/running/RunningButtonView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "value", "buttonHeight", "getButtonHeight", "()I", "setButtonHeight", "(I)V", "Lcom/zjwh/android_wh_physicalfitness/view/running/RunningButtonView$ButtonState;", "buttonState", "getButtonState", "()Lcom/zjwh/android_wh_physicalfitness/view/running/RunningButtonView$ButtonState;", "setButtonState", "(Lcom/zjwh/android_wh_physicalfitness/view/running/RunningButtonView$ButtonState;)V", "buttonWidth", "getButtonWidth", "setButtonWidth", "colorGray", "colorGrayAlpha", "colorGreen", "colorTextDark", "colorTextGray", "colorWhite", "", "frozenTimeText", "getFrozenTimeText", "()Ljava/lang/String;", "setFrozenTimeText", "(Ljava/lang/String;)V", "", "iconLoadingSpacing", "getIconLoadingSpacing", "()F", "setIconLoadingSpacing", "(F)V", "iconPaint", "Landroid/graphics/Paint;", "iconTextSpacing", "getIconTextSpacing", "setIconTextSpacing", "loadingAnimator", "Landroid/animation/ValueAnimator;", "loadingIcon", "Landroid/graphics/drawable/Drawable;", "onClickListener", "Lkotlin/Function0;", "", "getOnClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnClickListener", "(Lkotlin/jvm/functions/Function0;)V", "paint", "rectF", "Landroid/graphics/RectF;", "rotationAngle", "runningIcon", "text", "getText", "setText", "textPaint", "drawDisabledState", "canvas", "Landroid/graphics/Canvas;", "cornerRadius", "drawFrozenState", "drawLoadingState", "drawNormalState", "drawOutOfAreaState", "drawSimpleLoadingIcon", "x", "y", OapsKey.KEY_SIZE, "drawSimpleRunningIcon", "onDetachedFromWindow", "onDraw", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setFrozenTime", "millisInFuture", "", "setOnButtonClickListener", br.f.s, "setupClickListener", "setupIcons", "setupPaints", "startLoadingAnimation", "stopLoadingAnimation", "updateStateUI", "ButtonState", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunningButtonView extends View {
    private int buttonHeight;

    @NotNull
    private ButtonState buttonState;
    private int buttonWidth;
    private final int colorGray;
    private final int colorGrayAlpha;
    private final int colorGreen;
    private final int colorTextDark;
    private final int colorTextGray;
    private final int colorWhite;

    @NotNull
    private String frozenTimeText;
    private float iconLoadingSpacing;

    @NotNull
    private final Paint iconPaint;
    private float iconTextSpacing;

    @Nullable
    private ValueAnimator loadingAnimator;

    @Nullable
    private Drawable loadingIcon;

    @Nullable
    private Function0<Unit> onClickListener;

    @NotNull
    private final Paint paint;

    @NotNull
    private final RectF rectF;
    private float rotationAngle;

    @Nullable
    private Drawable runningIcon;

    @NotNull
    private String text;

    @NotNull
    private final Paint textPaint;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/running/RunningButtonView$ButtonState;", "", "(Ljava/lang/String;I)V", "FROZEN", "NORMAL", "LOADING", "DISABLED", "OUT_OF_AREA", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class ButtonState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonState[] $VALUES;
        public static final ButtonState FROZEN = new ButtonState("FROZEN", 0);
        public static final ButtonState NORMAL = new ButtonState("NORMAL", 1);
        public static final ButtonState LOADING = new ButtonState("LOADING", 2);
        public static final ButtonState DISABLED = new ButtonState("DISABLED", 3);
        public static final ButtonState OUT_OF_AREA = new ButtonState("OUT_OF_AREA", 4);

        private static final /* synthetic */ ButtonState[] $values() {
            return new ButtonState[]{FROZEN, NORMAL, LOADING, DISABLED, OUT_OF_AREA};
        }

        static {
            ButtonState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ButtonState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<ButtonState> getEntries() {
            return $ENTRIES;
        }

        public static ButtonState valueOf(String str) {
            return (ButtonState) Enum.valueOf(ButtonState.class, str);
        }

        public static ButtonState[] values() {
            return (ButtonState[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ButtonState.values().length];
            try {
                iArr[ButtonState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ButtonState.FROZEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ButtonState.NORMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ButtonState.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ButtonState.OUT_OF_AREA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RunningButtonView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void drawDisabledState(Canvas canvas, float cornerRadius) {
        Unit unit;
        this.paint.setColor(this.colorGrayAlpha);
        canvas.drawRoundRect(this.rectF, cornerRadius, cornerRadius, this.paint);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_24);
        float width = ((getWidth() / 2) - dimensionPixelSize) - this.iconTextSpacing;
        int height = (getHeight() - dimensionPixelSize) / 2;
        Drawable drawable = this.runningIcon;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, this.colorTextGray);
            drawable.setBounds((int) width, height, (int) (dimensionPixelSize + width), height + dimensionPixelSize);
            drawable.draw(canvas);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.paint.setColor(this.colorTextGray);
            drawSimpleRunningIcon(canvas, width, height, dimensionPixelSize);
        }
        this.textPaint.setColor(this.colorTextGray);
        this.textPaint.setTextSize(getResources().getDimension(R.dimen.sp_18));
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText("去跑步", (getWidth() / 2.0f) + this.iconTextSpacing, (getHeight() / 2.0f) + (this.textPaint.getTextSize() / 3), this.textPaint);
    }

    private final void drawFrozenState(Canvas canvas, float cornerRadius) {
        this.paint.setColor(this.colorGrayAlpha);
        canvas.drawRoundRect(this.rectF, cornerRadius, cornerRadius, this.paint);
        this.textPaint.setColor(this.colorTextGray);
        this.textPaint.setTextSize(18 * getResources().getDisplayMetrics().scaledDensity);
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        float height = getHeight() / 2.0f;
        canvas.drawText("跑步冻结", getWidth() / 2.0f, height - (8 * getResources().getDisplayMetrics().density), this.textPaint);
        this.textPaint.setTextSize(14 * getResources().getDisplayMetrics().scaledDensity);
        this.textPaint.setTypeface(Typeface.DEFAULT);
        canvas.drawText(this.frozenTimeText, getWidth() / 2.0f, height + (12 * getResources().getDisplayMetrics().density), this.textPaint);
    }

    private final void drawLoadingState(Canvas canvas, float cornerRadius) {
        Unit unit;
        this.paint.setColor(ContextCompat.getColor(getContext(), this.colorGreen));
        canvas.drawRoundRect(this.rectF, cornerRadius, cornerRadius, this.paint);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dp_20);
        float width = ((getWidth() / 2) - dimensionPixelSize) - this.iconLoadingSpacing;
        int height = (getHeight() - dimensionPixelSize) / 2;
        canvas.save();
        float f = dimensionPixelSize;
        float f2 = f / 2.0f;
        float f3 = height;
        canvas.rotate(this.rotationAngle, width + f2, f2 + f3);
        Drawable drawable = this.loadingIcon;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, this.colorWhite);
            drawable.setBounds((int) width, height, (int) (width + f), dimensionPixelSize + height);
            drawable.draw(canvas);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            drawSimpleLoadingIcon(canvas, width, f3, f);
        }
        canvas.restore();
        this.textPaint.setColor(Color.argb(153, Color.red(this.colorTextDark), Color.green(this.colorTextDark), Color.blue(this.colorTextDark)));
        this.textPaint.setTextSize(getResources().getDimension(R.dimen.sp_18));
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText("获取GPS信号中", (getWidth() / 2.0f) + this.iconTextSpacing, (getHeight() / 2.0f) + (this.textPaint.getTextSize() / 3), this.textPaint);
    }

    private final void drawNormalState(Canvas canvas, float cornerRadius) {
        Unit unit;
        this.paint.setColor(ContextCompat.getColor(getContext(), this.colorGreen));
        canvas.drawRoundRect(this.rectF, cornerRadius, cornerRadius, this.paint);
        int i = (int) (24 * getResources().getDisplayMetrics().density);
        float width = ((getWidth() / 2) - i) - this.iconTextSpacing;
        int height = (getHeight() - i) / 2;
        Drawable drawable = this.runningIcon;
        if (drawable != null) {
            DrawableCompat.setTint(drawable, this.colorWhite);
            drawable.setBounds((int) width, height, (int) (i + width), height + i);
            drawable.draw(canvas);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            drawSimpleRunningIcon(canvas, width, height, i);
        }
        this.textPaint.setColor(this.colorWhite);
        this.textPaint.setTextSize(getResources().getDimension(R.dimen.sp_18));
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText(this.text, (getWidth() / 2.0f) + this.iconTextSpacing, (getHeight() / 2.0f) + (this.textPaint.getTextSize() / 3), this.textPaint);
    }

    private final void drawOutOfAreaState(Canvas canvas, float cornerRadius) {
        this.paint.setColor(this.colorGrayAlpha);
        canvas.drawRoundRect(this.rectF, cornerRadius, cornerRadius, this.paint);
        this.textPaint.setColor(this.colorTextGray);
        this.textPaint.setTextSize(18 * getResources().getDisplayMetrics().scaledDensity);
        this.textPaint.setTypeface(Typeface.DEFAULT_BOLD);
        canvas.drawText("不在有效区域内", getWidth() / 2.0f, (getHeight() / 2.0f) + (this.textPaint.getTextSize() / 3), this.textPaint);
    }

    private final void drawSimpleLoadingIcon(Canvas canvas, float x, float y, float size) {
        this.paint.setColor(this.colorWhite);
        this.paint.setStyle(Paint.Style.STROKE);
        float f = 2;
        this.paint.setStrokeWidth(getResources().getDisplayMetrics().density * f);
        float f2 = size / f;
        float f3 = x + f2;
        float f4 = y + f2;
        float f5 = size / 3;
        canvas.drawArc(new RectF(f3 - f5, f4 - f5, f3 + f5, f4 + f5), 0.0f, 270.0f, false, this.paint);
    }

    private final void drawSimpleRunningIcon(Canvas canvas, float x, float y, float size) {
        this.paint.setColor(this.buttonState == ButtonState.NORMAL ? this.colorWhite : this.colorTextGray);
        this.paint.setStyle(Paint.Style.FILL);
        float f = size / 2;
        float f2 = x + f;
        float f3 = y + f;
        float f4 = size / 3;
        canvas.drawCircle(f2, f3 - f4, size / 8, this.paint);
        float f5 = size / 6;
        float f6 = f3 + f5;
        canvas.drawLine(f2, f3 - f5, f2, f6, this.paint);
        float f7 = size / 12;
        float f8 = f3 - f7;
        float f9 = size / 4;
        canvas.drawLine(f2, f8, f2 + f9, f3, this.paint);
        canvas.drawLine(f2, f8, f2 - f5, f3 + f7, this.paint);
        canvas.drawLine(f2, f6, f2 + f5, f3 + f4, this.paint);
        canvas.drawLine(f2, f6, f2 - f9, f3 + f9, this.paint);
    }

    private final void setupClickListener() {
        setOnClickListener(new View.OnClickListener() { // from class: cr0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RunningButtonView.setupClickListener$lambda$0(RunningButtonView.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupClickListener$lambda$0(RunningButtonView this$0, View view) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.buttonState != ButtonState.NORMAL || (function0 = this$0.onClickListener) == null) {
            return;
        }
        function0.invoke();
    }

    private final void setupIcons() {
        try {
            this.runningIcon = ContextCompat.getDrawable(getContext(), R.drawable.ic_sport_start);
            this.loadingIcon = ContextCompat.getDrawable(getContext(), R.drawable.ic_loading_dots);
        } catch (Exception unused) {
        }
    }

    private final void setupPaints() {
        this.paint.setAntiAlias(true);
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.iconPaint.setAntiAlias(true);
    }

    private final void startLoadingAnimation() {
        ValueAnimator valueAnimator = this.loadingAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dr0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RunningButtonView.startLoadingAnimation$lambda$2$lambda$1(RunningButtonView.this, valueAnimator2);
            }
        });
        ofFloat.start();
        this.loadingAnimator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startLoadingAnimation$lambda$2$lambda$1(RunningButtonView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.rotationAngle = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    private final void stopLoadingAnimation() {
        ValueAnimator valueAnimator = this.loadingAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.rotationAngle = 0.0f;
    }

    private final void updateStateUI() {
        if (WhenMappings.$EnumSwitchMapping$0[this.buttonState.ordinal()] == 1) {
            startLoadingAnimation();
        } else {
            stopLoadingAnimation();
        }
    }

    public final int getButtonHeight() {
        return this.buttonHeight;
    }

    @NotNull
    public final ButtonState getButtonState() {
        return this.buttonState;
    }

    public final int getButtonWidth() {
        return this.buttonWidth;
    }

    @NotNull
    public final String getFrozenTimeText() {
        return this.frozenTimeText;
    }

    public final float getIconLoadingSpacing() {
        return this.iconLoadingSpacing;
    }

    public final float getIconTextSpacing() {
        return this.iconTextSpacing;
    }

    @Nullable
    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopLoadingAnimation();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float dimension = getResources().getDimension(R.dimen.dp_30);
        this.rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        int i = WhenMappings.$EnumSwitchMapping$0[this.buttonState.ordinal()];
        if (i == 1) {
            drawLoadingState(canvas, dimension);
            return;
        }
        if (i == 2) {
            drawFrozenState(canvas, dimension);
            return;
        }
        if (i == 3) {
            drawNormalState(canvas, dimension);
        } else if (i == 4) {
            drawDisabledState(canvas, dimension);
        } else {
            if (i != 5) {
                return;
            }
            drawOutOfAreaState(canvas, dimension);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        setMeasuredDimension(this.buttonWidth, this.buttonHeight);
    }

    public final void setButtonHeight(int i) {
        this.buttonHeight = i;
        requestLayout();
    }

    public final void setButtonState(@NotNull ButtonState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.buttonState = value;
        updateStateUI();
        invalidate();
    }

    public final void setButtonWidth(int i) {
        this.buttonWidth = i;
        requestLayout();
    }

    public final void setFrozenTime(long millisInFuture) {
        final long j = millisInFuture * 1000;
        new CountDownTimer(j) { // from class: com.zjwh.android_wh_physicalfitness.view.running.RunningButtonView$setFrozenTime$downTimer$1
            @Override // android.os.CountDownTimer
            public void onFinish() {
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                long j2 = 86400000;
                long j3 = millisUntilFinished / j2;
                long j4 = 3600000;
                long j5 = (millisUntilFinished % j2) / j4;
                long j6 = 60000;
                long j7 = (millisUntilFinished % j4) / j6;
                long j8 = (millisUntilFinished % j6) / 1000;
                String str = "";
                if (j3 > 0) {
                    str = "" + j3 + " 天";
                }
                if (j5 > 0) {
                    if (str.length() > 0) {
                        str = str + PPSLabelView.Code;
                    }
                    str = str + j5 + " 时";
                }
                if (j7 > 0) {
                    if (str.length() > 0) {
                        str = str + PPSLabelView.Code;
                    }
                    str = str + j7 + " 分";
                }
                if (j8 > 0) {
                    if (str.length() > 0) {
                        str = str + PPSLabelView.Code;
                    }
                    str = str + j8 + " 秒";
                }
                RunningButtonView.this.setFrozenTimeText(AppExtendKt.setTextSpan(str + " 后解冻", AppExtendKt.go(TuplesKt.to(0, Integer.valueOf(r11.length() - 3)), new ForegroundColorSpan(AppExtendKt.toResourceColor(R.color.color_warning)))).toString());
            }
        }.start();
    }

    public final void setFrozenTimeText(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.frozenTimeText = value;
        if (this.buttonState == ButtonState.FROZEN) {
            invalidate();
        }
    }

    public final void setIconLoadingSpacing(float f) {
        this.iconLoadingSpacing = f;
        invalidate();
    }

    public final void setIconTextSpacing(float f) {
        this.iconTextSpacing = f;
        invalidate();
    }

    public final void setOnButtonClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onClickListener = listener;
    }

    public final void setOnClickListener(@Nullable Function0<Unit> function0) {
        this.onClickListener = function0;
    }

    public final void setText(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.text = value;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RunningButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RunningButtonView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RunningButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.buttonState = ButtonState.DISABLED;
        this.frozenTimeText = "";
        this.buttonWidth = getResources().getDimensionPixelSize(R.dimen.dp_180);
        this.buttonHeight = getResources().getDimensionPixelSize(R.dimen.dp_48);
        this.iconTextSpacing = getResources().getDimension(R.dimen.sp_14);
        this.iconLoadingSpacing = getResources().getDimension(R.dimen.dp_50);
        this.text = "去跑步";
        this.colorGreen = R.color.color_primary;
        this.colorGray = Color.parseColor("#B5B5B5");
        this.colorGrayAlpha = Color.parseColor("#4DB5B5B5");
        this.colorWhite = Color.parseColor("#FFFFFF");
        this.colorTextGray = Color.parseColor("#999999");
        this.colorTextDark = Color.parseColor("#1C235C");
        this.paint = new Paint(1);
        this.textPaint = new Paint(1);
        this.iconPaint = new Paint(1);
        this.rectF = new RectF();
        setupPaints();
        setupIcons();
        setupClickListener();
        updateStateUI();
    }
}
