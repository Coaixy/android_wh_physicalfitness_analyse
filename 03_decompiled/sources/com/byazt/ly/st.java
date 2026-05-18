package com.byazt.ly;

import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.iwb.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class st {
    public String ix;
    public eb k;
    public Map<Float, String> l;
    public com.byazt.lr.l mi;
    public Context st;
    public List<PropertyValuesHolder> re = new ArrayList();
    public List<Keyframe> eb = new ArrayList();

    public st(Context context, com.byazt.lr.l lVar, String str, Map<Float, String> map) {
        this.st = context;
        this.ix = str;
        this.l = map;
        this.k = eb.st(this.ix);
        this.mi = lVar;
    }

    public List<PropertyValuesHolder> eb() {
        String ix = this.k.ix();
        k();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(ix, (Keyframe[]) this.eb.toArray(new Keyframe[0]));
        TypeEvaluator re = re();
        if (re != null) {
            ofKeyframe.setEvaluator(re);
        }
        this.re.add(ofKeyframe);
        return this.re;
    }

    public String getType() {
        return this.k.l();
    }

    public abstract void ix();

    public void k() {
        Map<Float, String> map = this.l;
        if (map == null || map.size() <= 0) {
            return;
        }
        if (!st()) {
            ix();
        }
        for (Map.Entry<Float, String> entry : this.l.entrySet()) {
            if (entry != null) {
                st(entry.getKey().floatValue() / 100.0f, entry.getValue());
            }
        }
        l();
    }

    public void l() {
        Map<Float, String> map = this.l;
        if (map == null || map.size() <= 0) {
            return;
        }
        Map<Float, String> map2 = this.l;
        if (map2 instanceof TreeMap) {
            Float f = (Float) ((TreeMap) map2).lastKey();
            if (f.floatValue() != 100.0f) {
                st(100.0f, this.l.get(f));
            }
        }
    }

    public abstract TypeEvaluator re();

    public abstract void st(float f, String str);

    public boolean st() {
        Map<Float, String> map = this.l;
        if (map == null || map.size() <= 0) {
            return false;
        }
        return this.l.containsKey(Float.valueOf(0.0f));
    }
}
