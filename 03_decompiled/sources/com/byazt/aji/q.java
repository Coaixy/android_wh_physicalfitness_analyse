package com.byazt.aji;

import android.os.Looper;
import android.view.View;
import com.byazt.sr.ThemeStatusBroadcastReceiver;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_DROP_FRAME, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class q extends com.byazt.ty.st<BackupView> {
    public com.byazt.ty.mi eb;
    public View ix;
    public com.byazt.ty.l k;
    public ThemeStatusBroadcastReceiver l;
    public com.byazt.ty.t re;
    public BackupView st;

    public q(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.byazt.ty.t tVar) {
        this.ix = view;
        this.l = themeStatusBroadcastReceiver;
        this.re = tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix() {
        com.byazt.ty.l lVar = this.k;
        if (lVar == null || !lVar.st((NativeExpressView) this.ix, 0)) {
            this.eb.st(107, (String) null);
            return;
        }
        this.re.mi().m();
        BackupView backupView = (BackupView) this.ix.findViewWithTag("tt_express_backup_fl_tag_26");
        this.st = backupView;
        if (backupView == null) {
            this.eb.st(107, (String) null);
            return;
        }
        backupView.setThemeChangeReceiver(this.l);
        com.byazt.ty.ax axVar = new com.byazt.ty.ax();
        BackupView backupView2 = this.st;
        float realWidth = backupView2 == null ? 0.0f : backupView2.getRealWidth();
        BackupView backupView3 = this.st;
        float realHeight = backupView3 != null ? backupView3.getRealHeight() : 0.0f;
        axVar.st(true);
        axVar.st(realWidth);
        axVar.ix(realHeight);
        this.eb.st(this.st, axVar);
    }

    @Override // com.byazt.ty.k
    public void st(com.byazt.ty.mi miVar) {
        this.eb = miVar;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ix();
        } else {
            com.byazt.hv.q.re().post(new Runnable() { // from class: com.byazt.aji.q.1
                @Override // java.lang.Runnable
                public void run() {
                    q.this.ix();
                }
            });
        }
    }

    @Override // com.byazt.ty.k
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public BackupView mi() {
        return this.st;
    }

    @Override // com.byazt.ty.st
    public void st(com.byazt.ty.l lVar) {
        this.k = lVar;
    }
}
