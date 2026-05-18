package com.byazt.yk;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DNS_START_TIME, 13})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements st, Function {
    public st ix;
    public Function st;

    public ix(st stVar) {
        this.ix = stVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        int intValue = ((Integer) sparseArray.get(0)).intValue();
        if (intValue == 1) {
            return this.ix.encrypt((String) sparseArray.get(1));
        }
        if (intValue == 2) {
            return this.ix.decrypt((String) sparseArray.get(1));
        }
        if (intValue != 3) {
            return null;
        }
        return Integer.valueOf(this.ix.type());
    }

    @Override // com.byazt.yk.st
    public String decrypt(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.yk.st
    public String encrypt(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.yk.st
    public int type() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    public ix(Function function) {
        this.st = function;
    }
}
