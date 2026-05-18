package com.miui.zeus.mimo.sdk;

import android.media.MediaPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final /* synthetic */ class j$$Lambda$1 implements MediaPlayer.OnPreparedListener {
    private final j arg$1;

    private j$$Lambda$1(j jVar) {
        this.arg$1 = jVar;
    }

    public static MediaPlayer.OnPreparedListener lambdaFactory$(j jVar) {
        return new j$$Lambda$1(jVar);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.arg$1.a(mediaPlayer);
    }
}
