package com.miui.zeus.mimo.sdk;

import com.miui.zeus.comp.zeusplayer.xiaomiplayer.ZeusMediaXiaoMiPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ZeusMediaXiaoMiPlayer.a f6771a;

    public k(ZeusMediaXiaoMiPlayer.a aVar) {
        this.f6771a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ZeusMediaXiaoMiPlayer.this.mMediaPlayer != null) {
            ZeusMediaXiaoMiPlayer.this.mMediaPlayer.j();
        }
    }
}
