package com.byazt.ly;

import android.animation.ArgbEvaluator;
import android.animation.IntEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.iwb.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l extends st {
    public l(Context context, com.byazt.lr.l lVar, String str, TreeMap<Float, String> treeMap) {
        super(context, lVar, str, treeMap);
    }

    @Override // com.byazt.ly.st
    public void ix() {
        if (this.k == eb.BACKGROUND_COLOR) {
            this.eb.add(Keyframe.ofInt(0.0f, this.mi.j()));
        }
    }

    @Override // com.byazt.ly.st
    public TypeEvaluator re() {
        return this.k == eb.BACKGROUND_COLOR ? new ArgbEvaluator() : new IntEvaluator();
    }

    @Override // com.byazt.ly.st
    public void st(float f, String str) {
        this.eb.add(this.k == eb.BACKGROUND_COLOR ? Keyframe.ofInt(f, com.byazt.brl.st.st(str)) : Keyframe.ofInt(f, com.byazt.brl.l.st(str, 0)));
    }
}
