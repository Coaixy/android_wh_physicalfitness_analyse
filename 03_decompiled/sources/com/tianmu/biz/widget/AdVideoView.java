package com.tianmu.biz.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class AdVideoView extends com.tianmu.c.r.b.b.i {
    private com.tianmu.c.r.a.c J;

    public interface a {
        void onVideoCompletion(int i);

        void onVideoError();

        void onVideoPause(int i);

        void onVideoPosition(int i, int i2);

        void onVideoPrepared(long j);

        void onVideoReplay();

        void onVideoStart();
    }

    public AdVideoView(Context context) {
        super(context);
    }

    public void A() {
        p();
    }

    public boolean B() {
        return this.r;
    }

    public void C() {
        s();
    }

    public void D() {
        start();
    }

    public void E() {
        A();
    }

    public void a(com.tianmu.c.j.i iVar) {
        com.tianmu.c.r.a.b bVar = new com.tianmu.c.r.a.b(getContext());
        this.J = bVar;
        bVar.setAdVideoData(iVar);
        iVar.m0();
        a(iVar.getVideoUrl(), "");
        setPlayerBackgroundColor(0);
    }

    @Override // com.tianmu.c.r.b.b.e, com.tianmu.c.r.b.b.f
    public void r() {
        super.r();
    }

    public void setVideoListener(a aVar) {
        com.tianmu.c.r.a.c cVar = this.J;
        if (cVar != null) {
            cVar.setOnVideoListener(aVar);
        }
    }

    public AdVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void a(String str, String str2) {
        this.J.setEnableOrientation(false);
        setVideoController(this.J);
        setEnableAudioFocus(false);
        setUrl(str);
        setPlayerBackgroundImage(str2);
    }

    public AdVideoView(Context context, String str, String str2) {
        super(context);
        com.tianmu.c.r.a.c cVar = new com.tianmu.c.r.a.c(getContext());
        this.J = cVar;
        cVar.a(str2);
        this.J.setEnableOrientation(false);
        setVideoController(this.J);
        setEnableAudioFocus(false);
        setUrl(str);
        setPlayerBackgroundImage(str2);
    }
}
