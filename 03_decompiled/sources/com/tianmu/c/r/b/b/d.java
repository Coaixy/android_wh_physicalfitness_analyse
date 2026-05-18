package com.tianmu.c.r.b.b;

import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class d implements AudioManager.OnAudioFocusChangeListener {
    private final WeakReference<f> b;
    private final AudioManager c;

    /* renamed from: a, reason: collision with root package name */
    private final Handler f10811a = new Handler(Looper.getMainLooper());
    private boolean d = false;
    private boolean e = false;
    private int f = 0;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final int f10812a;
        final d b;

        public a(d dVar, int i) {
            this.b = dVar;
            this.f10812a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.a(this.f10812a);
        }
    }

    public d(@NonNull f fVar) {
        this.b = new WeakReference<>(fVar);
        this.c = (AudioManager) fVar.getContext().getApplicationContext().getSystemService("audio");
    }

    public void a() {
        AudioManager audioManager = this.c;
        if (audioManager == null) {
            return;
        }
        this.d = false;
        audioManager.abandonAudioFocus(this);
    }

    public void b() {
        AudioManager audioManager;
        if (this.f == 1 || (audioManager = this.c) == null) {
            return;
        }
        if (1 == audioManager.requestAudioFocus(this, 3, 1)) {
            this.f = 1;
        } else {
            this.d = true;
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        if (this.f == i) {
            return;
        }
        this.f10811a.post(new a(this, i));
        this.f = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        float f;
        f fVar = this.b.get();
        if (fVar == null) {
            return;
        }
        if (i != -3) {
            if (i == -2 || i == -1) {
                if (fVar.d()) {
                    this.e = true;
                    fVar.p();
                    return;
                }
                return;
            }
            if (i != 1 && i != 2) {
                return;
            }
            if (this.d || this.e) {
                fVar.start();
                this.d = false;
                this.e = false;
            }
            if (fVar.n()) {
                return;
            } else {
                f = 1.0f;
            }
        } else if (!fVar.d() || fVar.n()) {
            return;
        } else {
            f = 0.1f;
        }
        fVar.a(f, f);
    }
}
