package com.byazt.ze;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1709, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl implements v {
    public Function st;

    public sl(Function function) {
        this.st = function;
    }

    public void clear() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.st.apply(sparseArray);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.ze.v
    public com.byazt.yk.l get(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        ?? apply = this.st.apply(sparseArray);
        com.byazt.yk.k kVar = apply;
        if (apply != 0) {
            kVar = new com.byazt.yk.k((Function) apply);
        }
        return kVar;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.ze.v
    public com.byazt.yk.st getEncrypt(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        ?? apply = this.st.apply(sparseArray);
        com.byazt.yk.ix ixVar = apply;
        if (apply != 0) {
            ixVar = new com.byazt.yk.ix((Function) apply);
        }
        return ixVar;
    }

    @Override // com.byazt.ze.v
    public void store() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        this.st.apply(sparseArray);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, java.util.function.Function] */
    public com.byazt.yk.l get(String str, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        ?? apply = this.st.apply(sparseArray);
        com.byazt.yk.k kVar = apply;
        if (apply != 0) {
            kVar = new com.byazt.yk.k((Function) apply);
        }
        return kVar;
    }
}
