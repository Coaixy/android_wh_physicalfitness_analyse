package com.byazt.mr;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.widget.ImageView;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 71})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class t implements sl, Function {
    public sl ix;
    public Function st;

    public t(sl slVar) {
        this.ix = slVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        switch (((Integer) ((SparseArray) obj).get(0)).intValue()) {
            case 1:
                return Boolean.valueOf(this.ix.cancelRequest());
            case 2:
                return this.ix.getUrl();
            case 3:
                return Integer.valueOf(this.ix.getWidth());
            case 4:
                return Integer.valueOf(this.ix.getHeight());
            case 5:
                return this.ix.getScaleType();
            case 6:
                return this.ix.getRawCacheKey();
            case 7:
                return this.ix.getMemoryCacheKey();
            case 8:
                return this.ix.getBitmapConfig();
            default:
                return null;
        }
    }

    @Override // com.byazt.mr.sl
    public boolean cancelRequest() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.mr.sl
    public Bitmap.Config getBitmapConfig() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (Bitmap.Config) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.sl
    public int getHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.mr.sl
    public String getMemoryCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.sl
    public String getRawCacheKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.sl
    public ImageView.ScaleType getScaleType() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (ImageView.ScaleType) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.sl
    public String getUrl() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.mr.sl
    public int getWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    public t(Function function) {
        this.st = function;
    }
}
