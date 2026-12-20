package defpackage;

/* loaded from: classes.dex */
public final class xPzoRE {
    public static final WorkMgr_kKz4q HFMOOd6dn = GLRender_Nah0nt.BeCsUfuE(new Lzb0T(11), new nPYtsYGf(25));
    public final DataModel_V5wTnZ UgSSdblux;
    public final DataModel_j7erPF f6rOkeW;
    public final DataModel_j7erPF whjgU = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
    public final DataModel_rDGEZzxE ezDzCv6 = new DataModel_rDGEZzxE(0);
    public G47j96X ul9uLJUM = G47j96X.l844Z;
    public long l844Z = daAp3zg.whjgU;

    public xPzoRE(m2OfPOg7 m2ofpog7, float f) {
        this.f6rOkeW = new DataModel_j7erPF(f);
        this.UgSSdblux = new DataModel_V5wTnZ(m2ofpog7, Graphics_yhKfRoIU.nccOKIk2y);
    }

    public final void f6rOkeW(m2OfPOg7 m2ofpog7, G47j96X g47j96X, int i, int i2) {
        float f = i2 - i;
        this.whjgU.ADIKda(f);
        float f2 = g47j96X.f6rOkeW;
        float f3 = g47j96X.whjgU;
        G47j96X g47j96X2 = this.ul9uLJUM;
        float f4 = g47j96X2.f6rOkeW;
        DataModel_j7erPF j7erpf = this.f6rOkeW;
        if (f2 != f4 || f3 != g47j96X2.whjgU) {
            boolean Ads_z = m2ofpog7 == m2OfPOg7.ADIKda;
            if (Ads_z) {
                f2 = f3;
            }
            float f5 = Ads_z ? g47j96X.ul9uLJUM : g47j96X.ezDzCv6;
            float HFMOOd6dn2 = j7erpf.HFMOOd6dn();
            float f6 = i;
            float UI_f7 = HFMOOd6dn2 + f6;
            j7erpf.ADIKda(j7erpf.HFMOOd6dn() + ((f5 <= UI_f7 && (f2 >= HFMOOd6dn2 || f5 - f2 <= f6)) ? (f2 >= HFMOOd6dn2 || f5 - f2 > f6) ? 0.0f : f2 - HFMOOd6dn2 : f5 - UI_f7));
            this.ul9uLJUM = g47j96X;
        }
        j7erpf.ADIKda(EffectDef_p54LN8d.j8bBm6Bc(j7erpf.HFMOOd6dn(), TimelineKeyframeEngine.ezDzCv6, f));
        this.ezDzCv6.ADIKda(i);
    }
}
