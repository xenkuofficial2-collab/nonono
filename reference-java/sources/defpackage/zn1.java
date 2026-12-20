package defpackage;

/* loaded from: classes2.dex */
public final class zn1 implements ho1 {
    public final hm1 f6rOkeW;

    public zn1(hm1 hm1Var) {
        this.f6rOkeW = hm1Var;
    }

    @Override // defpackage.ho1
    public final void AAWjF6fH(Object obj, Billing_jm jmVar) {
        throw cJndfciT.K9OlLG(obj);
    }

    @Override // defpackage.ho1
    public final void ADIKda(Object obj, ZsGXTw2sM zsGXTw2sM, xm1 xm1Var) {
        DepthMeshTextureRenderer.WfEYtijf(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.ho1
    public final boolean HFMOOd6dn(en1 en1Var, en1 en1Var2) {
        return en1Var.zzt.equals(en1Var2.zzt);
    }

    @Override // defpackage.ho1
    public final boolean UgSSdblux(Object obj) {
        throw cJndfciT.K9OlLG(obj);
    }

    @Override // defpackage.ho1
    public final void ezDzCv6(Object obj) {
        no1 no1Var = ((en1) obj).zzt;
        if (no1Var.l844Z) {
            no1Var.l844Z = false;
        }
        throw cJndfciT.K9OlLG(obj);
    }

    @Override // defpackage.ho1
    public final en1 f6rOkeW() {
        hm1 hm1Var = this.f6rOkeW;
        if (hm1Var instanceof en1) {
            return ((en1) hm1Var).wZgCypW();
        }
        bn1 bn1Var = (bn1) ((en1) hm1Var).v1apS(5, null);
        boolean pCMOplmOO = bn1Var.AAWjF6fH.pCMOplmOO();
        en1 en1Var = bn1Var.AAWjF6fH;
        if (!pCMOplmOO) {
            return en1Var;
        }
        en1Var.getClass();
        bo1.whjgU.f6rOkeW(en1Var.getClass()).ezDzCv6(en1Var);
        en1Var.ADIKda();
        return bn1Var.AAWjF6fH;
    }

    @Override // defpackage.ho1
    public final int l844Z(en1 en1Var) {
        return en1Var.zzt.hashCode();
    }

    @Override // defpackage.ho1
    public final void pCMOplmOO(Object obj, byte[] bArr, int i, int i2, kk0 kk0Var) {
        en1 en1Var = (en1) obj;
        if (en1Var.zzt == no1.UgSSdblux) {
            en1Var.zzt = no1.f6rOkeW();
        }
        throw cJndfciT.K9OlLG(obj);
    }

    @Override // defpackage.ho1
    public final void ul9uLJUM(Object obj, Object obj2) {
        GLRender_Nah0nt.A05T2PMh(obj, obj2);
    }

    @Override // defpackage.ho1
    public final int whjgU(en1 en1Var) {
        no1 no1Var = en1Var.zzt;
        int i = no1Var.ul9uLJUM;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < no1Var.f6rOkeW; i3++) {
            int i4 = no1Var.whjgU[i3] >>> 3;
            pm1 pm1Var = (pm1) no1Var.ezDzCv6[i3];
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
            int numberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
            int numberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i4) * 9;
            int numberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
            int yzolvGg = pm1Var.yzolvGg();
            int i5 = (352 - numberOfLeadingZeros) >>> 6;
            i2 = v9PYFr2V.ul9uLJUM((352 - numberOfLeadingZeros4) >>> 6, (H6OWkXZ5h.ul9uLJUM(yzolvGg, 9, 352) >>> 6) + yzolvGg, ((352 - numberOfLeadingZeros2) >>> 6) + ((352 - numberOfLeadingZeros3) >>> 6) + i5 + i5, i2);
        }
        no1Var.ul9uLJUM = i2;
        return i2;
    }
}
