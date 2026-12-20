package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import com.google.mediapipe.proto.CalculatorProto;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final class MLInfer_a02 implements w3, d62, g42 {
    public boolean ADIKda;
    public ry1 HFMOOd6dn;
    public kc0 UgSSdblux;
    public final o7 ezDzCv6;
    public final Timeline_t78RT f6rOkeW;
    public final SparseArray l844Z;
    public rm0 pCMOplmOO;
    public final t1 ul9uLJUM;
    public final a7 whjgU;

    public MLInfer_a02(Timeline_t78RT t78rt) {
        t78rt.getClass();
        this.f6rOkeW = t78rt;
        String str = to0.f6rOkeW;
        Looper myLooper = Looper.myLooper();
        this.UgSSdblux = new kc0((myLooper == null ? Looper.getMainLooper() : myLooper).getThread());
        a7 a7Var = new a7();
        this.whjgU = a7Var;
        this.ezDzCv6 = new o7();
        t1 t1Var = new t1();
        t1Var.ADIKda = a7Var;
        d41 d41Var = h41.AAWjF6fH;
        t1Var.AAWjF6fH = l51.yzolvGg;
        t1Var.QVd7WzeM = r51.ETXmI;
        this.ul9uLJUM = t1Var;
        this.l844Z = new SparseArray();
    }

    @Override // defpackage.d62
    public final void AAWjF6fH(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg, int i2) {
        rj2oTU(efpUr(i, w52Var), 1000, new bb1(29, (byte) 0));
    }

    @Override // defpackage.w3
    public final void ADIKda() {
        rj2oTU(rGxYDgGQl(), 6, new jz1(2));
    }

    @Override // defpackage.w3
    public final void CaRhJh1(ot1 ot1Var) {
        w52 w52Var;
        rj2oTU((ot1Var == null || (w52Var = ot1Var.K9OlLG) == null) ? rGxYDgGQl() : v1apS(w52Var), 10, new iz1(3));
    }

    @Override // defpackage.w3
    public final void ETXmI() {
        rj2oTU(rGxYDgGQl(), 2, new iz1(1));
    }

    @Override // defpackage.w3
    public final void HFMOOd6dn() {
        rj2oTU(rGxYDgGQl(), -1, new lz1(1));
    }

    @Override // defpackage.w3
    public final void Je7HgT(int i) {
        ty1 rGxYDgGQl = rGxYDgGQl();
        rj2oTU(rGxYDgGQl, 4, new yvIgG(rGxYDgGQl, i));
    }

    @Override // defpackage.d62
    public final void K9OlLG(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg) {
        rj2oTU(efpUr(i, w52Var), 1002, new iz1(0));
    }

    @Override // defpackage.w3
    public final void LjzdkTaiR() {
        rj2oTU(kYyJL6z(), 22, new xa1(27));
    }

    @Override // defpackage.w3
    public final void LyrUgTu() {
        rj2oTU(kYyJL6z(), 21, new iz1(4));
    }

    public final ty1 O6GpiiET(g8 g8Var, int i, w52 w52Var) {
        w52 w52Var2 = true == g8Var.HFMOOd6dn() ? null : w52Var;
        this.f6rOkeW.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean Ads_z = false;
        if (g8Var.equals(this.HFMOOd6dn.VDagiOUD()) && i == this.HFMOOd6dn.vzmVbI()) {
            Ads_z = true;
        }
        long j = 0;
        if (w52Var2 == null || !w52Var2.whjgU()) {
            if (Ads_z) {
                ry1 ry1Var = this.HFMOOd6dn;
                ry1Var.QVd7WzeM.whjgU();
                MLInfer_gw1 gw1Var = ry1Var.AAWjF6fH;
                gw1Var.QEqajtNvz();
                j = gw1Var.qoO48dx(gw1Var.oi1me3gJ);
            } else if (!g8Var.HFMOOd6dn()) {
                g8Var.whjgU(i, this.ezDzCv6, 0L).getClass();
                j = to0.rGxYDgGQl(0L);
            }
        } else if (Ads_z && this.HFMOOd6dn.wG8XtF() == w52Var2.whjgU && this.HFMOOd6dn.JYMJURE() == w52Var2.ezDzCv6) {
            j = this.HFMOOd6dn.E9Jdjt();
        }
        w52 w52Var3 = (w52) this.ul9uLJUM.ETXmI;
        g8 VDagiOUD = this.HFMOOd6dn.VDagiOUD();
        int vzmVbI = this.HFMOOd6dn.vzmVbI();
        long E9Jdjt = this.HFMOOd6dn.E9Jdjt();
        ry1 ry1Var2 = this.HFMOOd6dn;
        ry1Var2.QVd7WzeM.whjgU();
        return new ty1(elapsedRealtime, g8Var, i, w52Var2, j, VDagiOUD, vzmVbI, w52Var3, E9Jdjt, ry1Var2.AAWjF6fH.hI1BdXh());
    }

    @Override // defpackage.w3
    public final void QVd7WzeM() {
        rj2oTU(rGxYDgGQl(), 7, new lz1(2));
    }

    @Override // defpackage.w3
    public final void QsFrG(ot1 ot1Var) {
        w52 w52Var;
        ty1 rGxYDgGQl = (ot1Var == null || (w52Var = ot1Var.K9OlLG) == null) ? rGxYDgGQl() : v1apS(w52Var);
        rj2oTU(rGxYDgGQl, 10, new z30(rGxYDgGQl, ot1Var));
    }

    @Override // defpackage.w3
    public final void UgSSdblux() {
        rj2oTU(rGxYDgGQl(), 1, new lz1(0));
    }

    @Override // defpackage.w3
    public final void VqSO4Lt() {
        rj2oTU(rGxYDgGQl(), 12, new jz1(3));
    }

    public final ty1 efpUr(int i, w52 w52Var) {
        ry1 ry1Var = this.HFMOOd6dn;
        ry1Var.getClass();
        if (w52Var != null) {
            return ((g8) ((r51) this.ul9uLJUM.QVd7WzeM).get(w52Var)) != null ? v1apS(w52Var) : O6GpiiET(g8.f6rOkeW, i, w52Var);
        }
        g8 VDagiOUD = ry1Var.VDagiOUD();
        if (i >= VDagiOUD.f6rOkeW()) {
            VDagiOUD = g8.f6rOkeW;
        }
        return O6GpiiET(VDagiOUD, i, null);
    }

    @Override // defpackage.w3
    public final void ezDzCv6() {
        rj2oTU(rGxYDgGQl(), 3, new jz1(1));
    }

    @Override // defpackage.w3
    public final void f6rOkeW() {
    }

    public final ty1 kYyJL6z() {
        return v1apS((w52) this.ul9uLJUM.LyrUgTu);
    }

    @Override // defpackage.w3
    public final void l844Z() {
        rj2oTU(rGxYDgGQl(), 13, new kz1(1));
    }

    @Override // defpackage.w3
    public final void nRQYckxJL(zi ziVar) {
        ty1 kYyJL6z = kYyJL6z();
        rj2oTU(kYyJL6z, 25, new UI_kt(kYyJL6z, ziVar));
    }

    @Override // defpackage.w3
    public final void nccOKIk2y() {
        rj2oTU(kYyJL6z(), 23, new lz1(3));
    }

    @Override // defpackage.w3
    public final void pCMOplmOO() {
        rj2oTU(rGxYDgGQl(), 5, new iz1(2));
    }

    @Override // defpackage.d62
    public final void qLct9R1Ik(int i, w52 w52Var, mhYgwG mhygwg) {
        ty1 efpUr = efpUr(i, w52Var);
        rj2oTU(efpUr, 1004, new MediaCodec_y40(efpUr, 28, mhygwg));
    }

    public final ty1 rGxYDgGQl() {
        return v1apS((w52) this.ul9uLJUM.ETXmI);
    }

    public final void rj2oTU(ty1 ty1Var, int i, ga0 ga0Var) {
        this.l844Z.put(i, ty1Var);
        kc0 kc0Var = this.UgSSdblux;
        kc0Var.ezDzCv6(i, ga0Var);
        kc0Var.ul9uLJUM();
    }

    @Override // defpackage.w3
    public final void u7AVZt5() {
        rj2oTU(kYyJL6z(), 24, new xa1(29));
    }

    @Override // defpackage.w3
    public final void ul9uLJUM() {
        ry1 ry1Var = this.HFMOOd6dn;
        ry1Var.getClass();
        t1 t1Var = this.ul9uLJUM;
        t1Var.ETXmI = t1.LjzdkTaiR(ry1Var, (h41) t1Var.AAWjF6fH, (w52) t1Var.yzolvGg, (a7) t1Var.ADIKda);
        t1Var.O6GpiiET(ry1Var.VDagiOUD());
        rj2oTU(rGxYDgGQl(), 0, new kz1(0));
    }

    public final ty1 v1apS(w52 w52Var) {
        this.HFMOOd6dn.getClass();
        g8 g8Var = w52Var == null ? null : (g8) ((r51) this.ul9uLJUM.QVd7WzeM).get(w52Var);
        if (w52Var != null && g8Var != null) {
            return O6GpiiET(g8Var, g8Var.wZgCypW(w52Var.f6rOkeW, this.whjgU).ezDzCv6, w52Var);
        }
        int vzmVbI = this.HFMOOd6dn.vzmVbI();
        g8 VDagiOUD = this.HFMOOd6dn.VDagiOUD();
        if (vzmVbI >= VDagiOUD.f6rOkeW()) {
            VDagiOUD = g8.f6rOkeW;
        }
        return O6GpiiET(VDagiOUD, vzmVbI, null);
    }

    @Override // defpackage.w3
    public final void vm8bbaTX(int i, d5 d5Var, d5 d5Var2) {
        if (i == 1) {
            this.ADIKda = false;
            i = 1;
        }
        ry1 ry1Var = this.HFMOOd6dn;
        ry1Var.getClass();
        t1 t1Var = this.ul9uLJUM;
        t1Var.ETXmI = t1.LjzdkTaiR(ry1Var, (h41) t1Var.AAWjF6fH, (w52) t1Var.yzolvGg, (a7) t1Var.ADIKda);
        ty1 rGxYDgGQl = rGxYDgGQl();
        rj2oTU(rGxYDgGQl, 11, new yvIgG(rGxYDgGQl, i, d5Var, d5Var2));
    }

    public final void wG8XtF(ry1 ry1Var, Looper looper) {
        boolean Ads_z = true;
        if (this.HFMOOd6dn != null && !((h41) this.ul9uLJUM.AAWjF6fH).isEmpty()) {
            Ads_z = false;
        }
        PoseTrack_ATPsxy9L.QsFrG(Ads_z);
        this.HFMOOd6dn = ry1Var;
        Timeline_t78RT t78rt = this.f6rOkeW;
        this.pCMOplmOO = t78rt.nATouEU(looper, null);
        kc0 kc0Var = this.UgSSdblux;
        zz1 zz1Var = new zz1(this, ry1Var);
        kc0Var.getClass();
        this.UgSSdblux = new kc0(kc0Var.ul9uLJUM, looper, looper.getThread(), t78rt, zz1Var, kc0Var.ADIKda);
    }

    @Override // defpackage.d62
    public final void wZgCypW(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg) {
        rj2oTU(efpUr(i, w52Var), CalculatorProto.CalculatorGraphConfig.OPTIONS_FIELD_NUMBER, new MLInfer_gb1(29));
    }

    @Override // defpackage.w3
    public final void whjgU() {
        rj2oTU(rGxYDgGQl(), 14, new kz1(3));
    }

    @Override // defpackage.d62
    public final void yzolvGg(int i, w52 w52Var, p52 p52Var, mhYgwG mhygwg, IOException iOException, boolean Ads_z) {
        ty1 efpUr = efpUr(i, w52Var);
        rj2oTU(efpUr, PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER, new zk(efpUr, p52Var, mhygwg, iOException, Ads_z));
    }
}
