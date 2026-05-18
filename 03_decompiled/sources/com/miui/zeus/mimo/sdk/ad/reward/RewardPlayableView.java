package com.miui.zeus.mimo.sdk.ad.reward;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.b;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.h4;
import com.miui.zeus.mimo.sdk.m;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.w8;
import com.miui.zeus.mimo.sdk.x1;
import ijiami_1011.s.s.s;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class RewardPlayableView extends RewardView {
    private static final String TAG = s.d(new byte[]{106, 86, Ascii.NAK, 87, 67, 93, 49, 9, 83, 73, 86, 4, 84, 86, 52, 95, 84, 78}, "83b619");
    private boolean isRegisterReceiver;
    private boolean jumpOut;
    private BroadcastReceiver mPlayableBroadcastReceiver;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            x1 x1Var;
            if (RewardPlayableView.this.mAdInfo == null) {
                return;
            }
            try {
                String stringExtra = intent.getStringExtra(s.d(new byte[]{95, 0}, "6d81a8"));
                if (b.a(stringExtra, RewardPlayableView.this.mAdInfo.u + s.d(new byte[]{59}, "d38eca") + RewardPlayableView.this.mAdInfo.d)) {
                    int intExtra = intent.getIntExtra(s.d(new byte[]{Ascii.ETB, 67, 80, 17, 1}, "d71edd"), -1);
                    String stringExtra2 = intent.getStringExtra(s.d(new byte[]{11, 74, 83}, "f9451c"));
                    m.a(s.d(new byte[]{97, 85, 19, 85, 70, 82, 49, 9, 83, 73, 86, 4, 95, 85, 50, 93, 81, 65}, "30d446"), s.d(new byte[]{89, 86, 51, 92, 81, 7, 8, 19, 87, 16, 94, 2, 12}, "68a92b") + stringExtra + s.d(new byte[]{70, 75, 70, 7, 70, 87, 91}, "f82f22") + intExtra + s.d(new byte[]{67, 84, 17, 84, 3}, "c9b390") + stringExtra2);
                    if (intExtra == 0) {
                        x1 x1Var2 = RewardPlayableView.this.eventListener;
                        if (x1Var2 != null) {
                            x1Var2.onAdPresent();
                        }
                    } else if (intExtra == 1) {
                        x1 x1Var3 = RewardPlayableView.this.eventListener;
                        if (x1Var3 != null) {
                            x1Var3.c(MimoAdError.ERROR_3010, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, new Throwable(stringExtra2)));
                        }
                    } else if (intExtra == 3) {
                        x1 x1Var4 = RewardPlayableView.this.eventListener;
                        if (x1Var4 != null) {
                            x1Var4.onReward();
                        }
                    } else if (intExtra == 2) {
                        x1 x1Var5 = RewardPlayableView.this.eventListener;
                        if (x1Var5 != null) {
                            x1Var5.onAdClick();
                        }
                    } else if (intExtra == 4 && (x1Var = RewardPlayableView.this.eventListener) != null) {
                        x1Var.onAdDismissed();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public RewardPlayableView(Context context) {
        super(context);
        this.jumpOut = false;
        this.isRegisterReceiver = false;
        this.mPlayableBroadcastReceiver = new a();
    }

    private void finishActivity() {
        Context context = this.mContext;
        if (context == null || !(context instanceof Activity)) {
            return;
        }
        ((Activity) context).finish();
    }

    private void registerPlayableReceiver() {
        if (this.isRegisterReceiver) {
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(s.d(new byte[]{0, 89, 15, 76, 77, 92, 0, 10, 95, 89, Ascii.EM, 11, 10, 91, 13, 76, 101, 121, 32, 60, 115, 114, 123, 35, 60, 101, 54, 35, 97, 112}, "c6bb55"));
            if (Build.VERSION.SDK_INT >= 33) {
                this.mContext.registerReceiver(this.mPlayableBroadcastReceiver, intentFilter, 2);
            } else {
                this.mContext.registerReceiver(this.mPlayableBroadcastReceiver, intentFilter);
            }
            this.isRegisterReceiver = true;
        } catch (Exception e) {
            m.b(TAG, s.d(new byte[]{70, 92, 87, 93, Ascii.SYN, SignedBytes.MAX_POWER_OF_TWO, 4, Ascii.ETB, 96, 85, 84, 3, 93, 79, 85, 70}, "4904e4"), e);
        }
    }

    private void unregisterPlayableReceiver() {
        if (this.isRegisterReceiver) {
            try {
                this.mContext.unregisterReceiver(this.mPlayableBroadcastReceiver);
                this.isRegisterReceiver = false;
            } catch (Exception e) {
                m.b(TAG, s.d(new byte[]{70, 95, 67, 84, 82, 13, Ascii.DC2, 17, 87, 66, 101, 3, 80, 84, 88, 71, 80, Ascii.SYN}, "31115d"), e);
            }
        }
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.RewardView, com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.c0
    public void destroy() {
        super.destroy();
        unregisterPlayableReceiver();
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.RewardView, com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.v1
    public boolean onBackPressed() {
        return true;
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.v1
    public void pause() {
        super.pause();
        this.jumpOut = true;
    }

    @Override // com.miui.zeus.mimo.sdk.base.BaseAdView, com.miui.zeus.mimo.sdk.v1
    public void resume() {
        super.resume();
        if (this.jumpOut) {
            finishActivity();
        }
    }

    @Override // com.miui.zeus.mimo.sdk.ad.reward.RewardView, com.miui.zeus.mimo.sdk.common.CommonEventImpl, com.miui.zeus.mimo.sdk.v1
    public void setAdInfo(MimoAdInfo mimoAdInfo) {
        this.mAdInfo = mimoAdInfo;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(s.d(new byte[]{89, 85, 95, 92}, "0602e0"), mimoAdInfo.A);
            jSONObject.put(s.d(new byte[]{2, 68, 66, 40, 3, 91, 4}, "c42fb6"), mimoAdInfo.i);
            jSONObject.put(s.d(new byte[]{13, 70, 124, 67, 76, 82, 5}, "d51687"), isMuted());
            Intent intent = new Intent(s.d(new byte[]{7, 88, 7, 19, 10, 95, 5, 75, 91, 94, 67, 3, 8, 66, 77, 0, 6, 66, 8, 10, 92, Ascii.RS, 97, 47, 35, 97}, "f6cae6"));
            intent.setData(Uri.parse(mimoAdInfo.o1));
            intent.putExtra(s.d(new byte[]{80, 80, 42, 11, 95, 93}, "14ce92"), mimoAdInfo.A());
            StringBuilder sb = new StringBuilder();
            sb.append(s.d(new byte[]{65, 72, 94, 80, 12}, "48741f"));
            sb.append(mimoAdInfo.u);
            sb.append(s.d(new byte[]{Ascii.US, 70, 89, 80, 90, 7, 6, 0, 124, 81, 90, 3, 4}, "96831f"));
            sb.append(this.mContext.getPackageName());
            sb.append(s.d(new byte[]{71, Ascii.NAK, 93, 74, 65, 90, 14, 11, 124, 81, 90, 3, 92}, "ac8823"));
            Context context = this.mContext;
            int i = w8.f6983a;
            PackageInfo a2 = w8.a(context, context.getPackageName(), 0);
            sb.append(a2 != null ? a2.versionName : null);
            sb.append(s.d(new byte[]{Ascii.NAK, Ascii.DC4, 6, 70, 17, 12, 14, 11, 113, 95, 83, 3, 14}, "3bc4be"));
            Context context2 = this.mContext;
            sb.append(w8.a(context2, context2.getPackageName()));
            intent.putExtra(s.d(new byte[]{69, 71, 88, 82}, "0716ca"), sb.toString());
            intent.putExtra(s.d(new byte[]{0, 79, 123, 88, 83, 87}, "e72658"), jSONObject.toString());
            this.mContext.startActivity(intent);
            registerPlayableReceiver();
        } catch (Exception e) {
            try {
                Context context3 = this.mContext;
                if (context3 != null) {
                    Toast.makeText(context3, s.d(new byte[]{-45, -12, -106, -43, -78, -51, -119, -54, -89, -41, -71, -49, -33, -59, -116, -39, -91, -57, -124, -39, -80, -43, -113, -34, 26, -116, -106, -121, -47, -30, -20, -115, -99, -91, Ascii.SYN}, "6d908e"), 0).show();
                }
            } catch (Exception unused) {
            }
            finishActivity();
            x1 x1Var = this.eventListener;
            if (x1Var != null) {
                x1Var.c(MimoAdError.ERROR_3009, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, e));
            }
        }
    }
}
