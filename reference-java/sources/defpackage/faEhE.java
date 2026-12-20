package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;

/* loaded from: classes.dex */
public final class faEhE {
    public final MeasurementManager f6rOkeW;

    public faEhE(Context context) {
        Object systemService = context.getSystemService((Class<Object>) Axs8n.NrZbcH());
        systemService.getClass();
        this.f6rOkeW = Axs8n.AAWjF6fH(systemService);
    }

    public Object UgSSdblux(lA8HhpX la8hhpx, Skjdi skjdi) {
        new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi)).rj2oTU();
        Axs8n.ICM9sxe();
        throw null;
    }

    public Object ezDzCv6(Uri uri, InputEvent inputEvent, Skjdi skjdi) {
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
        fphcpxco.rj2oTU();
        this.f6rOkeW.registerSource(uri, inputEvent, new dSta2FfV2(0), new ZUTvJer9(fphcpxco));
        Object VqSO4Lt = fphcpxco.VqSO4Lt();
        return VqSO4Lt == cHVQD.ADIKda ? VqSO4Lt : RHta768t.f6rOkeW;
    }

    public Object f6rOkeW(YVlfJ2Qi yVlfJ2Qi, Skjdi skjdi) {
        new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi)).rj2oTU();
        Axs8n.K54fJgGL();
        throw null;
    }

    public Object l844Z(H17WEKefp h17WEKefp, Skjdi skjdi) {
        new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi)).rj2oTU();
        Axs8n.RJNeFuOXC();
        throw null;
    }

    public Object ul9uLJUM(Uri uri, Skjdi skjdi) {
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
        fphcpxco.rj2oTU();
        this.f6rOkeW.registerTrigger(uri, new dSta2FfV2(0), new ZUTvJer9(fphcpxco));
        Object VqSO4Lt = fphcpxco.VqSO4Lt();
        return VqSO4Lt == cHVQD.ADIKda ? VqSO4Lt : RHta768t.f6rOkeW;
    }

    public Object whjgU(Skjdi skjdi) {
        PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(skjdi));
        fphcpxco.rj2oTU();
        this.f6rOkeW.getMeasurementApiStatus(new dSta2FfV2(0), new ZUTvJer9(fphcpxco));
        return fphcpxco.VqSO4Lt();
    }
}
