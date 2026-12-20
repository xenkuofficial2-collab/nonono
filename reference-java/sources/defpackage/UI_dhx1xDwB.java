package defpackage;

import android.widget.VideoView;

/* loaded from: classes.dex */
public final class UI_dhx1xDwB extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ A9Yhkhh4I AAWjF6fH;
    public final /* synthetic */ boolean ADIKda;
    public final /* synthetic */ xIoW1C ETXmI;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_dhx1xDwB(boolean Ads_z, A9Yhkhh4I a9Yhkhh4I, long j, xIoW1C xiow1c, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = Ads_z;
        this.AAWjF6fH = a9Yhkhh4I;
        this.QVd7WzeM = j;
        this.ETXmI = xiow1c;
        this.yzolvGg = bcoboemnl;
        this.LyrUgTu = bcoboemnl2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new UI_dhx1xDwB(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        UI_dhx1xDwB dhx1xdwb = (UI_dhx1xDwB) create((umLoksz) obj, (Skjdi) obj2);
        RHta768t rHta768t = RHta768t.f6rOkeW;
        dhx1xdwb.invokeSuspend(rHta768t);
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        VideoView videoView;
        A9Yhkhh4I a9Yhkhh4I;
        UI_s6jImW7A.rGxYDgGQl(obj);
        PuJtk puJtk = (PuJtk) this.yzolvGg.getValue();
        PuJtk puJtk2 = PuJtk.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (puJtk == puJtk2 && !this.ADIKda && (videoView = (VideoView) this.LyrUgTu.getValue()) != null && (a9Yhkhh4I = this.AAWjF6fH) != null) {
            long j = a9Yhkhh4I.f6rOkeW;
            long BeCsUfuE = EffectDef_p54LN8d.BeCsUfuE(this.QVd7WzeM - j, 0L, a9Yhkhh4I.whjgU - j);
            int i = this.ETXmI.ezDzCv6;
            if (i < 1) {
                i = 1;
            }
            if (Math.abs(videoView.getCurrentPosition() - BeCsUfuE) >= 1000 / i) {
                videoView.seekTo((int) BeCsUfuE);
            }
        }
        return rHta768t;
    }
}
