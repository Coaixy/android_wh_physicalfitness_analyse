package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.navi.R;
import com.amap.api.navi.model.AMapNaviRouteGuideGroup;
import com.amap.api.navi.model.AMapNaviRouteGuideSegment;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ey extends BaseExpandableListAdapter {

    /* renamed from: a, reason: collision with root package name */
    private List<AMapNaviRouteGuideGroup> f2596a;
    private Context b;
    private int[] c = {R.drawable.amap_navi_action0, R.drawable.amap_navi_action0, R.drawable.amap_navi_action2, R.drawable.amap_navi_action3, R.drawable.amap_navi_action4, R.drawable.amap_navi_action5, R.drawable.amap_navi_action6, R.drawable.amap_navi_action7, R.drawable.amap_navi_action8, R.drawable.amap_navi_action9, R.drawable.amap_navi_action10, R.drawable.amap_navi_action11, R.drawable.amap_navi_action12, R.drawable.amap_navi_action13, R.drawable.amap_navi_action14, R.drawable.amap_navi_action9};

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        ImageView f2597a;
        TextView b;
        View c;
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        ImageView f2598a;
        TextView b;
        TextView c;
        TextView d;
        TextView e;
        ImageView f;
        View g;
    }

    public ey(Context context, List<AMapNaviRouteGuideGroup> list) {
        this.b = context;
        this.f2596a = list;
    }

    private static int a(int i) {
        return i == -1 ? R.drawable.amap_navi_action_start : i == -2 ? R.drawable.amap_navi_action_end : R.drawable.amap_navi_action0;
    }

    private int b(int i) {
        try {
            return i > 15 ? this.c[9] : i < 0 ? a(i) : this.c[i];
        } catch (Exception e) {
            e.printStackTrace();
            return R.drawable.amap_navi_action0;
        }
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getChild(int i, int i2) {
        return this.f2596a.get(i).getSegments().get(i2);
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getChildId(int i, int i2) {
        return i2;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getChildView(int i, int i2, boolean z, View view, ViewGroup viewGroup) {
        a aVar;
        try {
            if (view == null) {
                view = ib.a(this.b, R.layout.amap_navi_lbs_naviguide_item_child, null);
                aVar = new a();
                aVar.f2597a = (ImageView) view.findViewById(R.id.navi_sdk_iv_childIcon);
                aVar.b = (TextView) view.findViewById(R.id.navi_sdk_tv_childDetail);
                aVar.c = view.findViewById(R.id.navi_sdk_line);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            AMapNaviRouteGuideSegment aMapNaviRouteGuideSegment = this.f2596a.get(i).getSegments().get(i2);
            if (aMapNaviRouteGuideSegment != null) {
                aVar.f2597a.setBackgroundResource(b(aMapNaviRouteGuideSegment.getStepIconType()));
                aVar.b.setText(aMapNaviRouteGuideSegment.getDescription());
            }
            aVar.c.setVisibility(z ? 0 : 8);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getChildrenCount(int i) {
        return this.f2596a.get(i).getSegments().size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final Object getGroup(int i) {
        return this.f2596a.get(i);
    }

    @Override // android.widget.ExpandableListAdapter
    public final int getGroupCount() {
        return this.f2596a.size();
    }

    @Override // android.widget.ExpandableListAdapter
    public final long getGroupId(int i) {
        return i;
    }

    @Override // android.widget.ExpandableListAdapter
    public final View getGroupView(int i, boolean z, View view, ViewGroup viewGroup) {
        b bVar;
        try {
            if (view == null) {
                view = ib.a(this.b, R.layout.amap_navi_lbs_naviguide_item_group, null);
                bVar = new b();
                bVar.f2598a = (ImageView) view.findViewById(R.id.navi_sdk_iv_groupIcon);
                bVar.b = (TextView) view.findViewById(R.id.navi_sdk_tv_before);
                bVar.c = (TextView) view.findViewById(R.id.navi_sdk_tv_groupName);
                bVar.d = (TextView) view.findViewById(R.id.navi_sdk_tv_after);
                bVar.e = (TextView) view.findViewById(R.id.navi_sdk_tv_groupDetail);
                bVar.f = (ImageView) view.findViewById(R.id.navi_sdk_iv_action);
                bVar.g = view.findViewById(R.id.navi_sdk_line);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            AMapNaviRouteGuideGroup aMapNaviRouteGuideGroup = this.f2596a.get(i);
            if (aMapNaviRouteGuideGroup != null) {
                int groupIconType = aMapNaviRouteGuideGroup.getGroupIconType();
                bVar.f2598a.setBackgroundResource(b(groupIconType));
                bVar.c.setText(aMapNaviRouteGuideGroup.getGroupName());
                if (groupIconType != -1 && groupIconType != -2) {
                    bVar.b.setVisibility(8);
                    bVar.d.setVisibility(8);
                    bVar.e.setVisibility(0);
                    StringBuilder sb = new StringBuilder();
                    sb.append(hx.a(aMapNaviRouteGuideGroup.getGroupLen()));
                    sb.append(PPSLabelView.Code);
                    if (aMapNaviRouteGuideGroup.getTrafficLightsCount() > 0) {
                        sb.append("红绿灯");
                        sb.append(aMapNaviRouteGuideGroup.getTrafficLightsCount());
                        sb.append("个");
                    }
                    bVar.e.setText(sb.toString());
                    bVar.f.setVisibility(0);
                    if (z) {
                        bVar.f.setBackgroundResource(R.drawable.amap_navi_up);
                        bVar.g.setVisibility(8);
                    } else {
                        bVar.f.setBackgroundResource(R.drawable.amap_navi_down);
                        bVar.g.setVisibility(0);
                    }
                }
                bVar.e.setVisibility(8);
                bVar.f.setVisibility(8);
                bVar.b.setVisibility(0);
                if (groupIconType == -1) {
                    bVar.b.setText(this.b.getResources().getString(R.string.amap_navi_poi_input_type_start));
                    bVar.d.setVisibility(0);
                    bVar.d.setText(this.b.getResources().getString(R.string.amap_navi_guide_from));
                } else {
                    bVar.d.setVisibility(8);
                    bVar.b.setText(this.b.getResources().getString(R.string.amap_navi_guide_end));
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return view;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.ExpandableListAdapter
    public final boolean isChildSelectable(int i, int i2) {
        return false;
    }
}
