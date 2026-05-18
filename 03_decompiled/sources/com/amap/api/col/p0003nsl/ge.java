package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.amap.api.navi.R;
import com.amap.api.navi.enums.NaviForbidType;
import com.amap.api.navi.enums.NaviLimitType;
import com.amap.api.navi.model.AMapNaviForbiddenInfo;
import com.amap.api.navi.model.AMapNaviLimitInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ge extends PopupWindow implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private ImageView f2639a;
    private TextView b;
    private TextView c;
    private View d;
    private TextView e;
    private TextView f;
    private ImageView g;
    private Context h;

    public ge(Context context) {
        this.h = context;
        View a2 = ib.a(context, R.layout.amap_navi_lbs_route_foot_layout_tip, null);
        setContentView(a2);
        this.f2639a = (ImageView) a2.findViewById(R.id.navi_sdk_icon_tip_desc);
        this.b = (TextView) a2.findViewById(R.id.navi_sdk_text_tip_title);
        this.c = (TextView) a2.findViewById(R.id.navi_sdk_text_tip_desc);
        this.d = a2.findViewById(R.id.navi_sdk_layout_tip_detail);
        this.e = (TextView) a2.findViewById(R.id.navi_sdk_tip_limit_time);
        this.f = (TextView) a2.findViewById(R.id.navi_sdk_tip_limit_detail);
        ImageView imageView = (ImageView) a2.findViewById(R.id.navi_sdk_icon_tip_close);
        this.g = imageView;
        imageView.setOnClickListener(this);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        setHeight(displayMetrics.heightPixels / 3);
        setWidth(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
    }

    public final void a(AMapNaviLimitInfo aMapNaviLimitInfo) {
        byte b = aMapNaviLimitInfo.type;
        this.f2639a.setImageBitmap(BitmapFactory.decodeResource(ib.b(this.h), b != 81 ? b != 82 ? 0 : R.drawable.default_path_map_roadfacility_82 : R.drawable.default_path_map_roadfacility_81));
        String limitText = NaviLimitType.getLimitText(aMapNaviLimitInfo.type);
        this.b.setText(limitText);
        this.c.setText(aMapNaviLimitInfo.currentRoadName + "有" + limitText + ", 无法避开");
        this.d.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dismiss();
    }

    public final void a(AMapNaviForbiddenInfo aMapNaviForbiddenInfo) {
        int i = aMapNaviForbiddenInfo.forbiddenType;
        this.f2639a.setImageBitmap(BitmapFactory.decodeResource(ib.b(this.h), i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? 0 : R.drawable.default_path_map_forbidden_4 : R.drawable.default_path_map_forbidden_3 : R.drawable.default_path_map_forbidden_2 : R.drawable.default_path_map_forbidden_1 : R.drawable.default_path_map_forbidden_0));
        String forbiddenText = NaviForbidType.getForbiddenText(aMapNaviForbiddenInfo.forbiddenType);
        this.b.setText(forbiddenText);
        this.c.setText(aMapNaviForbiddenInfo.roadName + forbiddenText);
        this.d.setVisibility(0);
        this.e.setText("禁行时间：" + aMapNaviForbiddenInfo.forbiddenTime);
        this.f.setText("车型限制：" + aMapNaviForbiddenInfo.carTypeDesc);
    }
}
