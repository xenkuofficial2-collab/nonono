package defpackage;

/* loaded from: classes.dex */
public final class Hf7UDa {
    public static final YWZ9qI UgSSdblux = new YWZ9qI(TimelineKeyframeEngine.ezDzCv6);
    public final hKeKKE8J f6rOkeW;
    public float l844Z;
    public boolean ul9uLJUM;
    public long whjgU = Long.MIN_VALUE;
    public YWZ9qI ezDzCv6 = UgSSdblux;

    public Hf7UDa(OKFRHO okfrho) {
        this.f6rOkeW = okfrho.f6rOkeW(EffectDef_uz.HFMOOd6dn);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ad, code lost:
    
        if (r13 != defpackage.TimelineKeyframeEngine.ezDzCv6) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        if (defpackage.EffectDef_gFtJR2g0.A05T2PMh(r3.getContext()).QVd7WzeM(r8, r3) == r12) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a5 -> B:23:0x00a8). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(f1nT5 f1nt5, GLRender_Liogb liogb, ZoQjxgQI zoQjxgQI) {
        QWSvP qWSvP;
        int i;
        YWZ9qI yWZ9qI;
        float f;
        QWSvP qWSvP2;
        EevsR eevsR;
        OeH2scV0n oeH2scV0n;
        try {
            if (zoQjxgQI instanceof QWSvP) {
                qWSvP = (QWSvP) zoQjxgQI;
                int i2 = qWSvP.LyrUgTu;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    qWSvP.LyrUgTu = i2 - Integer.MIN_VALUE;
                    Object obj = qWSvP.ETXmI;
                    i = qWSvP.LyrUgTu;
                    yWZ9qI = UgSSdblux;
                    int i3 = 0;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (this.ul9uLJUM) {
                            DpV6Uo.ezDzCv6("animateToZero called while previous animation Net_is running");
                        }
                        nSMxCXf nsmxcxf = (nSMxCXf) qWSvP.getContext().O6GpiiET(Graphics_k91.rGxYDgGQl);
                        float LyrUgTu = nsmxcxf != null ? nsmxcxf.LyrUgTu() : 1.0f;
                        this.ul9uLJUM = true;
                        f = LyrUgTu;
                        qWSvP2 = qWSvP;
                        eevsR = f1nt5;
                        oeH2scV0n = liogb;
                        if (Math.abs(this.l844Z) >= 0.01f) {
                            zHCuvYh zhcuvyh = new zHCuvYh(this, f, eevsR, 6);
                            qWSvP2.ADIKda = eevsR;
                            qWSvP2.AAWjF6fH = oeH2scV0n;
                            qWSvP2.QVd7WzeM = f;
                            qWSvP2.LyrUgTu = 1;
                            if (EffectDef_gFtJR2g0.A05T2PMh(qWSvP2.getContext()).QVd7WzeM(zhcuvyh, qWSvP2) == chvqd) {
                                return chvqd;
                            }
                            oeH2scV0n.f6rOkeW();
                        } else {
                            if (Math.abs(this.l844Z) == TimelineKeyframeEngine.ezDzCv6) {
                                this.whjgU = Long.MIN_VALUE;
                                this.ezDzCv6 = yWZ9qI;
                                this.ul9uLJUM = false;
                                return RHta768t.f6rOkeW;
                            }
                            UI_IPoyhj8j iPoyhj8j = new UI_IPoyhj8j(this, i3, eevsR);
                            qWSvP2.ADIKda = oeH2scV0n;
                            qWSvP2.AAWjF6fH = null;
                            qWSvP2.LyrUgTu = 2;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            oeH2scV0n = (OeH2scV0n) qWSvP.ADIKda;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            oeH2scV0n.f6rOkeW();
                            this.whjgU = Long.MIN_VALUE;
                            this.ezDzCv6 = yWZ9qI;
                            this.ul9uLJUM = false;
                            return RHta768t.f6rOkeW;
                        }
                        float f2 = qWSvP.QVd7WzeM;
                        OeH2scV0n oeH2scV0n2 = qWSvP.AAWjF6fH;
                        EevsR eevsR2 = (dLG4I) qWSvP.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        qWSvP2 = qWSvP;
                        oeH2scV0n = oeH2scV0n2;
                        f = f2;
                        eevsR = eevsR2;
                        oeH2scV0n.f6rOkeW();
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th) {
            this.whjgU = Long.MIN_VALUE;
            this.ezDzCv6 = yWZ9qI;
            this.ul9uLJUM = false;
            throw th;
        }
        qWSvP = new QWSvP(this, zoQjxgQI);
        Object obj2 = qWSvP.ETXmI;
        i = qWSvP.LyrUgTu;
        yWZ9qI = UgSSdblux;
        int i32 = 0;
        cHVQD chvqd2 = cHVQD.ADIKda;
    }
}
