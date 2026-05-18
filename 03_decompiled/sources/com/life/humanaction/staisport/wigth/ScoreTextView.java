package com.life.humanaction.staisport.wigth;

import android.content.Context;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.life.humanaction.staisport.utils.AiSDKExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/life/humanaction/staisport/wigth/ScoreTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isScaleAnimate", "", "()Z", "setScaleAnimate", "(Z)V", "mLinearGradient", "Landroid/graphics/LinearGradient;", "setText", "", "text", "", "type", "Landroid/widget/TextView$BufferType;", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class ScoreTextView extends AppCompatTextView {
    private boolean isScaleAnimate;

    @NotNull
    private final LinearGradient mLinearGradient;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScoreTextView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.mLinearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, getPaint().getTextSize(), Color.parseColor("#fa709a"), Color.parseColor("#fee140"), Shader.TileMode.CLAMP);
        this.isScaleAnimate = true;
    }

    /* renamed from: isScaleAnimate, reason: from getter */
    public final boolean getIsScaleAnimate() {
        return this.isScaleAnimate;
    }

    public final void setScaleAnimate(boolean z) {
        this.isScaleAnimate = z;
    }

    @Override // android.widget.TextView
    public void setText(@Nullable CharSequence text, @Nullable TextView.BufferType type) {
        super.setText(text, type);
        getPaint().setShader(this.mLinearGradient);
        if (this.isScaleAnimate) {
            AiSDKExtKt.scaleAnimate$default(this, 1.0f, 1.3f, 0L, null, 12, null);
        }
        invalidate();
    }
}
