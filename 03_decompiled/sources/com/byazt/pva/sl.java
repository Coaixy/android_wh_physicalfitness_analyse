package com.byazt.pva;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1302, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl extends mi<com.byazt.zja.k> {
    public final com.byazt.zja.k k;

    public sl(List<com.byazt.zja.st<com.byazt.zja.k>> list) {
        super(list);
        this.k = new com.byazt.zja.k();
    }

    @Override // com.byazt.pva.st
    /* renamed from: ix, reason: merged with bridge method [inline-methods] */
    public com.byazt.zja.k st(com.byazt.zja.st<com.byazt.zja.k> stVar, float f) {
        com.byazt.zja.k kVar;
        com.byazt.zja.k kVar2;
        com.byazt.zja.k kVar3 = stVar.st;
        if (kVar3 == null || (kVar = stVar.ix) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        com.byazt.zja.k kVar4 = kVar3;
        com.byazt.zja.k kVar5 = kVar;
        com.byazt.zja.l<A> lVar = this.l;
        if (lVar != 0 && (kVar2 = (com.byazt.zja.k) lVar.st(stVar.re, stVar.mi.floatValue(), kVar4, kVar5, f, k(), dm())) != null) {
            return kVar2;
        }
        this.k.st(com.byazt.fn.dm.st(kVar4.st(), kVar5.st(), f), com.byazt.fn.dm.st(kVar4.ix(), kVar5.ix(), f));
        return this.k;
    }
}
