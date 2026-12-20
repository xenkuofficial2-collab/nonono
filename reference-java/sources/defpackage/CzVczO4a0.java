package defpackage;

import android.os.SystemClock;
import java.util.List;

/* loaded from: classes.dex */
public final class CzVczO4a0 extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ CzVczO4a0(bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new CzVczO4a0(this.QVd7WzeM, skjdi, 0);
            case 1:
                return new CzVczO4a0(this.QVd7WzeM, skjdi, 1);
            default:
                return new CzVczO4a0(this.QVd7WzeM, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((CzVczO4a0) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
    
        if (r1 >= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003d, code lost:
    
        if (r1 < 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006a -> B:7:0x006e). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long elapsedRealtime;
        switch (this.ADIKda) {
            case 0:
                cHVQD chvqd = cHVQD.ADIKda;
                int i = this.AAWjF6fH;
                if (i == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    if (EffectDef_vg0.nccOKIk2y(450L, this) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                bcOBOeMNL bcoboemnl = this.QVd7WzeM;
                List list = Timeline_G5BExk.f6rOkeW;
                bcoboemnl.setValue(Boolean.TRUE);
                return RHta768t.f6rOkeW;
            case 1:
                RHta768t rHta768t = RHta768t.f6rOkeW;
                bcOBOeMNL bcoboemnl2 = this.QVd7WzeM;
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    float f = TimelineKeyframeEngine.f6rOkeW;
                    if (((Boolean) bcoboemnl2.getValue()).booleanValue()) {
                        this.AAWjF6fH = 1;
                        if (EffectDef_vg0.nccOKIk2y(140L, this) == chvqd2) {
                            return chvqd2;
                        }
                    }
                    return rHta768t;
                }
                if (i2 != 1) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                UI_s6jImW7A.rGxYDgGQl(obj);
                float f2 = TimelineKeyframeEngine.f6rOkeW;
                bcoboemnl2.setValue(Boolean.FALSE);
                return rHta768t;
            default:
                cHVQD chvqd3 = cHVQD.ADIKda;
                int i3 = this.AAWjF6fH;
                if (i3 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (DepthMeshTextureRenderer.DeqBrqJkz < 2 || SystemClock.elapsedRealtime() - DepthMeshTextureRenderer.nxY6Wnl > 1800000) {
                        elapsedRealtime = DepthMeshTextureRenderer.nxY6Wnl - SystemClock.elapsedRealtime();
                        break;
                    }
                    elapsedRealtime = 0;
                    bcOBOeMNL bcoboemnl3 = this.QVd7WzeM;
                    if (elapsedRealtime > 0) {
                    }
                } else {
                    if (i3 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (DepthMeshTextureRenderer.DeqBrqJkz >= 2 || SystemClock.elapsedRealtime() - DepthMeshTextureRenderer.nxY6Wnl > 1800000) {
                        elapsedRealtime = DepthMeshTextureRenderer.nxY6Wnl - SystemClock.elapsedRealtime();
                        break;
                    }
                    elapsedRealtime = 0;
                    bcOBOeMNL bcoboemnl32 = this.QVd7WzeM;
                    if (elapsedRealtime > 0) {
                        bcoboemnl32.setValue(0);
                        return RHta768t.f6rOkeW;
                    }
                    bcoboemnl32.setValue(Integer.valueOf((int) ((999 + elapsedRealtime) / 1000)));
                    long intValue = elapsedRealtime - ((((Number) this.QVd7WzeM.getValue()).intValue() - 1) * 1000);
                    this.AAWjF6fH = 1;
                    if (EffectDef_vg0.nccOKIk2y(intValue, this) == chvqd3) {
                        return chvqd3;
                    }
                    if (DepthMeshTextureRenderer.DeqBrqJkz >= 2) {
                    }
                    elapsedRealtime = DepthMeshTextureRenderer.nxY6Wnl - SystemClock.elapsedRealtime();
                }
                break;
        }
    }
}
