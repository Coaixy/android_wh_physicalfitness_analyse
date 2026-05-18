package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.opos.acs.st.STManager;
import com.zjwh.android_wh_physicalfitness.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001e\u001a\u00020\tH\u0002J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0017J\"\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\t2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bJ\b\u0010#\u001a\u00020\nH\u0002J\u000e\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\tR\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\u0012\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\n\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/ProgressDrag;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "changeValueListener", "Lkotlin/Function1;", "", "", "distance", "", STManager.KEY_DOWN_X, "isListener", "", "layoutId", "maxCount", "onTouchListener", "Lkotlin/ParameterName;", "name", "down", "getOnTouchListener", "()Lkotlin/jvm/functions/Function1;", "setOnTouchListener", "(Lkotlin/jvm/functions/Function1;)V", "progressP", "vLine", "Landroid/view/View;", "vSport", "maxWidth", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "setMaxValueListenr", "setProgress", "setProgressValue", "value", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ProgressDrag extends FrameLayout {

    @Nullable
    private Function1<? super Integer, Unit> changeValueListener;
    private float distance;
    private float downX;
    private boolean isListener;
    private final int layoutId;
    private int maxCount;

    @Nullable
    private Function1<? super Boolean, Unit> onTouchListener;
    private float progressP;

    @NotNull
    private final View vLine;

    @NotNull
    private final View vSport;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProgressDrag(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isListener = true;
        int i = R.layout.res_progress_drag;
        this.layoutId = i;
        View inflate = View.inflate(context, i, null);
        View findViewById = inflate.findViewById(R.id.vLine);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.vLine = findViewById;
        View findViewById2 = inflate.findViewById(R.id.vSport);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.vSport = findViewById2;
        addView(inflate);
    }

    private final int maxWidth() {
        return getWidth() - this.vSport.getWidth();
    }

    private final void setProgress() {
        Function1<? super Integer, Unit> function1;
        float f = this.progressP;
        if (f < 0.0f || f > maxWidth()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.vLine.getLayoutParams();
        layoutParams.width = (int) this.progressP;
        this.vLine.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.vSport.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
        layoutParams3.setMargins((int) this.progressP, 0, 0, 0);
        this.vSport.setLayoutParams(layoutParams3);
        if (!this.isListener || (function1 = this.changeValueListener) == null) {
            return;
        }
        function1.invoke(Integer.valueOf((int) ((this.maxCount / maxWidth()) * this.vLine.getWidth())));
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnTouchListener() {
        return this.onTouchListener;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // android.view.View
    @android.annotation.SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.view.ViewParent r0 = r5.getParent()
        L9:
            boolean r1 = r0 instanceof androidx.core.widget.NestedScrollView
            r2 = 1
            if (r1 == 0) goto L12
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L18
        L12:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L9
        L18:
            int r0 = r6.getAction()
            if (r0 == 0) goto L62
            if (r0 == r2) goto L58
            r1 = 2
            if (r0 == r1) goto L27
            r6 = 3
            if (r0 == r6) goto L58
            goto L71
        L27:
            float r0 = r6.getX()
            float r1 = r5.downX
            float r0 = r0 - r1
            r5.distance = r0
            float r1 = r5.progressP
            float r3 = r1 + r0
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 < 0) goto L57
            float r1 = r1 + r0
            int r0 = r5.maxWidth()
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L44
            goto L57
        L44:
            float r0 = r5.progressP
            float r1 = r5.distance
            float r0 = r0 + r1
            r5.progressP = r0
            float r6 = r6.getX()
            r5.downX = r6
            r5.isListener = r2
            r5.setProgress()
            goto L71
        L57:
            return r2
        L58:
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6 = r5.onTouchListener
            if (r6 == 0) goto L71
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.invoke(r0)
            goto L71
        L62:
            float r6 = r6.getX()
            r5.downX = r6
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6 = r5.onTouchListener
            if (r6 == 0) goto L71
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r6.invoke(r0)
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.ProgressDrag.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setMaxValueListenr(int maxCount, @NotNull Function1<? super Integer, Unit> changeValueListener) {
        Intrinsics.checkNotNullParameter(changeValueListener, "changeValueListener");
        this.maxCount = maxCount;
        this.changeValueListener = changeValueListener;
    }

    public final void setOnTouchListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onTouchListener = function1;
    }

    public final void setProgressValue(int value) {
        int i;
        if (value < 0 || value > (i = this.maxCount)) {
            return;
        }
        this.progressP = (value / i) * maxWidth();
        this.isListener = false;
        setProgress();
    }
}
