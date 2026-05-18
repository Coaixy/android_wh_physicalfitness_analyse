package com.amap.api.navi.view.statusbar;

import android.content.Context;
import android.util.AttributeSet;
import com.amap.api.navi.R;
import com.amap.api.navi.view.nightmode.NightModeImageView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class StatusBarBluetoothItemView extends NightModeImageView implements IStatusBarItemView {
    public StatusBarBluetoothItemView(Context context) {
        this(context, null);
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void init() {
        setDayNightModeImageResource(R.drawable.status_bar_bluetooth_day, R.drawable.status_bar_bluetooth_night);
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void onDestroy() {
    }

    @Override // com.amap.api.navi.view.statusbar.IStatusBarItemView
    public void reloadItemView(int i) {
        updateBluetoothState(false);
    }

    public void updateBluetoothState(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    public StatusBarBluetoothItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public StatusBarBluetoothItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
