package com.byazt.hh;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1050, 44})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class k implements l, Function {
    public l ix;
    public Function st;

    public k(l lVar) {
        this.ix = lVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return this.ix.getInitBridge();
            case 2:
                return this.ix.getClassName();
            case 3:
                return this.ix.getAdnVersionListKey();
            case 4:
                return this.ix.getAdnVersion();
            case 5:
                this.ix.saveManager((Function) sparseArray.get(1));
                return null;
            case 6:
                return this.ix.getManager();
            case 7:
                this.ix.saveUnSupportVersion((String) sparseArray.get(1));
                return null;
            case 8:
                return this.ix.getUnSupportVersion();
            case 9:
                return this.ix.getAdnName();
            default:
                return null;
        }
    }

    @Override // com.byazt.hh.l
    public String getAdnName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public String getAdnVersion() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public String getAdnVersionListKey() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public String getClassName() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public Function getInitBridge() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return (Function) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public Function getManager() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return (Function) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public String getUnSupportVersion() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public void saveManager(Function function) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, function);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.hh.l
    public void saveUnSupportVersion(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    public k(Function function) {
        this.st = function;
    }
}
