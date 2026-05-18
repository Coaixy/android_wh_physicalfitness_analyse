package com.byazt.us;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 176, 44})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements l {
    public Function st;

    public k(Function function) {
        this.st = function;
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.l
    public lg createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, context);
        sparseArray.put(2, Boolean.valueOf(z));
        sparseArray.put(3, Long.valueOf(j));
        sparseArray.put(5, jSONObject);
        sparseArray.put(6, looper);
        ?? apply = this.st.apply(sparseArray);
        v vVar = apply;
        if (apply != 0) {
            vVar = new v((Function) apply);
        }
        return vVar;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.l
    public lg createTTVideoPlayer(Context context, String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, context);
        sparseArray.put(2, str);
        ?? apply = this.st.apply(sparseArray);
        v vVar = apply;
        if (apply != 0) {
            vVar = new v((Function) apply);
        }
        return vVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.l
    public st createVideoCacheDir() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        ?? apply = this.st.apply(sparseArray);
        ix ixVar = apply;
        if (apply != 0) {
            ixVar = new ix((Function) apply);
        }
        return ixVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.us.l
    public sl createVideoPreload() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        ?? apply = this.st.apply(sparseArray);
        ax axVar = apply;
        if (apply != 0) {
            axVar = new ax((Function) apply);
        }
        return axVar;
    }

    public int getLiveSupportCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.l
    public boolean isTTVideoOk() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.l
    public void openDebugLog(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.l
    public void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, context);
        sparseArray.put(2, str);
        sparseArray.put(3, Integer.valueOf(i));
        sparseArray.put(4, strArr);
        sparseArray.put(5, jArr);
        sparseArray.put(6, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }
}
