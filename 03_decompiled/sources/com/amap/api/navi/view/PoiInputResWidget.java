package com.amap.api.navi.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.amap.api.navi.model.NaviPoi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PoiInputResWidget extends LinearLayout {
    public PoiInputResWidget(Context context) {
        super(context);
        init();
    }

    private String extractPoiStr(List<NaviPoi> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            NaviPoi naviPoi = list.get(i);
            if (naviPoi != null) {
                arrayList.add(naviPoi);
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (arrayList.size() > 1) {
            stringBuffer.append(arrayList.size() + "地: ");
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                NaviPoi naviPoi2 = (NaviPoi) arrayList.get(i2);
                if (naviPoi2 != null && !TextUtils.isEmpty(naviPoi2.getName())) {
                    stringBuffer.append(naviPoi2.getName());
                    if (i2 < arrayList.size() - 1) {
                        stringBuffer.append("、");
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            stringBuffer.append(((NaviPoi) arrayList.get(0)).getName());
        }
        return stringBuffer.toString();
    }

    private void init() {
        setBackgroundDrawable(ib.b(getContext()).getDrawable(R.drawable.amap_navi_shape));
        setOrientation(1);
    }

    public PoiInputResItemWidget createItemWidget(int i, NaviPoi naviPoi) {
        return createItemWidget(i, naviPoi != null ? naviPoi.getName() : "");
    }

    public void setPoi(NaviPoi naviPoi, NaviPoi naviPoi2, List<NaviPoi> list) {
        removeAllViews();
        addView(createItemWidget(0, naviPoi));
        addView(createItemWidget(2, extractPoiStr(list)));
        addView(createItemWidget(1, naviPoi2));
    }

    public PoiInputResWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public PoiInputResItemWidget createItemWidget(int i, String str) {
        PoiInputResItemWidget poiInputResItemWidget = new PoiInputResItemWidget(getContext());
        poiInputResItemWidget.setPoi(i, str);
        return poiInputResItemWidget;
    }

    public PoiInputResWidget(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
