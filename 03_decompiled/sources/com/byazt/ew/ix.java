package com.byazt.ew;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

@com.byazt.od.st(st = {0, 1, 839, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class ix {
    public DataSetObserver ix;
    public final DataSetObservable st = new DataSetObservable();

    public Parcelable ix() {
        return null;
    }

    public void l() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.ix;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.st.notifyChanged();
    }

    public float st(int i) {
        return 1.0f;
    }

    public abstract int st();

    public abstract boolean st(View view, Object obj);

    public int st(Object obj) {
        return -1;
    }

    public Object st(ViewGroup viewGroup, int i) {
        return st((View) viewGroup, i);
    }

    public void st(ViewGroup viewGroup, int i, Object obj) {
        st((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object st(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void st(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void st(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.ix = dataSetObserver;
        }
    }
}
