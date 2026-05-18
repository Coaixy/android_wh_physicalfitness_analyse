package com.zjwh.android_wh_physicalfitness.mvi.sport;

import com.zjwh.android_wh_physicalfitness.mvi.run.CreditRunContract;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RunRandomContract {

    public interface IView extends CreditRunContract.IView {
        void passPoint(boolean playAssess, int passCount);

        void updatePassIcon(int position, boolean isAssign, String pointName);
    }
}
