package com.bykv.vk.component.ttvideo.player;

import android.annotation.TargetApi;
import com.byazt.hd.ax;
import java.nio.ByteBuffer;

@Keep
@TargetApi(16)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AJMediaCodecFrame implements Cloneable {

    @Keep
    public ByteBuffer data;

    @Keep
    public int flags;

    @Keep
    public int index;

    @Keep
    public long pts = -269488145;

    @Keep
    public int size;

    @Keep
    public AJMediaCodecFrame() {
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public AJMediaCodecFrame m60clone() {
        try {
            return (AJMediaCodecFrame) super.clone();
        } catch (Throwable th) {
            ax.st(th);
            return null;
        }
    }
}
