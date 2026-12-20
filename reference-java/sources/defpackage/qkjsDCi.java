package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class qkjsDCi implements dLG4I {
    public final /* synthetic */ jQluvKfRB AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ qkjsDCi(jQluvKfRB jqluvkfrb, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = jqluvkfrb;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i;
        int i2 = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        jQluvKfRB jqluvkfrb = this.AAWjF6fH;
        switch (i2) {
            case 0:
                YycEtMW9G yycEtMW9G = (YycEtMW9G) obj;
                jqluvkfrb.QVd7WzeM.ADIKda((int) (yycEtMW9G.f6rOkeW >> 32));
                jqluvkfrb.ETXmI.ADIKda((int) (yycEtMW9G.f6rOkeW & 4294967295L));
                return rHta768t;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                XDGk235gC xDGk235gC = jqluvkfrb.ezDzCv6;
                DataModel_j7erPF j7erpf = jqluvkfrb.ul9uLJUM;
                float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(floatValue, ((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue());
                int i3 = jqluvkfrb.f6rOkeW;
                boolean Ads_z = false;
                if (i3 > 0 && (i = i3 + 1) >= 0) {
                    float f = j8bBm6Bc;
                    float f2 = f;
                    int i4 = 0;
                    while (true) {
                        float Nz1TwXGk = AudioDecodeAAC_Merged.Nz1TwXGk(((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue(), i4 / i);
                        float f3 = Nz1TwXGk - j8bBm6Bc;
                        if (Math.abs(f3) <= f) {
                            f = Math.abs(f3);
                            f2 = Nz1TwXGk;
                        }
                        if (i4 != i) {
                            i4++;
                        } else {
                            j8bBm6Bc = f2;
                        }
                    }
                }
                if (j8bBm6Bc != j7erpf.HFMOOd6dn()) {
                    if (j8bBm6Bc != j7erpf.HFMOOd6dn()) {
                        dLG4I dlg4i = jqluvkfrb.l844Z;
                        if (dlg4i != null) {
                            dlg4i.invoke(Float.valueOf(j8bBm6Bc));
                        } else {
                            jqluvkfrb.ul9uLJUM(j8bBm6Bc);
                        }
                    }
                    OeH2scV0n oeH2scV0n = jqluvkfrb.whjgU;
                    if (oeH2scV0n != null) {
                        oeH2scV0n.f6rOkeW();
                    }
                    Ads_z = true;
                }
                return Boolean.valueOf(Ads_z);
            default:
                jqluvkfrb.whjgU(TimelineKeyframeEngine.ezDzCv6);
                jqluvkfrb.wZgCypW.f6rOkeW();
                return rHta768t;
        }
    }
}
