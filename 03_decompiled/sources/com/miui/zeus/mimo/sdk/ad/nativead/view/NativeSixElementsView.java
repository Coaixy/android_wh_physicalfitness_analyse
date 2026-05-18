package com.miui.zeus.mimo.sdk.ad.nativead.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.tencent.smtt.sdk.TbsListener;
import ijiami_1011.NCall;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class NativeSixElementsView extends FrameLayout {
    public NativeSixElementsView(@NonNull Context context) {
        super(context);
        addView(context, (AttributeSet) null);
    }

    private void addView(Context context, AttributeSet attributeSet) {
        NCall.IV(new Object[]{216, this, context, attributeSet});
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INCR_UPDATE_FAIL), this, drawable});
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION), this, Integer.valueOf(i)});
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        NCall.IV(new Object[]{Integer.valueOf(TbsListener.ErrorCode.RENAME_EXCEPTION), this, Integer.valueOf(i)});
    }

    public void setTextColor(int i) {
        NCall.IV(new Object[]{220, this, Integer.valueOf(i)});
    }

    public NativeSixElementsView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        addView(context, attributeSet);
    }

    public NativeSixElementsView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        addView(context, attributeSet);
    }

    @RequiresApi(api = 21)
    public NativeSixElementsView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        addView(context, attributeSet);
    }
}
