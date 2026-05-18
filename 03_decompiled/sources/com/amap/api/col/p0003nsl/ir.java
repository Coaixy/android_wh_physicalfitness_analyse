package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapManager;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.amap.api.navi.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ir extends BaseExpandableListAdapter implements ExpandableListView.OnGroupCollapseListener, ExpandableListView.OnGroupExpandListener {
    private boolean[] b;
    private Context c;
    private iw d;
    private iy f;
    private OfflineMapManager g;
    private List<OfflineMapProvince> e = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    List<OfflineMapProvince> f2775a = new ArrayList();

    public final class a {

        /* renamed from: a, reason: collision with root package name */
        public iw f2777a;

        public a() {
        }
    }

    public ir(Context context, iy iyVar, OfflineMapManager offlineMapManager, List<OfflineMapProvince> list) {
        this.c = context;
        this.f = iyVar;
        this.g = offlineMapManager;
        if (list != null && list.size() > 0) {
            this.e.clear();
            this.e.addAll(list);
            for (OfflineMapProvince offlineMapProvince : this.e) {
                if (offlineMapProvince != null && offlineMapProvince.getDownloadedCityList().size() > 0) {
                    this.f2775a.add(offlineMapProvince);
                }
            }
        }
        this.b = new boolean[this.f2775a.size()];
    }

    public final void b() {
        try {
            for (int size = this.f2775a.size(); size > 0; size--) {
                OfflineMapProvince offlineMapProvince = this.f2775a.get(size - 1);
                if (offlineMapProvince.getDownloadedCityList().size() == 0) {
                    this.f2775a.remove(offlineMapProvince);
                }
            }
            this.b = new boolean[this.f2775a.size()];
            notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        return this.f2775a.get(i).getDownloadedCityList().get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        a aVar;
        if (view != null) {
            aVar = (a) view.getTag();
        } else {
            aVar = new a();
            iw iwVar = new iw(this.c, this.g);
            this.d = iwVar;
            iwVar.a(2);
            view = this.d.a();
            aVar.f2777a = this.d;
            view.setTag(aVar);
        }
        OfflineMapProvince offlineMapProvince = this.f2775a.get(i);
        if (i2 < offlineMapProvince.getDownloadedCityList().size()) {
            final OfflineMapCity offlineMapCity = offlineMapProvince.getDownloadedCityList().get(i2);
            aVar.f2777a.a(offlineMapCity);
            view.setOnClickListener(new View.OnClickListener() { // from class: com.amap.api.col.3nsl.ir.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ir.this.f.a(offlineMapCity);
                }
            });
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        return this.f2775a.get(i).getDownloadedCityList().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return this.f2775a.get(i).getProvinceName();
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        return this.f2775a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = (RelativeLayout) ja.a(this.c, R.layout.amap_navi_api_hudlayout_land);
        }
        TextView textView = (TextView) view.findViewById(R.dimen.amap_navi_text_size_normal);
        ImageView imageView = (ImageView) view.findViewById(R.dimen.amap_navi_text_size_big);
        textView.setText(this.f2775a.get(i).getProvinceName());
        if (this.b[i]) {
            imageView.setImageDrawable(ja.a().getDrawable(R.drawable.amap_navi_action1));
        } else {
            imageView.setImageDrawable(ja.a().getDrawable(R.drawable.amap_navi_action10));
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return true;
    }

    @Override // android.widget.ExpandableListView.OnGroupCollapseListener
    public final void onGroupCollapse(int i) {
        this.b[i] = false;
    }

    @Override // android.widget.ExpandableListView.OnGroupExpandListener
    public final void onGroupExpand(int i) {
        this.b[i] = true;
    }

    public final void a() {
        for (OfflineMapProvince offlineMapProvince : this.e) {
            if (offlineMapProvince.getDownloadedCityList().size() > 0 && !this.f2775a.contains(offlineMapProvince)) {
                this.f2775a.add(offlineMapProvince);
            }
        }
        this.b = new boolean[this.f2775a.size()];
        notifyDataSetChanged();
    }
}
