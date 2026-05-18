package com.opos.mobad.ui.b;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a implements com.opos.mobad.ui.b.d {

    /* renamed from: a, reason: collision with root package name */
    ListView f9625a;
    c b;

    /* renamed from: com.opos.mobad.ui.b.a$a, reason: collision with other inner class name */
    public static class C1003a {

        /* renamed from: a, reason: collision with root package name */
        public final String f9626a;
        public final String b;

        public C1003a(String str, String str2) {
            this.f9626a = str;
            this.b = str2;
        }
    }

    public static class b extends RelativeLayout {

        /* renamed from: a, reason: collision with root package name */
        private TextView f9627a;
        private TextView b;

        public b(Context context) {
            super(context);
            a(context);
        }

        private void a(Context context) {
            int a2 = com.opos.cmn.an.h.f.a.a(context, 12.0f);
            int a3 = com.opos.cmn.an.h.f.a.a(context, 24.0f);
            setPadding(a3, a2, a3, a2);
            TextView textView = new TextView(getContext());
            this.f9627a = textView;
            textView.setId(View.generateViewId());
            this.f9627a.setTextColor(Color.parseColor("#D9000000"));
            this.f9627a.setTextSize(1, 16.0f);
            this.f9627a.setGravity(17);
            this.f9627a.setGravity(51);
            this.f9627a.setLineSpacing(com.opos.cmn.an.h.f.a.a(getContext(), 4.0f), 1.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(10);
            addView(this.f9627a, layoutParams);
            TextView textView2 = new TextView(getContext());
            this.b = textView2;
            textView2.setTextColor(Color.parseColor("#C4000000"));
            this.b.setTextSize(1, 12.0f);
            this.b.setGravity(17);
            this.b.setGravity(51);
            this.b.setLineSpacing(com.opos.cmn.an.h.f.a.a(getContext(), 4.0f), 1.0f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(3, this.f9627a.getId());
            layoutParams2.topMargin = com.opos.cmn.an.h.f.a.a(context, 3.0f);
            addView(this.b, layoutParams2);
        }

        public void a(C1003a c1003a) {
            TextView textView;
            int i;
            if (c1003a == null) {
                return;
            }
            this.f9627a.setText(TextUtils.isEmpty(c1003a.f9626a) ? "" : c1003a.f9626a);
            if (TextUtils.isEmpty(c1003a.b)) {
                textView = this.b;
                i = 8;
            } else {
                this.b.setText(c1003a.b);
                textView = this.b;
                i = 0;
            }
            textView.setVisibility(i);
        }
    }

    public static class c extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private List<C1003a> f9628a = new ArrayList();

        public void a(List<C1003a> list) {
            this.f9628a.clear();
            this.f9628a.addAll(list);
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f9628a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return this.f9628a.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            C1003a c1003a = (C1003a) getItem(i);
            d a2 = d.a(view, viewGroup);
            a2.f9629a.a(c1003a);
            return a2.f9629a;
        }
    }

    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public final b f9629a;

        private d(b bVar) {
            this.f9629a = bVar;
        }

        public static final d a(View view, View view2) {
            if (view != null) {
                return (d) view.getTag();
            }
            b bVar = new b(view2.getContext());
            d dVar = new d(bVar);
            bVar.setTag(dVar);
            return dVar;
        }
    }

    public a(Context context) {
        ListView listView = new ListView(context);
        this.f9625a = listView;
        listView.setDividerHeight(0);
        c cVar = new c();
        this.b = cVar;
        this.f9625a.setAdapter((ListAdapter) cVar);
    }

    @Override // com.opos.mobad.ui.b.d
    public int a() {
        return 1;
    }

    @Override // com.opos.mobad.ui.b.d
    public View b() {
        return this.f9625a;
    }

    @Override // com.opos.mobad.ui.b.d
    public void c() {
    }

    public static List<C1003a> b(Map<String, String> map) {
        com.opos.cmn.an.f.a.b("ComplianceListView", "transformMapToList = " + map);
        ArrayList arrayList = new ArrayList();
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(new C1003a(entry.getKey(), entry.getValue()));
            }
        }
        return arrayList;
    }

    @Override // com.opos.mobad.ui.b.d
    public void a(String str) {
    }

    @Override // com.opos.mobad.ui.b.d
    public void a(Map<String, String> map) {
        this.b.a(b(map));
    }
}
