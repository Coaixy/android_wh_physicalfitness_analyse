package com.byazt.qe;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.iv.tp;
import com.byazt.tmb.e;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS, 1639})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class EasyPlayableContainer extends FrameLayout {
    public com.byazt.tmb.t eb;
    public final e ix;
    public int k;
    public final zw l;
    public final dm st;

    public EasyPlayableContainer(@NonNull Context context, dm dmVar, e eVar, zw zwVar, com.byazt.tmb.t tVar) {
        super(context);
        this.k = 0;
        this.st = dmVar;
        this.ix = eVar;
        this.l = zwVar;
        this.eb = tVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.ix();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dm dmVar = this.st;
        if (dmVar != null) {
            dmVar.l();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.ix == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        float k = tp.k(getContext(), motionEvent.getX());
        float k2 = tp.k(getContext(), motionEvent.getY());
        if (this.ix.st(k, k2)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            new com.byazt.pnh.st(this.l, this.eb).st(this.l, k, k2, 1);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ix == null) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.ix.st(tp.k(getContext(), motionEvent.getX()), tp.k(getContext(), motionEvent.getY()))) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setIfStayTop(int i) {
        this.k = i;
    }

    public boolean st() {
        return this.k == 1;
    }

    public static void st(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EasyPlayableContainer) {
                EasyPlayableContainer easyPlayableContainer = (EasyPlayableContainer) childAt;
                if (easyPlayableContainer.st()) {
                    easyPlayableContainer.bringToFront();
                    z = true;
                }
            }
        }
        if (z) {
            viewGroup.invalidate();
        }
    }
}
