package com.amap.api.col.p0003nsl;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.amap.api.col.p0003nsl.fk;
import com.amap.api.col.p0003nsl.fo;
import com.amap.api.maps.model.LatLng;
import com.amap.api.navi.AmapRouteActivity;
import com.amap.api.navi.R;
import com.amap.api.navi.model.NaviLatLng;
import com.amap.api.navi.model.NaviPoi;
import com.amap.api.navi.model.search.LatLonPoint;
import com.amap.api.navi.model.search.Tip;
import com.amap.api.navi.view.LoadingView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fh extends et implements TextWatcher, AdapterView.OnItemClickListener, fk.a, fo.a {
    private String d;
    private String e;
    private int f;
    private int g;
    private ListView h;
    private ez i;
    private fq j;
    private LinkedList<Tip> k;
    private AutoCompleteTextView l;
    private ImageView m;
    private View n;
    private TextView o;
    private LoadingView p;
    private ImageView q;
    private TextView r;
    private Dialog s;
    private InputMethodManager t;

    public fh(AmapRouteActivity amapRouteActivity) {
        super(amapRouteActivity);
        this.d = "输入起点";
        this.e = "";
        this.t = null;
    }

    private void g() {
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.c.findViewById(R.id.navi_sdk_search_input);
        this.l = autoCompleteTextView;
        a(autoCompleteTextView);
        this.h = (ListView) this.c.findViewById(R.id.navi_sdk_resultList);
        this.o = (TextView) this.c.findViewById(R.id.navi_sdk_tv_msg);
        this.m = (ImageView) this.c.findViewById(R.id.navi_sdk_rl_iv_back);
        this.n = this.c.findViewById(R.id.navi_sdk_rl_iv_loc);
        this.p = (LoadingView) this.c.findViewById(R.id.navi_sdk_loading);
        this.q = (ImageView) this.c.findViewById(R.id.navi_sdk_iv_clean);
        this.i = new ez(this.f2585a);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.o.setVisibility(8);
        this.p.setVisibility(8);
        TextView textView = new TextView(this.f2585a);
        this.r = textView;
        textView.setLayoutParams(new AbsListView.LayoutParams(-1, hx.a(this.f2585a, 40)));
        this.r.setGravity(17);
        this.r.setText("清除历史搜索记录");
        this.r.setTextColor(Color.parseColor("#4287FF"));
        this.r.setOnClickListener(this);
        this.h.addFooterView(this.r);
        this.h.setOnItemClickListener(this);
        this.h.setCacheColorHint(0);
        this.h.setAdapter((ListAdapter) this.i);
        this.l.addTextChangedListener(this);
        this.l.setHint(this.d);
        this.l.setText(this.e);
        this.l.selectAll();
        this.l.setFocusable(true);
        this.l.setFocusableInTouchMode(true);
        this.l.setSelection(this.e.length());
    }

    private void h() {
        this.t.hideSoftInputFromWindow(this.l.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.l.requestFocus();
        this.t.showSoftInput(this.l, 2);
    }

    private void j() {
        this.k.clear();
        this.i.a(this.k);
        this.i.notifyDataSetChanged();
        this.r.setVisibility(8);
        fz.a(this.f2585a, (fq) null);
    }

    private void k() {
        try {
            if (this.s == null) {
                Dialog dialog = new Dialog(this.f2585a);
                this.s = dialog;
                dialog.requestWindowFeature(1);
                this.s.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            View a2 = ib.a(this.f2585a, R.layout.amap_navi_lbs_exit_dialog, null);
            TextView textView = (TextView) a2.findViewById(R.id.navi_sdk_strategy_select_title);
            TextView textView2 = (TextView) a2.findViewById(R.id.navi_sdk_lbs_dialog_cancle);
            TextView textView3 = (TextView) a2.findViewById(R.id.navi_sdk_lbs_dialog_ok);
            textView2.setOnClickListener(this);
            textView3.setOnClickListener(this);
            textView.setText("是否要清除历史搜索记录？");
            textView2.setText("取消");
            textView3.setText("确定");
            this.s.setContentView(a2);
            this.s.setCancelable(false);
            this.s.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void b() {
        new Handler().postDelayed(new Runnable() { // from class: com.amap.api.col.3nsl.fh.2
            @Override // java.lang.Runnable
            public final void run() {
                fh.this.i();
            }
        }, 200L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void c() {
        h();
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final boolean d() {
        a((NaviPoi) null);
        return false;
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final View f() {
        View a2 = ib.a(this.f2585a, R.layout.amap_navi_lbs_activity_search, null);
        this.c = a2;
        return a2;
    }

    @Override // com.amap.api.col.p0003nsl.et, android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (view.getId() == 2147479834) {
                NaviPoi a2 = this.f2585a.getSearchResult().a();
                if (a2 == null) {
                    gb.b(this.f2585a, "您没有开启GPS，无法定位到当前位置");
                    return;
                } else {
                    a(a2);
                    return;
                }
            }
            if (view.getId() == 2147479833) {
                this.l.setText("");
                return;
            }
            if (view == this.r) {
                k();
                return;
            }
            if (view.getId() == 2147479831) {
                d();
                return;
            }
            if (view.getId() == 2147479646) {
                this.s.dismiss();
            } else if (view.getId() == 2147479648) {
                j();
                this.s.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        try {
            Tip tip = (Tip) adapterView.getItemAtPosition(i);
            if (tip != null) {
                a(new NaviPoi(tip.getName(), new LatLng(tip.getPoint().getLatitude(), tip.getPoint().getLongitude()), tip.getPoiID()));
                a(tip);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        try {
            String trim = charSequence.toString().trim();
            if (hx.b((Context) this.f2585a)) {
                if (this.o.getVisibility() == 0) {
                    this.o.setVisibility(8);
                }
                this.i.a(trim);
                if (!TextUtils.isEmpty(trim)) {
                    a(true);
                    fl flVar = new fl(trim);
                    flVar.a(ew.f2595a);
                    NaviLatLng a2 = gt.a(this.f2585a.getApplicationContext());
                    if (a2 != null) {
                        flVar.a(new LatLonPoint(a2.getLatitude(), a2.getLongitude()));
                    }
                    fk fkVar = new fk(this.f2585a.getApplicationContext(), flVar);
                    fkVar.a(this);
                    fkVar.a();
                }
            } else {
                this.o.setText("当前网络不可用，无法进行搜索");
                this.o.setVisibility(0);
                a(false);
            }
            if (TextUtils.isEmpty(trim)) {
                this.q.setVisibility(8);
                if (this.k.isEmpty()) {
                    this.r.setVisibility(8);
                    return;
                }
                this.i.a(this.k);
                this.i.notifyDataSetChanged();
                this.h.setVisibility(0);
                this.r.setVisibility(0);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c1, code lost:
    
        if (a(r4, r13) != false) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b(com.amap.api.navi.model.NaviPoi r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.p0003nsl.fh.b(com.amap.api.navi.model.NaviPoi):boolean");
    }

    private boolean c(NaviPoi naviPoi) {
        fb searchResult = this.f2585a.getSearchResult();
        int i = this.f;
        if (i == 0) {
            searchResult.b(naviPoi);
        } else if (i == 1) {
            searchResult.f(naviPoi);
        } else if (i == 2) {
            int i2 = this.g;
            if (i2 == 0) {
                searchResult.c(naviPoi);
            } else if (i2 == 1) {
                searchResult.d(naviPoi);
            } else if (i2 == 2) {
                searchResult.e(naviPoi);
            }
        }
        return (searchResult.b() == null || searchResult.f() == null) ? false : true;
    }

    @Override // com.amap.api.col.p0003nsl.et
    public final void a(Bundle bundle) {
        super.a(bundle);
        this.f2585a.setRequestedOrientation(1);
        this.t = (InputMethodManager) this.f2585a.getSystemService("input_method");
        if (bundle != null) {
            this.d = bundle.getString("hint", "请输入位置");
            this.e = bundle.getString("content", "");
            this.f = bundle.getInt("input_type", 0);
            this.g = bundle.getInt("input_type_mid", 0);
        }
        fq a2 = fz.a(this.f2585a);
        this.j = a2;
        if (a2 == null) {
            this.j = new fq();
        }
        LinkedList<Tip> a3 = this.j.a();
        this.k = a3;
        if (a3 == null) {
            this.k = new LinkedList<>();
        }
        g();
        View view = this.c;
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.amap.api.col.3nsl.fh.1
                @Override // java.lang.Runnable
                public final void run() {
                    fh.this.i();
                }
            }, 500L);
        }
    }

    private static void a(TextView textView) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setTextSelectHandle(R.drawable.amap_navi_text_select_handle_middle_mtrl_light);
            textView.setTextSelectHandleLeft(R.drawable.amap_navi_text_select_handle_left_mtrl_light);
            textView.setTextSelectHandleRight(R.drawable.amap_navi_text_select_handle_right_mtrl_light);
        }
    }

    @Override // com.amap.api.col.3nsl.fk.a
    public final void a(List<Tip> list, int i) {
        try {
            a(false);
            if (TextUtils.isEmpty(this.l.getText().toString())) {
                return;
            }
            this.q.setVisibility(0);
            if (i != 1000) {
                this.o.setText("出错了，请稍后重试");
                this.o.setVisibility(0);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Tip tip : list) {
                if (tip.getPoint() != null) {
                    arrayList.add(tip);
                }
            }
            if (arrayList.isEmpty()) {
                this.o.setText("抱歉，没有搜索到结果，请换个关键词试试");
                this.o.setVisibility(0);
                this.h.setVisibility(8);
            } else {
                this.i.a(arrayList);
                this.i.notifyDataSetChanged();
                this.h.setVisibility(0);
                this.r.setVisibility(8);
            }
        } catch (Throwable th) {
            this.o.setText("出错了，请稍后重试");
            this.o.setVisibility(0);
            th.printStackTrace();
        }
    }

    private void a(NaviPoi naviPoi) {
        try {
            h();
            Bundle bundle = new Bundle();
            bundle.putInt("from", 3);
            bundle.putInt("input_type", this.f);
            bundle.putInt("input_type_mid", this.g);
            bundle.putBoolean("needRecalculate", naviPoi != null && b(naviPoi) && c(naviPoi));
            this.f2585a.closeScr(bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static boolean a(NaviPoi naviPoi, NaviPoi naviPoi2) {
        if (naviPoi == null && naviPoi2 == null) {
            return true;
        }
        if (naviPoi != null && naviPoi2 != null) {
            boolean z = TextUtils.equals(naviPoi.getName(), naviPoi2.getName()) && TextUtils.equals(naviPoi.getPoiId(), naviPoi2.getPoiId());
            if ("我的位置".equals(naviPoi.getName()) && z) {
                return true;
            }
            if (naviPoi.getCoordinate() != null && naviPoi.getCoordinate().equals(naviPoi2.getCoordinate()) && z) {
                return true;
            }
            if (naviPoi.getCoordinate() == null && naviPoi2.getCoordinate() == null && z) {
                return true;
            }
        }
        return false;
    }

    private void a(boolean z) {
        try {
            if (z) {
                this.q.setVisibility(8);
                this.p.showLoading();
                this.p.setVisibility(0);
            } else {
                this.p.hideLoading();
                this.p.setVisibility(8);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(Tip tip) {
        int i = 0;
        while (true) {
            if (i >= this.k.size()) {
                i = -1;
                break;
            } else if (tip.getPoiID().trim().equals(this.k.get(i).getPoiID())) {
                break;
            } else {
                i++;
            }
        }
        if (i == 0) {
            return;
        }
        if (i > 0) {
            this.k.remove(i);
        } else if (this.k.size() >= 10) {
            this.k.removeLast();
        }
        this.k.addFirst(tip);
        this.j.a(this.k);
        fz.a(this.f2585a, this.j);
    }
}
