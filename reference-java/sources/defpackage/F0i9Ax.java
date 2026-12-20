package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class F0i9Ax extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ String QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ F0i9Ax(Context context, String str, String str2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new F0i9Ax(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 0);
            case 1:
                return new F0i9Ax(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 1);
            case 2:
                return new F0i9Ax(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 2);
            default:
                return new F0i9Ax(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, skjdi, 3);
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
        return ((F0i9Ax) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        String str = this.ETXmI;
        String str2 = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Timeline_CIEeezFy v1apS = EffectDef_kg2B870dM.v1apS(context, str2, str);
                if (v1apS != null) {
                    return v1apS;
                }
                d24Zke d24zke = d24Zke.BEZIER;
                Map singletonMap = Collections.singletonMap("blue", oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, 0L, -200.0f, d24zke, null, null, 0, null, null, null, null, 2033), new AXn6vn2N(null, 5000L, 200.0f, d24zke, null, null, 0, null, null, null, null, 2033), new AXn6vn2N(null, 10000L, -200.0f, d24zke, null, null, 0, null, null, null, null, 2033)));
                singletonMap.getClass();
                Map singletonMap2 = Collections.singletonMap("blue", oq9Xze3p.w1oFEcp8(new AXn6vn2N(null, 0L, TimelineKeyframeEngine.ezDzCv6, d24zke, null, null, 0, null, null, null, null, 2033), new AXn6vn2N(null, 5000L, -150.0f, d24zke, null, null, 0, null, null, null, null, 2033), new AXn6vn2N(null, 10000L, TimelineKeyframeEngine.ezDzCv6, d24zke, null, null, 0, null, null, null, null, 2033)));
                singletonMap2.getClass();
                DataModel_yluye yluyeVar = new DataModel_yluye("red", -200);
                DataModel_yluye yluyeVar2 = new DataModel_yluye("pink", 0);
                Integer valueOf = Integer.valueOf(org.mozilla.javascript.Context.VERSION_ES6);
                Map VIhQS3 = P70L5.VIhQS3(yluyeVar, yluyeVar2, new DataModel_yluye("blue", valueOf), new DataModel_yluye("cyan", 0));
                Map VIhQS32 = P70L5.VIhQS3(new DataModel_yluye("red", -200), new DataModel_yluye("pink", 0), new DataModel_yluye("blue", valueOf), new DataModel_yluye("cyan", -350));
                Map VIhQS33 = P70L5.VIhQS3(new DataModel_yluye("red", 100), new DataModel_yluye("pink", 100), new DataModel_yluye("blue", 100), new DataModel_yluye("cyan", 100));
                Map VIhQS34 = P70L5.VIhQS3(new DataModel_yluye("red", 0), new DataModel_yluye("pink", 0), new DataModel_yluye("blue", 0), new DataModel_yluye("cyan", 0));
                Float valueOf2 = Float.valueOf(0.5f);
                Map VIhQS35 = P70L5.VIhQS3(new DataModel_yluye("red", valueOf2), new DataModel_yluye("pink", valueOf2), new DataModel_yluye("blue", valueOf2), new DataModel_yluye("cyan", valueOf2));
                Map VIhQS36 = P70L5.VIhQS3(new DataModel_yluye("red", valueOf2), new DataModel_yluye("pink", valueOf2), new DataModel_yluye("blue", valueOf2), new DataModel_yluye("cyan", valueOf2));
                Float valueOf3 = Float.valueOf(1.0f);
                Map VIhQS37 = P70L5.VIhQS3(new DataModel_yluye("red", valueOf3), new DataModel_yluye("pink", valueOf3), new DataModel_yluye("blue", valueOf3), new DataModel_yluye("cyan", valueOf3));
                Boolean bool = Boolean.TRUE;
                Map VIhQS38 = P70L5.VIhQS3(new DataModel_yluye("red", bool), new DataModel_yluye("pink", bool), new DataModel_yluye("blue", bool), new DataModel_yluye("cyan", bool));
                Model3D_ts1 ts1Var = hdYbi.QVd7WzeM;
                return new Timeline_CIEeezFy(iSrlW8ZYG.ADIKda, VIhQS3, VIhQS32, VIhQS33, null, null, null, null, VIhQS34, VIhQS35, VIhQS36, VIhQS37, VIhQS38, null, null, null, null, null, null, P70L5.VIhQS3(new DataModel_yluye("kfPosX", singletonMap), new DataModel_yluye("kfPosY", singletonMap2)), null, null, 247455984);
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Timeline_CIEeezFy v1apS2 = EffectDef_kg2B870dM.v1apS(context, str2, str);
                if (v1apS2 == null) {
                    return null;
                }
                List list = v1apS2.f6rOkeW;
                Long valueOf4 = list.isEmpty() ? null : Long.valueOf(pE6DD.f6rOkeW(null, list));
                long longValue = valueOf4 != null ? valueOf4.longValue() : 5000L;
                return new DataModel_ghIqyIBc(Timeline_lw0.bZnQgG(v1apS2).f6rOkeW, new Long(longValue), Boolean.valueOf(Timeline_vOY1MgJ.wG8XtF(v1apS2, longValue)));
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                return EffectDef_kg2B870dM.v1apS(context, str2, str);
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                context.getClass();
                str.getClass();
                try {
                    File file = new File(context.getCacheDir(), "packages");
                    file.mkdirs();
                    File file2 = new File(file, str2);
                    GQ54eJClC.NrZbcH(file2, str);
                    oxz33 vnhhF08tq = DepthMeshTextureRenderer.vnhhF08tq(context, file2, str2, "application/octet-stream");
                    if (vnhhF08tq != null) {
                        return vnhhF08tq.whjgU;
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
        }
    }
}
