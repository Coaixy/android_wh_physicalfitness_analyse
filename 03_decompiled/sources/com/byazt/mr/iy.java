package com.byazt.mr;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, TbsListener.ErrorCode.RENAME_EXCEPTION})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy implements e, Function {
    public e ix;
    public Function st;

    public iy(e eVar) {
        this.ix = eVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.ix.getCacheKey();
            case 2:
                return this.ix.getUrl();
            case 3:
                return this.ix.getResult();
            case 4:
                return this.ix.getOriginResult();
            case 5:
                this.ix.setResult(sparseArray.get(1));
                return null;
            case 6:
                return Integer.valueOf(this.ix.getWidth());
            case 7:
                return Integer.valueOf(this.ix.getHeight());
            case 8:
                return this.ix.getHeaders();
            case 9:
                return Boolean.valueOf(this.ix.isGif());
            case 10:
                return Boolean.valueOf(this.ix.isLocal());
            case 11:
                dm httpTime = this.ix.getHttpTime();
                return httpTime != null ? new lg(httpTime) : httpTime;
            case 12:
                return Integer.valueOf(this.ix.getFileSize());
            default:
                return null;
        }
    }

    @Override // com.byazt.mr.e
    public String getCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.e
    public int getFileSize() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.mr.e
    public Map getHeaders() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (Map) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.e
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.mr.e
    public dm getHttpTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        ?? apply = this.st.apply(sparseArray);
        lg lgVar = apply;
        if (apply != 0) {
            lgVar = new lg((Function) apply);
        }
        return lgVar;
    }

    @Override // com.byazt.mr.e
    public Object getOriginResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.e
    public Object getResult() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.e
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.e
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.mr.e
    public boolean isGif() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.e
    public boolean isLocal() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.e
    public void setResult(Object obj) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, obj);
        this.st.apply(sparseArray);
    }

    public iy(Function function) {
        this.st = function;
    }
}
