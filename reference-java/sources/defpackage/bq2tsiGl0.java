package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class bq2tsiGl0 extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ long AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public bq2tsiGl0(Context context, String str, xIoW1C xiow1c, long j, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, Skjdi skjdi) {
        super(2, skjdi);
        this.QVd7WzeM = context;
        this.ETXmI = str;
        this.yzolvGg = xiow1c;
        this.AAWjF6fH = j;
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = bcoboemnl2;
        this.K9OlLG = bcoboemnl3;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.ETXmI;
        switch (i) {
            case 0:
                return new bq2tsiGl0((Context) this.QVd7WzeM, (String) obj6, (xIoW1C) obj5, this.AAWjF6fH, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi);
            default:
                bq2tsiGl0 bq2tsigl0 = new bq2tsiGl0((WM98S7JRC) obj6, (Graphics_HFC7p) obj5, (wGMl1V) obj4, this.AAWjF6fH, (d5WrvaYu) obj3, (fGWhN) obj2, skjdi);
                bq2tsigl0.QVd7WzeM = obj;
                return bq2tsigl0;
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
        return ((bq2tsiGl0) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
    /* JADX WARN: Type inference failed for: r1v3, types: [DataModel_QTFpCLH] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Long qTFpCLH;
        IUHvM ETXmI;
        int max;
        Double d;
        Object qTFpCLH2;
        int i = this.ADIKda;
        Object obj2 = this.K9OlLG;
        Object obj3 = this.wZgCypW;
        Object obj4 = this.LyrUgTu;
        Object obj5 = this.yzolvGg;
        Object obj6 = this.ETXmI;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context = (Context) this.QVd7WzeM;
                String str = (String) obj6;
                String str2 = (String) ((bcOBOeMNL) obj4).getValue();
                GrZwg.QVd7WzeM.getClass();
                GrZwg LyrUgTu = Model3D_ts1.LyrUgTu(str2);
                int intValue = ((Number) ((bcOBOeMNL) obj3).getValue()).intValue();
                oV6mVb ov6mvb = (oV6mVb) ((bcOBOeMNL) obj2).getValue();
                context.getClass();
                str.getClass();
                ov6mvb.getClass();
                Y09XYd5v j8bBm6Bc = ModelVideoImportPipeline.j8bBm6Bc(context, (xIoW1C) obj5, LyrUgTu, intValue, ov6mvb);
                MqzS0vao mqzS0vao = j8bBm6Bc.ezDzCv6;
                int i2 = mqzS0vao.f6rOkeW;
                int i3 = mqzS0vao.whjgU;
                int i4 = mqzS0vao.UgSSdblux;
                long j = this.AAWjF6fH;
                if (j > 0 && i4 > 0) {
                    try {
                        ETXmI = EffectDef_ZbzY8.ETXmI(context.getSharedPreferences("keyflow_export_speed", 0).getString(str, null));
                        max = Math.max(1, (int) Math.ceil((j / 1000.0d) * i4));
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (i2 > 0 && i3 > 0 && max > 0) {
                        d = Double.valueOf(i2 * i3 * max);
                        qTFpCLH = EffectDef_ZbzY8.wZgCypW(ETXmI, d);
                        r2 = qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH;
                    }
                    d = null;
                    qTFpCLH = EffectDef_ZbzY8.wZgCypW(ETXmI, d);
                    r2 = qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH;
                }
                return j8bBm6Bc.f6rOkeW(r2);
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                wGMl1V wgml1v = (wGMl1V) obj4;
                try {
                    qTFpCLH2 = EffectDef_q6Jrxn.nccOKIk2y((WM98S7JRC) obj6, (Graphics_HFC7p) obj5, wgml1v.ADIKda, wgml1v.AAWjF6fH, this.AAWjF6fH, (d5WrvaYu) obj3, (fGWhN) obj2);
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH2;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public bq2tsiGl0(WM98S7JRC wm98s7jrc, Graphics_HFC7p hFC7p, wGMl1V wgml1v, long j, d5WrvaYu d5wrvayu, fGWhN fgwhn, Skjdi skjdi) {
        super(2, skjdi);
        this.ETXmI = wm98s7jrc;
        this.yzolvGg = hFC7p;
        this.LyrUgTu = wgml1v;
        this.AAWjF6fH = j;
        this.wZgCypW = d5wrvayu;
        this.K9OlLG = fgwhn;
    }
}
