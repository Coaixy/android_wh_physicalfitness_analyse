package com.miui.zeus.mimo.sdk;

import android.media.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class j$$Lambda$3 implements MediaPlayer.OnErrorListener {
    private final j arg$1;

    private j$$Lambda$3(j jVar) {
        this.arg$1 = jVar;
    }

    public static MediaPlayer.OnErrorListener lambdaFactory$(j jVar) {
        return new j$$Lambda$3(jVar);
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return this.arg$1.a(mediaPlayer, i, i2);
    }
}
