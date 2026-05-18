package com.byazt.mr;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.widget.ImageView;
import com.byazt.zx.ATSKeep;
import java.util.concurrent.ExecutorService;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1695, 185})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek implements ax, Function {
    public ax ix;
    public Function st;

    public ek(ax axVar) {
        this.ix = axVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object obj2 = sparseArray.get(1);
                Object obj3 = sparseArray.get(2);
                if (obj2 != null) {
                    obj2 = new c((Function) obj2);
                }
                sl slVar = this.ix.to((x) obj2, ((Integer) obj3).intValue());
                return slVar != null ? new t(slVar) : slVar;
            case 2:
                Object obj4 = sparseArray.get(1);
                if (obj4 != null) {
                    obj4 = new c((Function) obj4);
                }
                sl slVar2 = this.ix.to((x) obj4);
                return slVar2 != null ? new t(slVar2) : slVar2;
            case 3:
                sl slVar3 = this.ix.to((ImageView) sparseArray.get(1));
                return slVar3 != null ? new t(slVar3) : slVar3;
            case 4:
                return this.ix.from((String) sparseArray.get(1));
            case 5:
                return this.ix.key((String) sparseArray.get(1));
            case 6:
                Object obj5 = sparseArray.get(1);
                if (obj5 != null) {
                    obj5 = new l((Function) obj5);
                }
                return this.ix.cache((ix) obj5);
            case 7:
                return this.ix.cacheDir((String) sparseArray.get(1));
            case 8:
                return this.ix.scaleType((ImageView.ScaleType) sparseArray.get(1));
            case 9:
                return this.ix.config((Bitmap.Config) sparseArray.get(1));
            case 10:
                return this.ix.width(((Integer) sparseArray.get(1)).intValue());
            case 11:
                return this.ix.height(((Integer) sparseArray.get(1)).intValue());
            case 12:
                return this.ix.type(((Integer) sparseArray.get(1)).intValue());
            case 13:
                Object obj6 = sparseArray.get(1);
                if (obj6 != null) {
                    obj6 = new ab((Function) obj6);
                }
                return this.ix.track((z) obj6);
            case 14:
                return this.ix.headers(((Boolean) sparseArray.get(1)).booleanValue());
            case 15:
                return this.ix.requestTime(((Boolean) sparseArray.get(1)).booleanValue());
            case 16:
                return this.ix.runIn((ExecutorService) sparseArray.get(1));
            case 17:
                Object obj7 = sparseArray.get(1);
                if (obj7 != null) {
                    obj7 = new v((Function) obj7);
                }
                return this.ix.converter((m) obj7);
            case 18:
                return this.ix.maxWidth(((Integer) sparseArray.get(1)).intValue());
            case 19:
                return this.ix.maxHeight(((Integer) sparseArray.get(1)).intValue());
            case 20:
                return this.ix.sync(((Boolean) sparseArray.get(1)).booleanValue());
            case 21:
                Object obj8 = sparseArray.get(1);
                if (obj8 != null) {
                    obj8 = new jf((Function) obj8);
                }
                return this.ix.loadSetp((g) obj8);
            default:
                return null;
        }
    }

    @Override // com.byazt.mr.ax
    public ax cache(ix ixVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        if (ixVar != null) {
            ixVar = new l(ixVar);
        }
        sparseArray.put(1, ixVar);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax cacheDir(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax config(Bitmap.Config config) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        sparseArray.put(1, config);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax converter(m mVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        if (mVar != null) {
            mVar = new v(mVar);
        }
        sparseArray.put(1, mVar);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax from(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax headers(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax height(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax key(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax loadSetp(g gVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        if (gVar != null) {
            gVar = new jf(gVar);
        }
        sparseArray.put(1, gVar);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax maxHeight(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax maxWidth(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax requestTime(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax runIn(ExecutorService executorService) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, executorService);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax scaleType(ImageView.ScaleType scaleType) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        sparseArray.put(1, scaleType);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax sync(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
        return this;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.mr.ax
    public sl to(ImageView imageView) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, imageView);
        ?? apply = this.st.apply(sparseArray);
        t tVar = apply;
        if (apply != 0) {
            tVar = new t((Function) apply);
        }
        return tVar;
    }

    @Override // com.byazt.mr.ax
    public ax track(z zVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        if (zVar != null) {
            zVar = new ab(zVar);
        }
        sparseArray.put(1, zVar);
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax type(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
        return this;
    }

    @Override // com.byazt.mr.ax
    public ax width(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
        return this;
    }

    public ek(Function function) {
        this.st = function;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.mr.ax
    public sl to(x xVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        if (xVar != null) {
            xVar = new c(xVar);
        }
        sparseArray.put(1, xVar);
        ?? apply = this.st.apply(sparseArray);
        t tVar = apply;
        if (apply != 0) {
            tVar = new t((Function) apply);
        }
        return tVar;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.function.Function] */
    @Override // com.byazt.mr.ax
    public sl to(x xVar, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (xVar != null) {
            xVar = new c(xVar);
        }
        sparseArray.put(1, xVar);
        sparseArray.put(2, Integer.valueOf(i));
        ?? apply = this.st.apply(sparseArray);
        t tVar = apply;
        if (apply != 0) {
            tVar = new t((Function) apply);
        }
        return tVar;
    }
}
