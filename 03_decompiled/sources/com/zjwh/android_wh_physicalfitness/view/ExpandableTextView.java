package com.zjwh.android_wh_physicalfitness.view;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.zjwh.android_wh_physicalfitness.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 T2\u00020\u0001:\u0001TB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u00100\u001a\u0002012\u0006\u00102\u001a\u000203H\u0002J\u0012\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u000207H\u0002J8\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010=2\u000e\u0010>\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010=H\u0002J\u001a\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020*2\b\b\u0002\u0010:\u001a\u00020\tH\u0002J\u0010\u0010A\u001a\u00020\"2\u0006\u0010@\u001a\u00020*H\u0002J\u001f\u0010B\u001a\u000203\"\b\b\u0000\u0010C*\u00020*2\u0006\u0010D\u001a\u0002HCH\u0002¢\u0006\u0002\u0010EJ\u001e\u0010F\u001a\u00020\t2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020/0H2\u0006\u0010I\u001a\u00020\tH\u0002J\u0018\u0010J\u001a\u0002012\u0006\u0010K\u001a\u00020\t2\u0006\u0010L\u001a\u00020\tH\u0014J\u0012\u0010M\u001a\u00020\f2\b\u0010N\u001a\u0004\u0018\u00010OH\u0017J\u000e\u0010P\u001a\u0002012\u0006\u0010Q\u001a\u00020*J$\u0010P\u001a\u0002012\u0006\u0010Q\u001a\u00020*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u0010R\u001a\u00020\tJ\u0006\u0010S\u001a\u000201R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t@FX\u0086\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/ExpandableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "canFold", "", "content_buffer", "Ljava/lang/StringBuffer;", "isAnimating", "isFolded", "value", "layoutHeight", "getLayoutHeight$annotations", "()V", "getLayoutHeight", "()I", "setLayoutHeight", "(I)V", "mContext", "mDuration", "", "mExpandAnimator", "Landroid/animation/Animator;", "mExpandedHeight", "mExpandedSuffix", "Landroid/text/SpannableString;", "mExpandedText", "Landroid/text/SpannableStringBuilder;", "mFoldAnimator", "mFoldedHeight", "mFoldedLines", "mFoldedSuffix", "mFoldedText", "mMeasuredWidth", "mOriginText", "", "mSuffixTextColor", "mTid", "tags", "", "", "buildExpandableText", "", "originLayout", "Landroid/text/Layout;", "convertViewToBitmap", "Landroid/graphics/Bitmap;", "view", "Landroid/view/View;", "createAnimation", "Landroid/animation/ObjectAnimator;", "start", TtmlNode.END, "startCallback", "Lkotlin/Function0;", "endCallback", "createClickedSpannableString", "charSequence", "createSpannableStringBuilder", "createStaticLayout", ExifInterface.GPS_DIRECTION_TRUE, "source", "(Ljava/lang/CharSequence;)Landroid/text/Layout;", "getLastLength", "list", "", "maxLength", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setExpandableText", "text", "tid", "toggleExpand", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ExpandableTextView extends AppCompatTextView {

    @NotNull
    public static final String DEFAULT_ACTION_TEXT_EXPAND = "展开";

    @NotNull
    public static final String DEFAULT_ACTION_TEXT_FOLD = "收起";
    public static final int DEFAULT_DURATION_TIME = 300;
    public static final int DEFAULT_EXPANDABLE_LINES = 1;

    @NotNull
    public static final String TAG = "ExpandableTextView";
    private boolean canFold;

    @Nullable
    private StringBuffer content_buffer;
    private boolean isAnimating;
    private boolean isFolded;
    private int layoutHeight;

    @Nullable
    private Context mContext;
    private final long mDuration;

    @Nullable
    private Animator mExpandAnimator;
    private int mExpandedHeight;

    @NotNull
    private SpannableString mExpandedSuffix;

    @NotNull
    private SpannableStringBuilder mExpandedText;

    @Nullable
    private Animator mFoldAnimator;
    private int mFoldedHeight;
    private final int mFoldedLines;

    @NotNull
    private SpannableString mFoldedSuffix;

    @NotNull
    private SpannableStringBuilder mFoldedText;
    private int mMeasuredWidth;

    @Nullable
    private CharSequence mOriginText;
    private final int mSuffixTextColor;
    private int mTid;

    @NotNull
    private List<String> tags;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String ELLIPSIS_STRING = new String(new char[]{Typography.ellipsis});
    private static final int DEFAULT_SUFFIX_TEXT_COLOR = Color.rgb(255, 97, 46);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/ExpandableTextView$Companion;", "", "()V", "DEFAULT_ACTION_TEXT_EXPAND", "", "DEFAULT_ACTION_TEXT_FOLD", "DEFAULT_DURATION_TIME", "", "DEFAULT_EXPANDABLE_LINES", "DEFAULT_SUFFIX_TEXT_COLOR", "getDEFAULT_SUFFIX_TEXT_COLOR", "()I", "ELLIPSIS_STRING", "getELLIPSIS_STRING", "()Ljava/lang/String;", "TAG", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getDEFAULT_SUFFIX_TEXT_COLOR() {
            return ExpandableTextView.DEFAULT_SUFFIX_TEXT_COLOR;
        }

        @NotNull
        public final String getELLIPSIS_STRING() {
            return ExpandableTextView.ELLIPSIS_STRING;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mExpandedText = createSpannableStringBuilder("");
        this.mFoldedText = createSpannableStringBuilder("");
        this.canFold = true;
        this.tags = new ArrayList();
        this.mContext = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ExpandableTextView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mOriginText = obtainStyledAttributes.getString(R.styleable.ExpandableTextView_expandableText);
        this.mDuration = obtainStyledAttributes.getInt(R.styleable.ExpandableTextView_expandDuration, 300);
        this.mFoldedLines = obtainStyledAttributes.getInt(R.styleable.ExpandableTextView_foldLines, 1);
        this.mSuffixTextColor = obtainStyledAttributes.getColor(R.styleable.ExpandableTextView_suffixTextColor, DEFAULT_SUFFIX_TEXT_COLOR);
        String string = obtainStyledAttributes.getString(R.styleable.ExpandableTextView_foldedSuffix);
        string = string == null ? DEFAULT_ACTION_TEXT_EXPAND : string;
        String str = ELLIPSIS_STRING;
        this.mFoldedSuffix = createClickedSpannableString(str + string, str.length());
        String string2 = obtainStyledAttributes.getString(R.styleable.ExpandableTextView_expandedSuffix);
        this.mExpandedSuffix = createClickedSpannableString$default(this, string2 == null ? DEFAULT_ACTION_TEXT_FOLD : string2, 0, 2, null);
        setHighlightColor(Color.argb(0, 0, 0, 0));
        obtainStyledAttributes.recycle();
    }

    private final void buildExpandableText(Layout originLayout) {
        if (TextUtils.isEmpty(this.mOriginText)) {
            return;
        }
        CharSequence charSequence = this.mOriginText;
        Intrinsics.checkNotNull(charSequence);
        SpannableStringBuilder append = createSpannableStringBuilder(charSequence).append((CharSequence) this.mExpandedSuffix);
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        this.mExpandedText = append;
        int height = createStaticLayout(append).getHeight() + getPaddingTop() + getPaddingBottom();
        this.mExpandedHeight = height;
        SpannableStringBuilder spannableStringBuilder = this.mExpandedText;
        StringBuilder sb = new StringBuilder();
        sb.append("build ExpandedText:");
        sb.append(height);
        sb.append(", ");
        sb.append((Object) spannableStringBuilder);
        int lineEnd = originLayout.getLineEnd(this.mFoldedLines - 1);
        CharSequence charSequence2 = this.mOriginText;
        Intrinsics.checkNotNull(charSequence2);
        CharSequence subSequence = charSequence2.subSequence(0, lineEnd);
        SpannableStringBuilder append2 = createSpannableStringBuilder(subSequence).append((CharSequence) this.mFoldedSuffix);
        while (createStaticLayout(append2).getLineCount() > this.mFoldedLines) {
            subSequence = subSequence.subSequence(0, subSequence.length() - 1);
            append2 = createSpannableStringBuilder(subSequence).append((CharSequence) this.mFoldedSuffix);
        }
        Intrinsics.checkNotNull(append2);
        SpannableStringBuilder createSpannableStringBuilder = createSpannableStringBuilder(append2);
        this.mFoldedText = createSpannableStringBuilder;
        int height2 = createStaticLayout(createSpannableStringBuilder).getHeight() + getPaddingTop() + getPaddingBottom();
        this.mFoldedHeight = height2;
        SpannableStringBuilder spannableStringBuilder2 = this.mFoldedText;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("build FoldedText:");
        sb2.append(height2);
        sb2.append(", ");
        sb2.append((Object) spannableStringBuilder2);
        sb2.append(PPSLabelView.Code);
        this.mFoldAnimator = createAnimation(this.mExpandedHeight, this.mFoldedHeight, null, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.ExpandableTextView$buildExpandableText$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SpannableStringBuilder spannableStringBuilder3;
                ExpandableTextView expandableTextView = ExpandableTextView.this;
                spannableStringBuilder3 = expandableTextView.mFoldedText;
                expandableTextView.setText(spannableStringBuilder3);
            }
        });
        this.mExpandAnimator = createAnimation(this.mFoldedHeight, this.mExpandedHeight, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.ExpandableTextView$buildExpandableText$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SpannableStringBuilder spannableStringBuilder3;
                ExpandableTextView expandableTextView = ExpandableTextView.this;
                spannableStringBuilder3 = expandableTextView.mExpandedText;
                expandableTextView.setText(spannableStringBuilder3);
            }
        }, null);
    }

    private final Bitmap convertViewToBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        view.buildDrawingCache();
        return view.getDrawingCache();
    }

    private final ObjectAnimator createAnimation(int start, int end, final Function0<Unit> startCallback, final Function0<Unit> endCallback) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "layoutHeight", start, end);
        ofInt.setDuration(this.mDuration);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addListener(new Animator.AnimatorListener() { // from class: com.zjwh.android_wh_physicalfitness.view.ExpandableTextView$createAnimation$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ExpandableTextView.this.isAnimating = false;
                Function0<Unit> function0 = endCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ExpandableTextView.this.isAnimating = true;
                Function0<Unit> function0 = startCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        Intrinsics.checkNotNull(ofInt);
        return ofInt;
    }

    private final SpannableString createClickedSpannableString(CharSequence charSequence, int start) {
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ClickableSpan() { // from class: com.zjwh.android_wh_physicalfitness.view.ExpandableTextView$createClickedSpannableString$1$1
            @Override // android.text.style.ClickableSpan
            public void onClick(@NotNull View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                ExpandableTextView.this.toggleExpand();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@NotNull TextPaint ds) {
                int i;
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                i = ExpandableTextView.this.mSuffixTextColor;
                ds.setColor(i);
                ds.setUnderlineText(false);
            }
        }, start, charSequence.length(), 34);
        return spannableString;
    }

    public static /* synthetic */ SpannableString createClickedSpannableString$default(ExpandableTextView expandableTextView, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return expandableTextView.createClickedSpannableString(charSequence, i);
    }

    private final SpannableStringBuilder createSpannableStringBuilder(CharSequence charSequence) {
        return new SpannableStringBuilder(charSequence);
    }

    private final <T extends CharSequence> Layout createStaticLayout(T source) {
        StaticLayout build = StaticLayout.Builder.obtain(source, 0, source.length(), getPaint(), this.mMeasuredWidth).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(getIncludeFontPadding()).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).build();
        Intrinsics.checkNotNull(build);
        return build;
    }

    private final int getLastLength(List<String> list, int maxLength) {
        int i = 0;
        for (int i2 = 0; i2 < maxLength; i2++) {
            i += list.get(i2).length();
        }
        return i;
    }

    public static /* synthetic */ void getLayoutHeight$annotations() {
    }

    public final int getLayoutHeight() {
        return this.layoutHeight;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        CharSequence charSequence;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int i = this.mMeasuredWidth;
        if ((i == 0 || i != getMeasuredWidth()) && !this.isAnimating) {
            int i2 = this.mMeasuredWidth;
            int measuredWidth = getMeasuredWidth();
            boolean z = this.canFold;
            StringBuilder sb = new StringBuilder();
            sb.append("width ");
            sb.append(i2);
            sb.append(" changed to ");
            sb.append(measuredWidth);
            sb.append(" , ");
            sb.append(z);
            this.mMeasuredWidth = getMeasuredWidth();
            if (!this.canFold || (charSequence = this.mOriginText) == null) {
                return;
            }
            int i3 = this.mTid;
            if (i3 != 0) {
                setExpandableText(charSequence, this.tags, i3);
            } else {
                setExpandableText(charSequence);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@Nullable MotionEvent event) {
        CharSequence text = getText();
        Integer valueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (!(text instanceof Spanned) || ((valueOf == null || valueOf.intValue() != 1) && (valueOf == null || valueOf.intValue() != 0))) {
            return super.onTouchEvent(event);
        }
        int offsetForHorizontal = getLayout().getOffsetForHorizontal(getLayout().getLineForVertical((int) ((event.getY() - getTotalPaddingTop()) + getScrollY())), (int) ((event.getX() - getTotalPaddingLeft()) + getScrollX()));
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        Intrinsics.checkNotNull(clickableSpanArr);
        if (!(!(clickableSpanArr.length == 0))) {
            return super.onTouchEvent(event);
        }
        if (valueOf != null && valueOf.intValue() == 1) {
            clickableSpanArr[0].onClick(this);
        }
        return true;
    }

    public final void setExpandableText(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.mOriginText = text;
        if (this.mMeasuredWidth <= 0) {
            return;
        }
        Layout createStaticLayout = createStaticLayout(text);
        boolean z = createStaticLayout.getLineCount() > this.mFoldedLines;
        this.canFold = z;
        this.isFolded = z;
        if (!z) {
            setText(this.mOriginText);
        } else {
            buildExpandableText(createStaticLayout);
            setText(this.isFolded ? this.mFoldedText : this.mExpandedText);
        }
    }

    public final void setLayoutHeight(int i) {
        this.layoutHeight = i;
        StringBuilder sb = new StringBuilder();
        sb.append("set layoutHeight: ");
        sb.append(i);
        getLayoutParams().height = i;
        requestLayout();
    }

    public final void toggleExpand() {
        if (!this.canFold || this.isAnimating) {
            return;
        }
        boolean z = !this.isFolded;
        this.isFolded = z;
        if (z) {
            Animator animator = this.mFoldAnimator;
            if (animator != null) {
                animator.start();
                return;
            }
            return;
        }
        Animator animator2 = this.mExpandAnimator;
        if (animator2 != null) {
            animator2.start();
        }
    }

    public final void setExpandableText(@NotNull CharSequence text, @NotNull List<String> tags, int tid) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.mOriginText = text;
        this.tags = tags;
        this.mTid = tid;
        if (this.mMeasuredWidth <= 0) {
            return;
        }
        Layout createStaticLayout = createStaticLayout(text);
        boolean z = createStaticLayout.getLineCount() > this.mFoldedLines;
        this.canFold = z;
        this.isFolded = z;
        if (z) {
            buildExpandableText(createStaticLayout);
            setText(this.isFolded ? this.mFoldedText : this.mExpandedText);
        } else {
            setText(this.mOriginText);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
    }
}
