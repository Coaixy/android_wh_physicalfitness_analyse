package com.byazt.ff;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1835, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb implements EventListener {
    public Function<SparseArray<Object>, Object> st;

    public eb(Function<SparseArray<Object>, Object> function) {
        this.st = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.EventListener
    public ValueSet onEvent(int i, Result result) {
        if (this.st == null) {
            return null;
        }
        Object apply = this.st.apply(com.byazt.kz.k.st().st(i).st(-99999979, result != null ? com.byazt.kz.eb.st().st(result.code()).st(result.isSuccess()).st(result.message()).st(new st(result.values())).ix() : null).st(SparseArray.class).ix());
        if (apply instanceof SparseArray) {
            return com.byazt.gzg.st.ix((SparseArray<Object>) apply);
        }
        return null;
    }
}
