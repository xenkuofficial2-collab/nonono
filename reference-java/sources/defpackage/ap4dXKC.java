package defpackage;

import android.content.Context;
import android.net.Uri;
import java.Ads_io.File;
import java.Ads_io.InputStream;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class ap4dXKC extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public /* synthetic */ Object ADIKda;
    public final /* synthetic */ DataModel_EyVXRY ETXmI;
    public final /* synthetic */ Uri QVd7WzeM;
    public final /* synthetic */ float yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ap4dXKC(Context context, Uri uri, DataModel_EyVXRY eyVXRY, float f, Skjdi skjdi) {
        super(2, skjdi);
        this.AAWjF6fH = context;
        this.QVd7WzeM = uri;
        this.ETXmI = eyVXRY;
        this.yzolvGg = f;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        ap4dXKC ap4dxkc = new ap4dXKC(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, skjdi);
        ap4dxkc.ADIKda = obj;
        return ap4dxkc;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((ap4dXKC) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        ODAl9zR2E oDAl9zR2E = ODAl9zR2E.VqSO4Lt;
        Uri uri = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        umLoksz umloksz = (umLoksz) this.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        URTwCe9Pt wZgCypW = umloksz.wZgCypW();
        try {
            String l844Z = Graphics_BpEJa7.l844Z(context, uri);
            if (l844Z == null) {
                throw new ryLm9ErVE(ODAl9zR2E.QVd7WzeM, null, new VF0DVqz("missing file extension", null, null), 2);
            }
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            if (openInputStream != null) {
                float f = this.yzolvGg;
                try {
                    Set set = Model3D_q6eSUR5E.f6rOkeW;
                    File filesDir = context.getFilesDir();
                    filesDir.getClass();
                    Object f6rOkeW = Model3D_q6eSUR5E.f6rOkeW(filesDir, openInputStream, l844Z, f, x0L6IWKM.VqSO4Lt, Graphics_DiI5B.VqSO4Lt, new Yuw8yeiD(7, wZgCypW), AudioDecodeAAC_Merged.jFnKp(context), context.getCacheDir(), new qvLrDS(14));
                    openInputStream.close();
                    obj2 = f6rOkeW;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        EffectDef_ts0.DeqBrqJkz(openInputStream, th);
                        throw th2;
                    }
                }
            } else {
                Lo1wW3vo lo1wW3vo = new Lo1wW3vo(oDAl9zR2E, null);
                EffectDef_kpF3wsvz.EdgpIq(lo1wW3vo, "unknown");
                obj2 = lo1wW3vo;
            }
            this.ETXmI.ADIKda = obj2 instanceof aYvwq5I ? (aYvwq5I) obj2 : null;
            return obj2;
        } catch (OutOfMemoryError unused) {
            Lo1wW3vo UhKhm3qDn = EffectDef_kpF3wsvz.UhKhm3qDn();
            EffectDef_kpF3wsvz.EdgpIq(UhKhm3qDn, "unknown");
            return UhKhm3qDn;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            boolean Ads_z = e2 instanceof ryLm9ErVE;
            if (Ads_z) {
                oDAl9zR2E = ((ryLm9ErVE) e2).ADIKda;
            }
            ryLm9ErVE rylm9erve = Ads_z ? (ryLm9ErVE) e2 : null;
            Lo1wW3vo lo1wW3vo2 = new Lo1wW3vo(oDAl9zR2E, rylm9erve != null ? rylm9erve.AAWjF6fH : null);
            EffectDef_kpF3wsvz.EdgpIq(lo1wW3vo2, "unknown");
            return lo1wW3vo2;
        }
    }
}
