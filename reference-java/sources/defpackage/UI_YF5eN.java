package defpackage;

import android.widget.VideoView;

/* loaded from: classes.dex */
public final class UI_YF5eN extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public VideoView ADIKda;
    public /* synthetic */ Object ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public final /* synthetic */ boolean LyrUgTu;
    public int QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public final /* synthetic */ A9Yhkhh4I yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UI_YF5eN(A9Yhkhh4I a9Yhkhh4I, boolean Ads_z, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, Skjdi skjdi) {
        super(2, skjdi);
        this.yzolvGg = a9Yhkhh4I;
        this.LyrUgTu = Ads_z;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
        this.qLct9R1Ik = bcoboemnl4;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        UI_YF5eN yF5eN = new UI_YF5eN(this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
        yF5eN.ETXmI = obj;
        return yF5eN;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((UI_YF5eN) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        VideoView videoView;
        long j;
        VideoView videoView2;
        umLoksz umloksz = (umLoksz) this.ETXmI;
        int i = this.QVd7WzeM;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            if (((PuJtk) this.wZgCypW.getValue()) == PuJtk.QVd7WzeM && (videoView = (VideoView) this.K9OlLG.getValue()) != null) {
                A9Yhkhh4I a9Yhkhh4I = this.yzolvGg;
                j = a9Yhkhh4I != null ? a9Yhkhh4I.f6rOkeW : 0L;
                if (!this.LyrUgTu) {
                    videoView.pause();
                    ((dLG4I) this.VqSO4Lt.getValue()).invoke(new Long(j + videoView.getCurrentPosition()));
                    return rHta768t;
                }
                videoView.start();
                videoView2 = videoView;
            }
            return rHta768t;
        }
        if (i != 1) {
            Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = this.AAWjF6fH;
        videoView2 = this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        while (EffectDef_VVuLd.JDp16(umloksz)) {
            ((dLG4I) this.qLct9R1Ik.getValue()).invoke(new Long(videoView2.getCurrentPosition() + j));
            this.ETXmI = umloksz;
            this.ADIKda = videoView2;
            this.AAWjF6fH = j;
            this.QVd7WzeM = 1;
            Object nccOKIk2y = EffectDef_vg0.nccOKIk2y(33L, this);
            cHVQD chvqd = cHVQD.ADIKda;
            if (nccOKIk2y == chvqd) {
                return chvqd;
            }
        }
        return rHta768t;
    }
}
