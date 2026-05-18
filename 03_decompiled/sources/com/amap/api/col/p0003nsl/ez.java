package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.amap.api.navi.R;
import com.amap.api.navi.model.search.Tip;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ez extends BaseAdapter {

    /* renamed from: a, reason: collision with root package name */
    private Context f2599a;
    private List<Tip> b;
    private String c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        ImageView f2600a;
        TextView b;
        TextView c;
    }

    public ez(Context context) {
        this.f2599a = context;
    }

    public final void a(List<Tip> list) {
        this.b = list;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<Tip> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        a aVar;
        Tip item;
        int i2;
        int i3;
        try {
            if (view == null) {
                view = ib.a(this.f2599a, R.layout.amap_navi_lbs_search_result_item, null);
                aVar = new a();
                aVar.f2600a = (ImageView) view.findViewById(R.id.navi_sdk_image);
                aVar.b = (TextView) view.findViewById(R.id.navi_sdk_name);
                aVar.c = (TextView) view.findViewById(R.id.navi_sdk_adress);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            item = getItem(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (item == null) {
            return view;
        }
        String address = item.getAddress();
        String district = item.getDistrict();
        String typeCode = item.getTypeCode();
        if (TextUtils.isEmpty(this.c)) {
            i2 = -1;
            i3 = 0;
        } else {
            i2 = item.getName().indexOf(this.c);
            i3 = this.c.length() + i2;
        }
        if (i2 < 0 || i3 <= i2) {
            aVar.b.setText(item.getName());
        } else {
            SpannableString spannableString = new SpannableString(item.getName());
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#4B8CF1")), i2, i3, 17);
            aVar.b.setText(spannableString);
        }
        aVar.f2600a.setImageResource(R.drawable.amap_navi_location);
        if (!TextUtils.isEmpty(typeCode)) {
            int parseInt = Integer.parseInt(typeCode.split("\\|")[0]);
            if ((parseInt < 150700 || parseInt > 150703) && parseInt != 150500 && parseInt != 150501) {
                StringBuilder sb = new StringBuilder();
                if (TextUtils.isEmpty(district)) {
                    district = "";
                }
                sb.append(district);
                if (TextUtils.isEmpty(address)) {
                    address = "";
                }
                sb.append(address);
                aVar.c.setText(sb.toString());
            }
            if (!TextUtils.isEmpty(address)) {
                aVar.c.setText(address);
            } else if (!TextUtils.isEmpty(district)) {
                aVar.c.setText(district);
            }
            if (parseInt == 150700) {
                aVar.f2600a.setImageResource(R.drawable.default_search_homepage_history_bus);
            } else if (parseInt == 150500) {
                aVar.f2600a.setImageResource(R.drawable.default_search_homepage_history_subway);
            }
        } else if (!TextUtils.isEmpty(address)) {
            aVar.c.setText(address);
        } else if (!TextUtils.isEmpty(district)) {
            aVar.c.setText(district);
        }
        return view;
    }

    public final void a(String str) {
        this.c = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Tip getItem(int i) {
        List<Tip> list = this.b;
        if (list != null) {
            return list.get(i);
        }
        return null;
    }
}
