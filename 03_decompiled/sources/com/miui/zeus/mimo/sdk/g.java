package com.miui.zeus.mimo.sdk;

import android.content.Context;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.comp.videoplayer.PlayException;
import com.miui.zeus.comp.videoplayer.PlayState;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class g implements i {
    private static final String LOG_TAG = ijiami_1011.s.s.s.d(new byte[]{119, 81, 75, 82, 98, 94, 0, Ascii.FS, 87, 66}, "508722");
    public Context mContext;
    public PlayState mState = PlayState.IDLE;
    public boolean mIsPrepared = false;
    public boolean mIsMute = false;
    public boolean mIsLooping = false;
    public int mVideoWidth = 0;
    public int mVideoHeight = 0;
    public CopyOnWriteArraySet<h> mVideoListeners = new CopyOnWriteArraySet<>();

    @Override // com.miui.zeus.mimo.sdk.i
    public void addEventListener(h hVar) {
        this.mVideoListeners.add(hVar);
    }

    public boolean getLooping() {
        return this.mIsLooping;
    }

    public boolean getMute() {
        return this.mIsMute;
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public PlayState getPlayState() {
        return this.mState;
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public int getVideoHeight() {
        return this.mVideoHeight;
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public int getVideoWidth() {
        return this.mVideoWidth;
    }

    public void notifyOnError(PlayException playException, int i, int i2) {
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().a(playException, i, i2);
        }
        ijiami_1011.s.s.s.d(new byte[]{93, 86, Ascii.DC2, 73, 13, 82, Ascii.CAN, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 82, Ascii.DC4, SignedBytes.MAX_POWER_OF_TWO, 87, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM}, "2829a3");
    }

    public void notifyOnFinished() {
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        ijiami_1011.s.s.s.d(new byte[]{43, 11, 116, 88, 88, 72, 13, 0, 70, 89, 88, 8}, "de7758");
    }

    public void notifyOnFirstFrameRendered() {
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        ijiami_1011.s.s.s.d(new byte[]{92, 95, 112, 90, Ascii.DC4, Ascii.ETB, Ascii.NAK, 35, SignedBytes.MAX_POWER_OF_TWO, 81, 90, 3, 97, 84, 88, 87, 3, Ascii.SYN, 4, 1}, "3163fd");
    }

    public void notifyOnLoadingChanged(boolean z) {
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().a(false);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{12, 11, 126, 11, 82, 93, 8, 11, 85, 115, 95, 7, 13, 2, 87, 0, 19}, "ce2d39"));
        sb.append(z);
    }

    public void notifyOnPrepared() {
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        ijiami_1011.s.s.s.d(new byte[]{44, 15, 52, Ascii.ETB, 7, 69, 0, Ascii.ETB, 87, 84}, "cadeb5");
    }

    public void notifyOnVideoSizeChanged(int i, int i2) {
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().a(i, i2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{91, 12, 110, 10, 87, 80, 14, 54, 91, 74, 82, 37, 92, 3, 86, 4, 86, 81, 58}, "4b8c35"));
        sb.append(i);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{68, Ascii.GS, Ascii.CAN}, "d1864a"));
        sb.append(i2);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{104}, "586258"));
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void open(String str, Map<String, String> map) {
    }

    public void removeEventListener(h hVar) {
        this.mVideoListeners.remove(hVar);
    }

    public void setContext(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.miui.zeus.mimo.sdk.i
    public void setScreenOnWhilePlaying(boolean z) {
    }

    public void updateState(PlayState playState) {
        PlayState playState2 = this.mState;
        if (playState2 == playState) {
            return;
        }
        this.mState = playState;
        Iterator<h> it = this.mVideoListeners.iterator();
        while (it.hasNext()) {
            it.next().a(playState2, playState);
        }
    }
}
