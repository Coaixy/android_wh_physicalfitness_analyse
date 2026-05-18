package com.byazt.ly;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.brl.dm;
import com.byazt.hd.ax;
import com.byazt.iwb.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends st {
    public List<Keyframe> dm;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 102})
    /* renamed from: com.byazt.ly.k$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[eb.values().length];
            st = iArr;
            try {
                iArr[eb.TRANSLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[eb.SCALE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public k(Context context, com.byazt.lr.l lVar, String str, Map<Float, String> map) {
        super(context, lVar, str, map);
        this.dm = new ArrayList();
    }

    @Override // com.byazt.ly.st
    public List<PropertyValuesHolder> eb() {
        String ix = this.k.ix();
        k();
        PropertyValuesHolder ofKeyframe = PropertyValuesHolder.ofKeyframe(ix + "X", (Keyframe[]) this.eb.toArray(new Keyframe[0]));
        this.re.add(ofKeyframe);
        PropertyValuesHolder ofKeyframe2 = PropertyValuesHolder.ofKeyframe(ix + "Y", (Keyframe[]) this.dm.toArray(new Keyframe[0]));
        this.re.add(ofKeyframe2);
        TypeEvaluator re = re();
        if (re != null) {
            ofKeyframe.setEvaluator(re);
            ofKeyframe2.setEvaluator(re);
        }
        return this.re;
    }

    @Override // com.byazt.ly.st
    public void ix() {
        Keyframe ofFloat;
        Keyframe ofFloat2;
        int i = AnonymousClass1.st[this.k.ordinal()];
        if (i == 1) {
            ofFloat = Keyframe.ofFloat(0.0f, this.mi.t());
            ofFloat2 = Keyframe.ofFloat(0.0f, this.mi.ax());
        } else if (i != 2) {
            ofFloat = null;
            ofFloat2 = null;
        } else {
            ofFloat = Keyframe.ofFloat(0.0f, this.mi.ek());
            ofFloat2 = Keyframe.ofFloat(0.0f, this.mi.e());
        }
        if (ofFloat != null) {
            this.eb.add(ofFloat);
        }
        if (ofFloat2 != null) {
            this.dm.add(ofFloat2);
        }
    }

    @Override // com.byazt.ly.st
    public TypeEvaluator re() {
        return new FloatEvaluator();
    }

    @Override // com.byazt.ly.st
    public void st(float f, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() != 2) {
                return;
            }
            float optDouble = (float) jSONArray.optDouble(0);
            float optDouble2 = (float) jSONArray.optDouble(1);
            if (this.k == eb.TRANSLATE) {
                optDouble = dm.st(this.st, optDouble);
                optDouble2 = dm.st(this.st, optDouble2);
            }
            this.eb.add(Keyframe.ofFloat(f, optDouble));
            this.dm.add(Keyframe.ofFloat(f, optDouble2));
        } catch (JSONException e) {
            ax.st(e);
        }
    }
}
