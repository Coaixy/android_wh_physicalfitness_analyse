package com.zjwh.sw.map.interfaces;

import android.content.Context;
import android.os.Bundle;
import com.zjwh.sw.map.TypeErrorException;
import com.zjwh.sw.map.entity.RunPeopleBean;
import com.zjwh.sw.map.entity.SWLatLng;
import com.zjwh.sw.map.interfaces.listener.ICheatCallback;
import com.zjwh.sw.map.interfaces.listener.ICheatMapClickListener;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ICheatMapControl {
    void addLines(List<SWLatLng> list) throws TypeErrorException;

    void addPeople(List<RunPeopleBean> list) throws TypeErrorException;

    void changeChoosePeople(int i, boolean z);

    void chooseNear(List<RunPeopleBean> list, RunPeopleBean runPeopleBean, List<SWLatLng> list2) throws TypeErrorException;

    int getSelectedNum();

    void initLocation(Context context);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onPause();

    void onResume();

    void resetMyLocation(double d, double d2);

    void setCallback(ICheatCallback iCheatCallback);

    void setMapClickListener(ICheatMapClickListener iCheatMapClickListener);

    void setMyLocation(double d, double d2, float f);
}
