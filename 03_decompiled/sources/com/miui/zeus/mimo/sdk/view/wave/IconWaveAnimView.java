package com.miui.zeus.mimo.sdk.view.wave;

import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.y7;
import com.miui.zeus.mimo.sdk.z7;
import ijiami_1011.s.s.s;
import okio.Utf8;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class IconWaveAnimView extends RelativeLayout implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public AnimatorSet f6974a;

    public class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ z7 f6975a;

        public a(z7 z7Var) {
            this.f6975a = z7Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z7 z7Var = this.f6975a;
            if (z7Var != null) {
                z7Var.onClick(view, IconWaveAnimView.this.getClickAreaType());
            }
        }
    }

    public IconWaveAnimView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe(s.d(new byte[]{70, 65, 81, 90, 17, 94, 0, 17, 91, 95, 89, 62}, "2304b2"), Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.16f, 6.5f), Keyframe.ofFloat(0.36f, 22.5f), Keyframe.ofFloat(0.536f, 23.5f), Keyframe.ofFloat(0.816f, -5.5f), Keyframe.ofFloat(1.0f, 0.0f)), PropertyValuesHolder.ofKeyframe(s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 70, 81, 86, 66, 84, 0, 17, 91, 95, 89, Utf8.REPLACEMENT_BYTE}, "440818"), Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.16f, -10.0f), Keyframe.ofFloat(0.36f, 12.0f), Keyframe.ofFloat(0.536f, -22.0f), Keyframe.ofFloat(0.816f, 7.5f), Keyframe.ofFloat(1.0f, 0.0f)));
        ofPropertyValuesHolder.setDuration(5000L);
        ofPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        ofPropertyValuesHolder.setRepeatCount(-1);
        ofPropertyValuesHolder.setRepeatMode(1);
        ObjectAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(this, PropertyValuesHolder.ofKeyframe(s.d(new byte[]{75, 10, Ascii.ETB, 80, 76, 92, 14, 11}, "9ec185"), Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.16f, 4.0f), Keyframe.ofFloat(0.28f, -5.0f), Keyframe.ofFloat(0.456f, 4.0f), Keyframe.ofFloat(0.72f, -6.0f), Keyframe.ofFloat(0.824f, -2.0f), Keyframe.ofFloat(1.0f, 0.0f)));
        ofPropertyValuesHolder2.setDuration(5000L);
        ofPropertyValuesHolder2.setInterpolator(new LinearInterpolator());
        ofPropertyValuesHolder2.setRepeatCount(-1);
        ofPropertyValuesHolder2.setRepeatMode(1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f6974a = animatorSet;
        animatorSet.playTogether(ofPropertyValuesHolder, ofPropertyValuesHolder2);
    }

    public ClickAreaType getClickAreaType() {
        return ClickAreaType.TYPE_PICTURE;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
        AnimatorSet animatorSet = this.f6974a;
        if (i != 0) {
            animatorSet.pause();
        } else if (animatorSet.isStarted()) {
            this.f6974a.resume();
        } else {
            this.f6974a.start();
        }
    }

    public void setIClickAreaListener(z7 z7Var) {
        setOnClickListener(new a(z7Var));
    }

    public IconWaveAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public IconWaveAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
