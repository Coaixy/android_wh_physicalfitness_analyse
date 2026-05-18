package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.view.SmartMarqueeTextView;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 C2\u00020\u0001:\u0001CB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0002J\b\u0010#\u001a\u00020!H\u0002J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0007J\b\u0010&\u001a\u00020!H\u0002J\b\u0010'\u001a\u00020!H\u0002J\b\u0010(\u001a\u00020\u0011H\u0016J\u0006\u0010)\u001a\u00020\u0011J\b\u0010*\u001a\u00020!H\u0014J\b\u0010+\u001a\u00020!H\u0014J(\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0007H\u0014J\u0018\u00101\u001a\u00020!2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0007H\u0014J\u0012\u00105\u001a\u00020!2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u00106\u001a\u00020!J\u000e\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u0017J\b\u00109\u001a\u00020!H\u0002J\u000e\u0010:\u001a\u00020!2\u0006\u0010;\u001a\u00020\u0007J\u000e\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020\u0011J\u001c\u0010>\u001a\u00020!2\b\u0010?\u001a\u0004\u0018\u00010@2\b\u0010A\u001a\u0004\u0018\u00010BH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/SmartMarqueeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "CHECK_INTERVAL", "", "mCheckRunnable", "Ljava/lang/Runnable;", "mGhostOffsetField", "Ljava/lang/reflect/Field;", "mGhostStartField", "mIsMarqueeActive", "", "mLastAvailableWidth", "mLastCheckTime", "mLastText", "", "mLastTextWidth", "", "mMarqueeClass", "Ljava/lang/Class;", "mMarqueeField", "mMarqueeGap", "mMarqueeSpeed", "mMaxFadeScrollField", "mMaxScrollField", "mSmartMarqueeEnabled", "checkAndUpdateMarquee", "", "disableMarquee", "enableMarquee", "getMarqueeGap", "getMarqueeSpeed", "initBasicSettings", "initReflectionFields", "isFocused", "isSmartMarqueeEnabled", "onAttachedToWindow", "onDetachedFromWindow", "onSizeChanged", IAdInterListener.AdReqParam.WIDTH, "h", "oldw", "oldh", "onVisibilityChanged", "changedView", "Landroid/view/View;", RemoteMessageConst.Notification.VISIBILITY, "parseAttributes", "refreshMarquee", "setMarqueeGap", "gap", "setMarqueeGapByReflection", "setMarqueeSpeed", "speed", "setSmartMarqueeEnabled", "enabled", "setText", "text", "", "type", "Landroid/widget/TextView$BufferType;", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SmartMarqueeTextView extends AppCompatTextView {
    private static final float DEFAULT_MARQUEE_GAP = 20.0f;
    private static final int DEFAULT_MARQUEE_SPEED = 30;

    @NotNull
    private static final String TAG = "SmartMarqueeTextView";
    private final long CHECK_INTERVAL;

    @NotNull
    private final Runnable mCheckRunnable;

    @Nullable
    private Field mGhostOffsetField;

    @Nullable
    private Field mGhostStartField;
    private boolean mIsMarqueeActive;
    private int mLastAvailableWidth;
    private long mLastCheckTime;

    @Nullable
    private String mLastText;
    private float mLastTextWidth;

    @Nullable
    private Class<?> mMarqueeClass;

    @Nullable
    private Field mMarqueeField;
    private float mMarqueeGap;
    private int mMarqueeSpeed;

    @Nullable
    private Field mMaxFadeScrollField;

    @Nullable
    private Field mMaxScrollField;
    private boolean mSmartMarqueeEnabled;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartMarqueeTextView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void checkAndUpdateMarquee() {
        CharSequence text;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.mLastCheckTime < this.CHECK_INTERVAL) {
            return;
        }
        this.mLastCheckTime = currentTimeMillis;
        if (!this.mSmartMarqueeEnabled) {
            disableMarquee();
            return;
        }
        if (getWidth() == 0 || (text = getText()) == null || text.length() == 0) {
            return;
        }
        String obj = getText().toString();
        int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float f = this.mLastTextWidth;
        if (!Intrinsics.areEqual(obj, this.mLastText) || width != this.mLastAvailableWidth) {
            f = getPaint().measureText(obj);
            this.mLastText = obj;
            this.mLastTextWidth = f;
            this.mLastAvailableWidth = width;
        }
        if (f > width) {
            enableMarquee();
        } else {
            disableMarquee();
        }
    }

    private final void disableMarquee() {
        if (this.mIsMarqueeActive) {
            this.mIsMarqueeActive = false;
            setEllipsize(null);
            setMarqueeRepeatLimit(0);
            clearFocus();
        }
    }

    private final void enableMarquee() {
        if (this.mIsMarqueeActive) {
            return;
        }
        this.mIsMarqueeActive = true;
        setEllipsize(TextUtils.TruncateAt.MARQUEE);
        setMarqueeRepeatLimit(-1);
        try {
            setMarqueeGapByReflection();
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("设置跑马灯间距失败: ");
            sb.append(message);
        }
        requestFocus();
    }

    private final void initBasicSettings() {
        setSingleLine();
        setHorizontallyScrolling(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        initReflectionFields();
    }

    private final void initReflectionFields() {
        try {
            Class<?>[] declaredClasses = TextView.class.getDeclaredClasses();
            Intrinsics.checkNotNull(declaredClasses);
            int length = declaredClasses.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Class<?> cls = declaredClasses[i];
                if (Intrinsics.areEqual("Marquee", cls.getSimpleName())) {
                    this.mMarqueeClass = cls;
                    break;
                }
                i++;
            }
            if (this.mMarqueeClass != null) {
                Field declaredField = TextView.class.getDeclaredField("mMarquee");
                this.mMarqueeField = declaredField;
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                Class<?> cls2 = this.mMarqueeClass;
                Intrinsics.checkNotNull(cls2);
                Field declaredField2 = cls2.getDeclaredField("mGhostStart");
                this.mGhostStartField = declaredField2;
                if (declaredField2 != null) {
                    declaredField2.setAccessible(true);
                }
                Class<?> cls3 = this.mMarqueeClass;
                Intrinsics.checkNotNull(cls3);
                Field declaredField3 = cls3.getDeclaredField("mMaxScroll");
                this.mMaxScrollField = declaredField3;
                if (declaredField3 != null) {
                    declaredField3.setAccessible(true);
                }
                Class<?> cls4 = this.mMarqueeClass;
                Intrinsics.checkNotNull(cls4);
                Field declaredField4 = cls4.getDeclaredField("mGhostOffset");
                this.mGhostOffsetField = declaredField4;
                if (declaredField4 != null) {
                    declaredField4.setAccessible(true);
                }
                Class<?> cls5 = this.mMarqueeClass;
                Intrinsics.checkNotNull(cls5);
                Field declaredField5 = cls5.getDeclaredField("mMaxFadeScroll");
                this.mMaxFadeScrollField = declaredField5;
                if (declaredField5 == null) {
                    return;
                }
                declaredField5.setAccessible(true);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("初始化反射字段失败: ");
            sb.append(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mCheckRunnable$lambda$0(SmartMarqueeTextView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.checkAndUpdateMarquee();
    }

    private final void parseAttributes(AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.SmartMarqueeTextView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            this.mSmartMarqueeEnabled = obtainStyledAttributes.getBoolean(R.styleable.SmartMarqueeTextView_smartMarqueeEnabled, true);
            this.mMarqueeGap = obtainStyledAttributes.getDimension(R.styleable.SmartMarqueeTextView_marqueeGap, 20.0f);
            this.mMarqueeSpeed = obtainStyledAttributes.getInteger(R.styleable.SmartMarqueeTextView_marqueeSpeed, 30);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    private final void setMarqueeGapByReflection() {
        try {
            Field field = this.mMarqueeField;
            if (field != null && this.mMarqueeClass != null) {
                Intrinsics.checkNotNull(field);
                Object obj = field.get(this);
                if (obj == null || getLayout() == null) {
                    return;
                }
                int width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
                float lineWidth = getLayout().getLineWidth(0);
                float f = this.mMarqueeGap;
                float f2 = width;
                float f3 = (lineWidth - f2) + f;
                float f4 = f2 + f3;
                float f5 = f + lineWidth;
                float f6 = f3 + lineWidth + lineWidth;
                Field field2 = this.mGhostStartField;
                if (field2 != null) {
                    field2.set(obj, Float.valueOf(f3));
                }
                Field field3 = this.mMaxScrollField;
                if (field3 != null) {
                    field3.set(obj, Float.valueOf(f4));
                }
                Field field4 = this.mGhostOffsetField;
                if (field4 != null) {
                    field4.set(obj, Float.valueOf(f5));
                }
                Field field5 = this.mMaxFadeScrollField;
                if (field5 != null) {
                    field5.set(obj, Float.valueOf(f6));
                }
            }
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("反射设置跑马灯参数失败: ");
            sb.append(message);
        }
    }

    /* renamed from: getMarqueeGap, reason: from getter */
    public final float getMMarqueeGap() {
        return this.mMarqueeGap;
    }

    /* renamed from: getMarqueeSpeed, reason: from getter */
    public final int getMMarqueeSpeed() {
        return this.mMarqueeSpeed;
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.mIsMarqueeActive || super.isFocused();
    }

    /* renamed from: isSmartMarqueeEnabled, reason: from getter */
    public final boolean getMSmartMarqueeEnabled() {
        return this.mSmartMarqueeEnabled;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        removeCallbacks(this.mCheckRunnable);
        postDelayed(this.mCheckRunnable, 200L);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mCheckRunnable);
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        removeCallbacks(this.mCheckRunnable);
        postDelayed(this.mCheckRunnable, 50L);
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(@NotNull View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility != 0) {
            removeCallbacks(this.mCheckRunnable);
        } else {
            removeCallbacks(this.mCheckRunnable);
            postDelayed(this.mCheckRunnable, 100L);
        }
    }

    public final void refreshMarquee() {
        removeCallbacks(this.mCheckRunnable);
        postDelayed(this.mCheckRunnable, 50L);
    }

    public final void setMarqueeGap(float gap) {
        this.mMarqueeGap = gap;
        if (this.mIsMarqueeActive) {
            setMarqueeGapByReflection();
        }
    }

    public final void setMarqueeSpeed(int speed) {
        this.mMarqueeSpeed = speed;
    }

    public final void setSmartMarqueeEnabled(boolean enabled) {
        this.mSmartMarqueeEnabled = enabled;
        if (!enabled) {
            disableMarquee();
        } else {
            removeCallbacks(this.mCheckRunnable);
            postDelayed(this.mCheckRunnable, 50L);
        }
    }

    @Override // android.widget.TextView
    public void setText(@Nullable CharSequence text, @Nullable TextView.BufferType type) {
        super.setText(text, type);
        removeCallbacks(this.mCheckRunnable);
        postDelayed(this.mCheckRunnable, 50L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartMarqueeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ SmartMarqueeTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? android.R.attr.textViewStyle : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SmartMarqueeTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mSmartMarqueeEnabled = true;
        this.mMarqueeGap = 20.0f;
        this.mMarqueeSpeed = 30;
        this.CHECK_INTERVAL = 100L;
        parseAttributes(attributeSet);
        initBasicSettings();
        this.mCheckRunnable = new Runnable() { // from class: lu0
            @Override // java.lang.Runnable
            public final void run() {
                SmartMarqueeTextView.mCheckRunnable$lambda$0(SmartMarqueeTextView.this);
            }
        };
    }
}
