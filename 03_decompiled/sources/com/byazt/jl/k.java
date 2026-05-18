package com.byazt.jl;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.byazt.gxl.ek;
import com.byazt.hd.ax;
import com.byazt.hx.lg;
import com.ss.android.socialbase.appdownloader.view.DownloadHandleNotificationActivity;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static List<ek> ix = new ArrayList();
    public static AlertDialog k = null;
    public static com.byazt.mg.st l = null;
    public static final String st = "k";

    private static boolean ix() {
        return ((NotificationManager) com.byazt.juy.l.zw().getSystemService("notification")).areNotificationsEnabled();
    }

    public static boolean st() {
        try {
            return ix();
        } catch (Throwable th) {
            ax.st(th);
            return true;
        }
    }

    public static void ix(@NonNull Activity activity, @NonNull ek ekVar) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    String str = st;
                    com.byazt.mg.st stVar = (com.byazt.mg.st) fragmentManager.findFragmentByTag(str);
                    l = stVar;
                    if (stVar == null) {
                        l = new com.byazt.mg.st();
                        fragmentManager.beginTransaction().add(l, str).commitAllowingStateLoss();
                        try {
                            fragmentManager.executePendingTransactions();
                        } catch (Throwable th) {
                            ax.st(th);
                        }
                    }
                    l.st();
                    return;
                }
            } catch (Throwable th2) {
                try {
                    ax.st(th2);
                    ekVar.st();
                    return;
                } catch (Throwable th3) {
                    ax.st(th3);
                    return;
                }
            }
        }
        ekVar.st();
    }

    public static synchronized void st(boolean z) {
        synchronized (k.class) {
            try {
                AlertDialog alertDialog = k;
                if (alertDialog != null) {
                    alertDialog.cancel();
                    k = null;
                }
                for (ek ekVar : ix) {
                    if (ekVar != null) {
                        if (z) {
                            ekVar.st();
                        } else {
                            ekVar.ix();
                        }
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public static synchronized void st(@NonNull final Activity activity, @NonNull final ek ekVar) {
        synchronized (k.class) {
            if (ekVar == null) {
                return;
            }
            if (activity != null) {
                try {
                    if (!activity.isFinishing()) {
                        int st2 = lg.st(com.byazt.juy.l.zw(), "tt_appdownloader_notification_request_title");
                        int st3 = lg.st(com.byazt.juy.l.zw(), "tt_appdownloader_notification_request_message");
                        int st4 = lg.st(com.byazt.juy.l.zw(), "tt_appdownloader_notification_request_btn_yes");
                        int st5 = lg.st(com.byazt.juy.l.zw(), "tt_appdownloader_notification_request_btn_no");
                        ix.add(ekVar);
                        AlertDialog alertDialog = k;
                        if (alertDialog != null) {
                            if (!alertDialog.isShowing()) {
                            }
                            return;
                        }
                        k = new AlertDialog.Builder(activity).setTitle(st2).setMessage(st3).setPositiveButton(st4, new DialogInterface.OnClickListener() { // from class: com.byazt.jl.k.3
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                k.ix(activity, ekVar);
                                dialogInterface.cancel();
                                AlertDialog unused = k.k = null;
                            }
                        }).setNegativeButton(st5, new DialogInterface.OnClickListener() { // from class: com.byazt.jl.k.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                k.st(false);
                            }
                        }).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.byazt.jl.k.1
                            @Override // android.content.DialogInterface.OnKeyListener
                            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                                if (i != 4) {
                                    return false;
                                }
                                if (keyEvent.getAction() == 1) {
                                    k.st(false);
                                }
                                return true;
                            }
                        }).setCancelable(false).show();
                        return;
                    }
                } catch (Throwable th) {
                    ax.st(th);
                    st(false);
                    return;
                }
            }
            ekVar.ix();
        }
    }

    public static void st(int i) {
        if (Build.VERSION.SDK_INT < 33 || com.byazt.ytr.st.st(i).ix("enable_target_34") <= 0 || st()) {
            return;
        }
        Context zw = com.byazt.juy.l.zw();
        try {
            Intent intent = new Intent(zw, (Class<?>) DownloadHandleNotificationActivity.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION");
            intent.addFlags(268435456);
            zw.startActivity(intent);
        } catch (Throwable th) {
            com.byazt.vej.st.eb(st, "requestNotificationPermissionError2:".concat(String.valueOf(th)));
        }
    }
}
