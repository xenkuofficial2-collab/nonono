package defpackage;

/* loaded from: classes.dex */
public final class lmSQ2x implements de0C1i {
    public final DataModel_V5wTnZ AAWjF6fH;
    public final UXKMcjV ADIKda;
    public final DataModel_V5wTnZ ETXmI;
    public final DataModel_V5wTnZ K9OlLG;
    public final DataModel_j7erPF LyrUgTu;
    public final /* synthetic */ makpzB O6GpiiET;
    public final DataModel_V5wTnZ QVd7WzeM;
    public Dr4CJZP VqSO4Lt;
    public final DataModel_cC6426 qLct9R1Ik;
    public final xrwK4I rGxYDgGQl;
    public boolean rj2oTU;
    public boolean wZgCypW;
    public final DataModel_V5wTnZ yzolvGg;

    public lmSQ2x(makpzB makpzb, Object obj, Dr4CJZP dr4CJZP, UXKMcjV uXKMcjV) {
        this.O6GpiiET = makpzb;
        this.ADIKda = uXKMcjV;
        DataModel_V5wTnZ Nz1TwXGk = EffectDef_lpDEzQ097.Nz1TwXGk(obj);
        this.AAWjF6fH = Nz1TwXGk;
        Object obj2 = null;
        this.QVd7WzeM = EffectDef_lpDEzQ097.Nz1TwXGk(EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 7, null));
        this.ETXmI = EffectDef_lpDEzQ097.Nz1TwXGk(new CCYij486c(ul9uLJUM(), uXKMcjV, obj, Nz1TwXGk.getValue(), dr4CJZP));
        this.yzolvGg = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        this.LyrUgTu = new DataModel_j7erPF(-1.0f);
        this.K9OlLG = EffectDef_lpDEzQ097.Nz1TwXGk(obj);
        this.VqSO4Lt = dr4CJZP;
        this.qLct9R1Ik = new DataModel_cC6426(ezDzCv6().ezDzCv6());
        Float f = (Float) hao1Yv.f6rOkeW.get(uXKMcjV);
        if (f != null) {
            float floatValue = f.floatValue();
            Dr4CJZP dr4CJZP2 = (Dr4CJZP) uXKMcjV.f6rOkeW.invoke(obj);
            int whjgU = dr4CJZP2.whjgU();
            for (int i = 0; i < whjgU; i++) {
                dr4CJZP2.l844Z(floatValue, i);
            }
            obj2 = this.ADIKda.whjgU.invoke(dr4CJZP2);
        }
        this.rGxYDgGQl = EffectDef_vg0.nATouEU(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 3, obj2);
    }

    public final void HFMOOd6dn(Object obj, Object obj2, PwOUBh pwOUBh) {
        this.AAWjF6fH.setValue(obj2);
        this.QVd7WzeM.setValue(pwOUBh);
        if (EffectDef_kpF3wsvz.efpUr(ezDzCv6().ETXmI, obj) && EffectDef_kpF3wsvz.efpUr(ezDzCv6().QVd7WzeM, obj2)) {
            return;
        }
        UgSSdblux(obj, false);
    }

    public final void UgSSdblux(Object obj, boolean Ads_z) {
        DataModel_V5wTnZ v5wTnZ = this.AAWjF6fH;
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(null, v5wTnZ.getValue());
        DataModel_cC6426 cc6426 = this.qLct9R1Ik;
        DataModel_V5wTnZ v5wTnZ2 = this.ETXmI;
        if (efpUr) {
            v5wTnZ2.setValue(new CCYij486c(this.rGxYDgGQl, this.ADIKda, obj, obj, this.VqSO4Lt.ezDzCv6()));
            this.wZgCypW = true;
            cc6426.ADIKda(ezDzCv6().ezDzCv6());
            return;
        }
        PwOUBh ul9uLJUM = (!Ads_z || this.rj2oTU) ? ul9uLJUM() : ul9uLJUM() instanceof xrwK4I ? ul9uLJUM() : this.rGxYDgGQl;
        makpzB makpzb = this.O6GpiiET;
        long l844Z = makpzb.l844Z();
        DataModel_V5wTnZ v5wTnZ3 = makpzb.pCMOplmOO;
        long j = 0;
        v5wTnZ2.setValue(new CCYij486c(l844Z <= 0 ? ul9uLJUM : new JBkC033(ul9uLJUM, makpzb.l844Z()), this.ADIKda, obj, v5wTnZ.getValue(), this.VqSO4Lt));
        cc6426.ADIKda(ezDzCv6().ezDzCv6());
        this.wZgCypW = false;
        v5wTnZ3.setValue(Boolean.TRUE);
        if (makpzb.HFMOOd6dn()) {
            DataModel_ku1nCC8J ku1ncc8j = makpzb.ADIKda;
            int size = ku1ncc8j.size();
            for (int i = 0; i < size; i++) {
                lmSQ2x lmsq2x = (lmSQ2x) ku1ncc8j.get(i);
                j = Math.max(j, lmsq2x.qLct9R1Ik.HFMOOd6dn());
                lmsq2x.l844Z();
            }
            v5wTnZ3.setValue(Boolean.FALSE);
        }
    }

    public final CCYij486c ezDzCv6() {
        return (CCYij486c) this.ETXmI.getValue();
    }

    @Override // defpackage.de0C1i
    public final Object getValue() {
        return this.K9OlLG.getValue();
    }

    public final void l844Z() {
        if (this.LyrUgTu.HFMOOd6dn() == -1.0f) {
            this.rj2oTU = true;
            boolean efpUr = EffectDef_kpF3wsvz.efpUr(ezDzCv6().QVd7WzeM, ezDzCv6().ETXmI);
            DataModel_V5wTnZ v5wTnZ = this.K9OlLG;
            if (efpUr) {
                v5wTnZ.setValue(ezDzCv6().QVd7WzeM);
            } else {
                v5wTnZ.setValue(ezDzCv6().HFMOOd6dn(0L));
                this.VqSO4Lt = ezDzCv6().l844Z(0L);
            }
        }
    }

    public final void pCMOplmOO(Object obj, PwOUBh pwOUBh) {
        if (this.wZgCypW && EffectDef_kpF3wsvz.efpUr(obj, null)) {
            return;
        }
        DataModel_V5wTnZ v5wTnZ = this.AAWjF6fH;
        boolean efpUr = EffectDef_kpF3wsvz.efpUr(v5wTnZ.getValue(), obj);
        DataModel_j7erPF j7erpf = this.LyrUgTu;
        if (efpUr && j7erpf.HFMOOd6dn() == -1.0f) {
            return;
        }
        v5wTnZ.setValue(obj);
        this.QVd7WzeM.setValue(pwOUBh);
        float HFMOOd6dn = j7erpf.HFMOOd6dn();
        DataModel_V5wTnZ v5wTnZ2 = this.K9OlLG;
        Object value = HFMOOd6dn == -3.0f ? obj : v5wTnZ2.getValue();
        DataModel_V5wTnZ v5wTnZ3 = this.yzolvGg;
        UgSSdblux(value, !((Boolean) v5wTnZ3.getValue()).booleanValue());
        v5wTnZ3.setValue(Boolean.valueOf(j7erpf.HFMOOd6dn() == -3.0f));
        if (j7erpf.HFMOOd6dn() >= TimelineKeyframeEngine.ezDzCv6) {
            v5wTnZ2.setValue(ezDzCv6().HFMOOd6dn((long) (j7erpf.HFMOOd6dn() * ezDzCv6().ezDzCv6())));
        } else if (j7erpf.HFMOOd6dn() == -3.0f) {
            v5wTnZ2.setValue(obj);
        }
        this.wZgCypW = false;
        j7erpf.ADIKda(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.K9OlLG.getValue() + ", target: " + this.AAWjF6fH.getValue() + ", spec: " + ul9uLJUM();
    }

    public final PwOUBh ul9uLJUM() {
        return (PwOUBh) this.QVd7WzeM.getValue();
    }
}
