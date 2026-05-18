package com.byazt.ly;

import android.animation.FloatEvaluator;
import android.animation.Keyframe;
import android.animation.TypeEvaluator;
import android.content.Context;
import com.byazt.brl.dm;
import com.byazt.iwb.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.TreeMap;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix extends st {

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_VERSION, 81})
    /* renamed from: com.byazt.ly.ix$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[eb.values().length];
            st = iArr;
            try {
                iArr[eb.TRANSLATE_X.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[eb.TRANSLATE_Y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                st[eb.SCALE_X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                st[eb.SCALE_Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                st[eb.ROTATE_X.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                st[eb.ROTATE_Y.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                st[eb.ROTATE_Z.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                st[eb.ALPHA.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                st[eb.BORDER_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ix(Context context, com.byazt.lr.l lVar, String str, TreeMap<Float, String> treeMap) {
        super(context, lVar, str, treeMap);
    }

    @Override // com.byazt.ly.st
    public void ix() {
        float t;
        switch (AnonymousClass1.st[this.k.ordinal()]) {
            case 1:
                t = this.mi.t();
                break;
            case 2:
                t = this.mi.ax();
                break;
            case 3:
                t = this.mi.ek();
                break;
            case 4:
                t = this.mi.e();
                break;
            case 5:
                t = this.mi.iy();
                if (this.mi.lg() != null) {
                    this.mi.lg().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 6:
                t = this.mi.f();
                if (this.mi.lg() != null) {
                    this.mi.lg().setCameraDistance(10000.0f);
                    break;
                }
                break;
            case 7:
                t = this.mi.q();
                break;
            case 8:
                t = this.mi.g();
                break;
            case 9:
                t = this.mi.jf();
                break;
            default:
                t = 0.0f;
                break;
        }
        this.eb.add(Keyframe.ofFloat(0.0f, t));
    }

    @Override // com.byazt.ly.st
    public TypeEvaluator re() {
        return new FloatEvaluator();
    }

    @Override // com.byazt.ly.st
    public void st(float f, String str) {
        this.eb.add(Keyframe.ofFloat(f, (this.ix.startsWith(eb.TRANSLATE.st()) || this.k == eb.BORDER_RADIUS) ? dm.st(this.st, com.byazt.brl.l.st(str, 0.0f)) : com.byazt.brl.l.st(str, 0.0f)));
    }
}
