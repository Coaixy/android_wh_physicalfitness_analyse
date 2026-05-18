package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.comp.videoplayer.PlayException;
import com.miui.zeus.comp.videoplayer.PlayState;
import com.miui.zeus.comp.zeusplayer.xiaomiplayer.ZeusMediaXiaoMiPlayer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class z8 {

    /* renamed from: a, reason: collision with root package name */
    public d9 f7002a;
    public a9 b;
    public e9 c;
    public b9 d;
    public c9 e;

    public void a() {
        this.f7002a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public final boolean b(int i, int i2) {
        c9 c9Var = this.e;
        if (c9Var == null) {
            return false;
        }
        ZeusMediaXiaoMiPlayer.j jVar = (ZeusMediaXiaoMiPlayer.j) c9Var;
        if (i == 701) {
            ZeusMediaXiaoMiPlayer.this.notifyOnLoadingChanged(true);
        } else if (i == 702) {
            ZeusMediaXiaoMiPlayer.this.notifyOnLoadingChanged(false);
        } else if (i == 100001) {
            ZeusMediaXiaoMiPlayer.this.notifyOnFirstFrameRendered();
        }
        return true;
    }

    public final boolean a(int i, int i2) {
        PlayException playException;
        b9 b9Var = this.d;
        if (b9Var == null) {
            return false;
        }
        ZeusMediaXiaoMiPlayer.h hVar = (ZeusMediaXiaoMiPlayer.h) b9Var;
        ZeusMediaXiaoMiPlayer.this.updateState(PlayState.ERROR);
        ZeusMediaXiaoMiPlayer zeusMediaXiaoMiPlayer = ZeusMediaXiaoMiPlayer.this;
        playException = zeusMediaXiaoMiPlayer.getPlayException(i2);
        zeusMediaXiaoMiPlayer.notifyOnError(playException, i, i2);
        StringBuilder sb = new StringBuilder();
        sb.append(ijiami_1011.s.s.s.d(new byte[]{91, 83, 86, 8, 86, 17, 17, 9, 83, 73, 82, Ascii.DC4, Ascii.SYN, 83, SignedBytes.MAX_POWER_OF_TWO, 19, 88, 67, 65, 62}, "662a71"));
        sb.append(i);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{69, 26, Ascii.SYN}, "e664d2"));
        sb.append(i2);
        sb.append(ijiami_1011.s.s.s.d(new byte[]{105}, "4f72a5"));
        ijiami_1011.s.s.s.d(new byte[]{111, 80, Ascii.SYN, 66, 117, 86, 5, 12, 83, 104, 94, 7, 90, 120, 10, 97, 84, 82, Ascii.CAN, 0, SignedBytes.MAX_POWER_OF_TWO}, "55c183");
        return true;
    }
}
