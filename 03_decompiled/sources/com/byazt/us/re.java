package com.byazt.us;

import android.util.SparseArray;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 176, 14})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re implements eb, Function {
    public eb ix;
    public Function st;

    public re(eb ebVar) {
        this.ix = ebVar;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                return Integer.valueOf(this.ix.getCode());
            case 2:
                this.ix.setCode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 3:
                return Integer.valueOf(this.ix.getExtraCode());
            case 4:
                this.ix.setExtraCode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 5:
                return this.ix.getMsg();
            case 6:
                this.ix.setMsg((String) sparseArray.get(1));
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.us.eb
    public int getCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.eb
    public int getExtraCode() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.eb
    public String getMsg() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.eb
    public void setCode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.eb
    public void setExtraCode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.eb
    public void setMsg(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        this.st.apply(sparseArray);
    }

    public re(Function function) {
        this.st = function;
    }
}
