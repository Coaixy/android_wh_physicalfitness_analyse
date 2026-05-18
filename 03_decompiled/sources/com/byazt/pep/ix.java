package com.byazt.pep;

import android.app.Dialog;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.byazt.hd.ax;
import com.byazt.uj.re;
import java.lang.reflect.Field;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1358, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public st ix;
    public final com.byazt.su.ix st;

    @com.byazt.od.st(st = {0, 1, 1358, 293})
    /* renamed from: com.byazt.pep.ix$ix, reason: collision with other inner class name */
    public static final class C0246ix implements AdapterView.OnItemClickListener {
        public final AdapterView.OnItemClickListener ix;
        public final ix st;

        private com.byazt.su.l st(Object obj) {
            Object obj2;
            if (obj == null) {
                return null;
            }
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            for (int i = 0; i < declaredFields.length; i++) {
                try {
                    declaredFields[i].setAccessible(true);
                    obj2 = declaredFields[i].get(obj);
                } catch (Exception e) {
                    ax.st(e);
                }
                if (obj2 instanceof re) {
                    return new com.byazt.su.l(((re) obj2).st(), ((re) obj2).ix());
                }
                continue;
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.widget.Adapter] */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            ?? adapter = adapterView.getAdapter();
            if (adapter != 0) {
                Object item = adapter.getItem(i);
                if (item instanceof Function) {
                    this.st.st(st(item));
                }
            }
            AdapterView.OnItemClickListener onItemClickListener = this.ix;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i, j);
            }
        }

        private C0246ix(AdapterView.OnItemClickListener onItemClickListener, ix ixVar) {
            this.st = ixVar;
            this.ix = onItemClickListener;
        }
    }

    public interface st {
        void st(re reVar);
    }

    public ix(com.byazt.su.ix ixVar) {
        this.st = ixVar;
    }

    public void st(re reVar) {
        if (this.st != null && reVar != null) {
            com.byazt.pep.st.st().st(this.st, reVar);
        }
        st stVar = this.ix;
        if (stVar != null) {
            stVar.st(reVar);
        }
    }

    public static final void st(com.byazt.su.ix ixVar, Dialog dialog, Integer[] numArr) {
        st(ixVar, dialog, numArr, null);
    }

    public static final void st(com.byazt.su.ix ixVar, Dialog dialog, Integer[] numArr, st stVar) {
        if (numArr == null || numArr.length <= 0) {
            return;
        }
        ix ixVar2 = new ix(ixVar);
        ixVar2.ix = stVar;
        for (Integer num : numArr) {
            View findViewById = dialog.findViewById(num.intValue());
            if (findViewById instanceof ListView) {
                ListView listView = (ListView) findViewById;
                listView.setOnItemClickListener(new C0246ix(listView.getOnItemClickListener(), ixVar2));
            }
        }
    }
}
