package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.alluka.keyflawx.playback.PlaybackScrubHelper;

/* loaded from: classes.dex */
public final class PoseTrack_y7uCuVbb implements PointerInputEventHandler {
    public final /* synthetic */ dLG4I ADIKda;
    public final /* synthetic */ long HFMOOd6dn;
    public final /* synthetic */ float UgSSdblux;
    public final /* synthetic */ int ezDzCv6;
    public final /* synthetic */ bcOBOeMNL f6rOkeW;
    public final /* synthetic */ bcOBOeMNL l844Z;
    public final /* synthetic */ umLoksz pCMOplmOO;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ OeH2scV0n whjgU;

    public PoseTrack_y7uCuVbb(bcOBOeMNL bcoboemnl, OeH2scV0n oeH2scV0n, int i, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, float f, long j, umLoksz umloksz, dLG4I dlg4i) {
        this.f6rOkeW = bcoboemnl;
        this.whjgU = oeH2scV0n;
        this.ezDzCv6 = i;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = f;
        this.HFMOOd6dn = j;
        this.pCMOplmOO = umloksz;
        this.ADIKda = dlg4i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        final y7TgmE y7tgme = new y7TgmE(1);
        final bcOBOeMNL bcoboemnl = this.f6rOkeW;
        final OeH2scV0n oeH2scV0n = this.whjgU;
        final int i = this.ezDzCv6;
        final bcOBOeMNL bcoboemnl2 = this.ul9uLJUM;
        final bcOBOeMNL bcoboemnl3 = this.l844Z;
        dLG4I dlg4i = new dLG4I() { // from class: tWVrGq3Ob
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                float f = TimelineKeyframeEngine.f6rOkeW;
                lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl.getValue();
                if (lbpc7rgt0 != null) {
                    lbpc7rgt0.f6rOkeW(null);
                }
                PlaybackScrubHelper.pausePlaybackIfPlaying();
                y7TgmE.this.ul9uLJUM();
                bcoboemnl3.setValue(Float.valueOf(TimelineKeyframeEngine.AAWjF6fH(i, oeH2scV0n, bcoboemnl2)));
                return RHta768t.f6rOkeW;
            }
        };
        final float f = this.UgSSdblux;
        final long j = this.HFMOOd6dn;
        final umLoksz umloksz = this.pCMOplmOO;
        final dLG4I dlg4i2 = this.ADIKda;
        Object QVd7WzeM = StY3WZPBH.QVd7WzeM(xNqlM46, dlg4i, new OeH2scV0n() { // from class: JrFUQu5
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                float whjgU = zY431XXO.whjgU(y7TgmE.this.whjgU(PoseTrack_m6rBuRHqC.ADIKda(Float.MAX_VALUE, Float.MAX_VALUE)));
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                bcOBOeMNL bcoboemnl4 = bcoboemnl;
                lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) bcoboemnl4.getValue();
                if (lbpc7rgt0 != null) {
                    lbpc7rgt0.f6rOkeW(null);
                }
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(-whjgU, -10000.0f, 10000.0f);
                float abs = Math.abs(j8bBm6Bc);
                umLoksz umloksz2 = umloksz;
                OeH2scV0n oeH2scV0n2 = oeH2scV0n;
                bcOBOeMNL bcoboemnl5 = bcoboemnl2;
                if (abs >= 900.0f) {
                    float f3 = f;
                    float f4 = TimelineKeyframeEngine.ezDzCv6;
                    if (f3 > TimelineKeyframeEngine.ezDzCv6) {
                        float abs2 = (Math.abs(j8bBm6Bc) - 5000.0f) / 5000.0f;
                        if (abs2 >= TimelineKeyframeEngine.ezDzCv6) {
                            f4 = abs2;
                        }
                        bcoboemnl4.setValue(EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new jVKWiU(oeH2scV0n2, (f4 + 1.0f) * j8bBm6Bc, TimelineKeyframeEngine.AAWjF6fH(i, oeH2scV0n2, bcoboemnl5), 1000.0f / f3, j, dlg4i2, bcoboemnl5, null), 3));
                        return RHta768t.f6rOkeW;
                    }
                }
                TimelineKeyframeEngine.ETXmI(umloksz2, bcoboemnl4, oeH2scV0n2, bcoboemnl5);
                return RHta768t.f6rOkeW;
            }
        }, new UI_l9NrQ9(umloksz, bcoboemnl, oeH2scV0n, bcoboemnl2, 21), new HZG6iE9() { // from class: ECJUc
            @Override // defpackage.HZG6iE9
            public final Object invoke(Object obj, Object obj2) {
                NwW454 nwW454 = (NwW454) obj;
                float floatValue = ((Float) obj2).floatValue();
                nwW454.getClass();
                nwW454.f6rOkeW();
                y7TgmE.this.f6rOkeW(nwW454.whjgU, nwW454.ezDzCv6);
                float f2 = f;
                if (f2 > TimelineKeyframeEngine.ezDzCv6) {
                    float f3 = TimelineKeyframeEngine.f6rOkeW;
                    bcOBOeMNL bcoboemnl4 = bcoboemnl3;
                    bcoboemnl4.setValue(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(((Number) bcoboemnl4.getValue()).floatValue() - ((floatValue / f2) * 1000.0f), TimelineKeyframeEngine.ezDzCv6, j)));
                    bcoboemnl2.setValue(Float.valueOf(((Number) bcoboemnl4.getValue()).floatValue()));
                    dlg4i2.invoke(Long.valueOf((long) ((Number) bcoboemnl4.getValue()).floatValue()));
                }
                return RHta768t.f6rOkeW;
            }
        }, skjdi);
        return QVd7WzeM == cHVQD.ADIKda ? QVd7WzeM : RHta768t.f6rOkeW;
    }
}
