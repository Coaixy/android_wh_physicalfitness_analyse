package com.amap.api.navi.view.statusbar;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.amap.api.col.p0003nsl.ib;
import com.amap.api.navi.R;
import com.amap.api.navi.view.nightmode.NightModeTextView;
import com.amap.api.navi.view.statusbar.TimeChangeBroadcastReceiver;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarTimeItemView extends NightModeTextView implements IStatusBarItemView, TimeChangeBroadcastReceiver.OnTimeChangeCallBack {
    private String mFormatAfternoon;
    private String mFormatBeforeDawn;
    private String mFormatEvening;
    private String mFormatForenoon;
    private String mFormatNoon;
    TimeChangeBroadcastReceiver receiver;

    public StatusBarTimeItemView(Context context) {
        this(context, null);
    }

    private String getFormatTime(String str, int i, int i2) {
        return String.format(str + "%s:%s", String.valueOf(i), i2 < 10 ? "0".concat(String.valueOf(i2)) : Integer.valueOf(i2));
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void init() {
        Resources b = ib.b(getContext());
        this.mFormatBeforeDawn = b.getString(R.string.status_bar_time_before_dawn);
        this.mFormatForenoon = b.getString(R.string.status_bar_time_forenoon);
        this.mFormatNoon = b.getString(R.string.status_bar_time_noon);
        this.mFormatAfternoon = b.getString(R.string.status_bar_time_after_noon);
        this.mFormatEvening = b.getString(R.string.status_bar_time_evening);
        TimeChangeBroadcastReceiver timeChangeBroadcastReceiver = TimeChangeBroadcastReceiver.getInstance();
        this.receiver = timeChangeBroadcastReceiver;
        timeChangeBroadcastReceiver.addOnTimeChangeCallBack(getContext(), this);
        setDayNightModeTextColor(R.color.f_c_2, R.color.white);
        setTextSize(0, b.getDimensionPixelSize(R.dimen.f_s_14));
        updateCurrentTime();
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void onDestroy() {
        this.receiver.removeOnTimeChangeCallBack(getContext(), this);
    }

    @Override // com.amap.api.navi.view.statusbar.TimeChangeBroadcastReceiver.OnTimeChangeCallBack
    public void onUpdate() {
        updateCurrentTime();
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void reloadItemView(int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0049, code lost:
    
        if (r2 == 0) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateCurrentTime() {
        /*
            r5 = this;
            android.content.Context r0 = r5.getContext()
            boolean r0 = android.text.format.DateFormat.is24HourFormat(r0)
            if (r0 == 0) goto L25
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "HH:mm"
            java.util.Locale r2 = java.util.Locale.getDefault()
            r0.<init>(r1, r2)
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.String r0 = r0.format(r1)
            r5.setText(r0)
            return
        L25:
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            long r1 = java.lang.System.currentTimeMillis()
            r0.setTimeInMillis(r1)
            r1 = 9
            int r1 = r0.get(r1)
            r2 = 10
            int r2 = r0.get(r2)
            r3 = 12
            int r0 = r0.get(r3)
            r4 = 6
            if (r1 != 0) goto L50
            if (r2 >= r4) goto L4d
            java.lang.String r1 = r5.mFormatBeforeDawn
            if (r2 != 0) goto L5c
        L4b:
            r2 = r3
            goto L5c
        L4d:
            java.lang.String r1 = r5.mFormatForenoon
            goto L5c
        L50:
            if (r2 > 0) goto L55
            java.lang.String r1 = r5.mFormatNoon
            goto L4b
        L55:
            if (r2 >= r4) goto L5a
            java.lang.String r1 = r5.mFormatAfternoon
            goto L5c
        L5a:
            java.lang.String r1 = r5.mFormatEvening
        L5c:
            java.lang.String r0 = r5.getFormatTime(r1, r2, r0)
            r5.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.navi.view.statusbar.StatusBarTimeItemView.updateCurrentTime():void");
    }

    public StatusBarTimeItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBarTimeItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.receiver = null;
    }
}
