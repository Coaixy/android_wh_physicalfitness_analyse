package com.byazt.ka;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.byazt.od.st;
import com.byazt.pep.ix;
import com.byazt.uj.re;

@st(st = {0, 1, 160, 2383})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class TTDislikeScrollListView extends ListView {
    public AdapterView.OnItemClickListener ix;
    public AdapterView.OnItemClickListener l;
    public ix st;

    public TTDislikeScrollListView(Context context) {
        super(context);
        this.l = new AdapterView.OnItemClickListener() { // from class: com.byazt.ka.TTDislikeScrollListView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (TTDislikeScrollListView.this.getAdapter() == null || TTDislikeScrollListView.this.getAdapter().getItem(i) == null || !(TTDislikeScrollListView.this.getAdapter().getItem(i) instanceof re)) {
                    throw new IllegalArgumentException("adapter数据异常，必须为FilterWord");
                }
                re reVar = (re) TTDislikeScrollListView.this.getAdapter().getItem(i);
                if (reVar.mi()) {
                    return;
                }
                if (TTDislikeScrollListView.this.ix != null) {
                    TTDislikeScrollListView.this.ix.onItemClick(adapterView, view, i, j);
                }
                if (TTDislikeScrollListView.this.st != null) {
                    TTDislikeScrollListView.this.st.st(reVar);
                }
            }
        };
        st();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(536870911, Integer.MIN_VALUE));
    }

    public void setDislikeController(ix ixVar) {
        this.st = ixVar;
    }

    @Override // android.widget.AdapterView
    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.ix = onItemClickListener;
    }

    private void st() {
        super.setOnItemClickListener(this.l);
    }
}
