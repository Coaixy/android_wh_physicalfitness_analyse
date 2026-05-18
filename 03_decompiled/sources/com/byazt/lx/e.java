package com.byazt.lx;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 106})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class e implements Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract v dm();

    public abstract String eb() throws IOException;

    public abstract long ix();

    public abstract boolean k();

    public abstract int l();

    public abstract re mi();

    public abstract iy re();

    public abstract long st();

    public abstract String st(String str);

    public abstract String st(String str, String str2);
}
