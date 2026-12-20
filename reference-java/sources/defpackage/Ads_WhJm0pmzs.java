package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class Ads_WhJm0pmzs implements r40 {
    public final Object AAWjF6fH;
    public boolean ADIKda;
    public final Object ETXmI;
    public final Object K9OlLG;
    public final Object LyrUgTu;
    public final Object QVd7WzeM;
    public final Object VqSO4Lt;
    public final Object qLct9R1Ik;
    public Object rGxYDgGQl;
    public final Object rj2oTU;
    public final Object wZgCypW;
    public final Object yzolvGg;

    public Ads_WhJm0pmzs() {
        this.AAWjF6fH = new VuPSoDTsD[4];
        this.QVd7WzeM = new Matrix[4];
        this.ETXmI = new Matrix[4];
        this.yzolvGg = new PointF();
        this.LyrUgTu = new Path();
        this.wZgCypW = new Path();
        this.qLct9R1Ik = new VuPSoDTsD();
        this.rj2oTU = new float[2];
        this.rGxYDgGQl = new float[2];
        this.K9OlLG = new Path();
        this.VqSO4Lt = new Path();
        this.ADIKda = true;
        for (int i = 0; i < 4; i++) {
            ((VuPSoDTsD[]) this.AAWjF6fH)[i] = new VuPSoDTsD();
            ((Matrix[]) this.QVd7WzeM)[i] = new Matrix();
            ((Matrix[]) this.ETXmI)[i] = new Matrix();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    @Override // defpackage.r40
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AAWjF6fH(boolean Ads_z, Context context, n10 n10Var) {
        boolean z2;
        float f;
        boolean z3;
        boolean Ads_z4 = this.ADIKda;
        mn0 mn0Var = (mn0) this.ETXmI;
        zm0 zm0Var = (zm0) this.LyrUgTu;
        ah ahVar = (ah) this.VqSO4Lt;
        qv qvVar = (qv) PoseTrack_fr1.EdgpIq((pq) this.wZgCypW);
        try {
            UI_zs zsVar = (UI_zs) this.K9OlLG;
            if (zsVar.f8UnRI8()) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.OJjKHmD)).booleanValue()) {
                    zsVar = ((r80) this.QVd7WzeM).f6rOkeW(mn0Var.UgSSdblux, null, null);
                    zsVar.f14kZkD("/reward", new Ads_ng(5, (f40) qvVar.lfEweIeJ.ul9uLJUM()));
                    ((UI_q80) qvVar.j8bBm6Bc.ul9uLJUM()).f6rOkeW(zsVar, true, Ads_z4 ? ahVar : null, (ba0) this.rj2oTU);
                    zsVar.WfEYtijf().wZgCypW = new UI_kt(9, zsVar);
                    zsVar.WfEYtijf().K9OlLG = new z30(3, zsVar);
                    dn0 dn0Var = zm0Var.rj2oTU;
                    zsVar.rinpGNjq6(dn0Var.whjgU, dn0Var.f6rOkeW);
                }
            }
            UI_zs zsVar2 = zsVar;
            zsVar2.eqTAAq9U7(true);
            boolean z5 = false;
            boolean f6rOkeW = Ads_z4 ? ahVar.f6rOkeW(false) : false;
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            boolean ADIKda = UI_d22.ADIKda((Context) this.AAWjF6fH);
            if (Ads_z4) {
                synchronized (ahVar) {
                    z3 = ahVar.whjgU;
                }
                if (!z3) {
                    z2 = false;
                    z5 = true;
                    if (z5) {
                        f = TimelineKeyframeEngine.ezDzCv6;
                    } else {
                        synchronized (ahVar) {
                            f = ahVar.ezDzCv6;
                        }
                    }
                    ov1 ov1Var = new ov1(f6rOkeW, ADIKda, z2, f, Ads_z, zm0Var.nxY6Wnl, zm0Var.vnhhF08tq);
                    if (n10Var != null) {
                        n10Var.zPZt4ZDH();
                    }
                    o40 o40Var = (o40) qvVar.rDKpR1.ul9uLJUM();
                    int i = zm0Var.udFZ2CUi;
                    vQk05GH vqk05gh = (vQk05GH) this.yzolvGg;
                    String str = zm0Var.wG8XtF;
                    dn0 dn0Var2 = zm0Var.rj2oTU;
                    Ads_wa1.pCMOplmOO(context, new AdOverlayInfoParcel(o40Var, zsVar2, i, vqk05gh, str, ov1Var, dn0Var2.whjgU, dn0Var2.f6rOkeW, mn0Var.HFMOOd6dn, n10Var, zm0Var.whjgU() ? (Graphics_he0) this.qLct9R1Ik : null, zsVar2.K9OlLG()), true, (da0) this.rGxYDgGQl);
                }
                z5 = true;
            }
            z2 = z5;
            if (z5) {
            }
            ov1 ov1Var2 = new ov1(f6rOkeW, ADIKda, z2, f, Ads_z, zm0Var.nxY6Wnl, zm0Var.vnhhF08tq);
            if (n10Var != null) {
            }
            o40 o40Var2 = (o40) qvVar.rDKpR1.ul9uLJUM();
            int i2 = zm0Var.udFZ2CUi;
            vQk05GH vqk05gh2 = (vQk05GH) this.yzolvGg;
            String str2 = zm0Var.wG8XtF;
            dn0 dn0Var22 = zm0Var.rj2oTU;
            if (zm0Var.whjgU()) {
            }
            Ads_wa1.pCMOplmOO(context, new AdOverlayInfoParcel(o40Var2, zsVar2, i2, vqk05gh2, str2, ov1Var2, dn0Var22.whjgU, dn0Var22.f6rOkeW, mn0Var.HFMOOd6dn, n10Var, zm0Var.whjgU() ? (Graphics_he0) this.qLct9R1Ik : null, zsVar2.K9OlLG()), true, (da0) this.rGxYDgGQl);
        } catch (ht unused) {
            int i3 = s90.whjgU;
            s90.l844Z();
        }
    }

    public g8 ADIKda(int i, int i2, w62 w62Var) {
        boolean Ads_z = false;
        if (i >= 0 && i <= i2 && i2 <= ((ArrayList) this.ETXmI).size()) {
            Ads_z = true;
        }
        PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
        this.rGxYDgGQl = w62Var;
        yzolvGg(i, i2);
        return UgSSdblux();
    }

    public void ETXmI() {
        Iterator it = ((HashSet) this.VqSO4Lt).iterator();
        while (it.hasNext()) {
            tx1 tx1Var = (tx1) it.next();
            if (tx1Var.ezDzCv6.isEmpty()) {
                sx1 sx1Var = (sx1) ((HashMap) this.K9OlLG).get(tx1Var);
                if (sx1Var != null) {
                    sx1Var.f6rOkeW.K9OlLG(sx1Var.whjgU);
                }
                it.remove();
            }
        }
    }

    public g8 HFMOOd6dn(List list, w62 w62Var) {
        ArrayList arrayList = (ArrayList) this.ETXmI;
        yzolvGg(0, arrayList.size());
        return pCMOplmOO(arrayList.size(), list, w62Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [vx1, x52] */
    public void LyrUgTu(tx1 tx1Var) {
        t52 t52Var = tx1Var.f6rOkeW;
        ?? r1 = new x52() { // from class: vx1
            @Override // defpackage.x52
            public final void f6rOkeW(e52 e52Var, g8 g8Var) {
                rm0 rm0Var = ((MediaCodec_yw1) Ads_WhJm0pmzs.this.wZgCypW).wZgCypW;
                rm0Var.UgSSdblux(2);
                rm0Var.l844Z(22);
            }
        };
        qx1 qx1Var = new qx1(this, tx1Var);
        ((HashMap) this.K9OlLG).put(tx1Var, new sx1(t52Var, r1, qx1Var));
        String str = to0.f6rOkeW;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(myLooper, null);
        c62 c62Var = t52Var.ezDzCv6;
        c62Var.getClass();
        ((CopyOnWriteArrayList) c62Var.whjgU).add(new y52(handler, qx1Var));
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        new Handler(myLooper2, null);
        WorkMgr_kKz4q kkz4q = t52Var.ul9uLJUM;
        kkz4q.getClass();
        ((CopyOnWriteArrayList) kkz4q.QVd7WzeM).add(new f42(qx1Var));
        t52Var.LyrUgTu(r1, (s02) this.AAWjF6fH, (O2Vci) this.QVd7WzeM);
    }

    public g8 QVd7WzeM(w62 w62Var) {
        int size = ((ArrayList) this.ETXmI).size();
        if (w62Var.whjgU.length != size) {
            w62Var = new w62(new Random(w62Var.f6rOkeW.nextLong())).f6rOkeW(size);
        }
        this.rGxYDgGQl = w62Var;
        return UgSSdblux();
    }

    public g8 UgSSdblux() {
        ArrayList arrayList = (ArrayList) this.ETXmI;
        if (arrayList.isEmpty()) {
            return g8.f6rOkeW;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            tx1 tx1Var = (tx1) arrayList.get(i2);
            tx1Var.ul9uLJUM = i;
            i += tx1Var.f6rOkeW.wZgCypW.whjgU.f6rOkeW();
        }
        return new iy1(arrayList, (w62) this.rGxYDgGQl);
    }

    public g8 ezDzCv6(int i, List list, int i2) {
        ArrayList arrayList = (ArrayList) this.ETXmI;
        PoseTrack_ATPsxy9L.IexGxNR(i >= 0 && i <= i2 && i2 <= arrayList.size());
        PoseTrack_ATPsxy9L.IexGxNR(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((tx1) arrayList.get(i3)).f6rOkeW.f6rOkeW((ufeb9o) list.get(i3 - i));
        }
        return UgSSdblux();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    public void f6rOkeW(zMKNSE0bB zmknse0bb, float f, RectF rectF, GLRender_qv0 qv0Var, Path path) {
        int i;
        boolean Ads_z;
        float f2;
        GLRender_qv0 qv0Var2;
        boolean z2;
        GLRender_qv0 qv0Var3 = qv0Var;
        Matrix[] matrixArr = (Matrix[]) this.ETXmI;
        float[] fArr = (float[]) this.rj2oTU;
        VuPSoDTsD[] vuPSoDTsDArr = (VuPSoDTsD[]) this.AAWjF6fH;
        Matrix[] matrixArr2 = (Matrix[]) this.QVd7WzeM;
        path.rewind();
        Path path2 = (Path) this.LyrUgTu;
        path2.rewind();
        Path path3 = (Path) this.wZgCypW;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i2 = 0;
        while (true) {
            Ads_z = 0;
            if (i2 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.yzolvGg;
            aenmv2 aenmv2Var = i2 != 1 ? i2 != 2 ? i2 != 3 ? (aenmv2) zmknse0bb.UgSSdblux : (aenmv2) zmknse0bb.l844Z : (aenmv2) zmknse0bb.pCMOplmOO : (aenmv2) zmknse0bb.HFMOOd6dn;
            EffectDef_mkhcLAB mkhclab = i2 != 1 ? i2 != 2 ? i2 != 3 ? (EffectDef_mkhcLAB) zmknse0bb.whjgU : (EffectDef_mkhcLAB) zmknse0bb.f6rOkeW : (EffectDef_mkhcLAB) zmknse0bb.ul9uLJUM : (EffectDef_mkhcLAB) zmknse0bb.ezDzCv6;
            VuPSoDTsD vuPSoDTsD = vuPSoDTsDArr[i2];
            mkhclab.getClass();
            Matrix[] matrixArr3 = matrixArr;
            mkhclab.HyZdy(vuPSoDTsD, f, aenmv2Var.f6rOkeW(rectF));
            int i3 = i2 + 1;
            float f3 = (i3 % 4) * 90;
            matrixArr2[i2].reset();
            if (i2 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i2 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i2 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i2].setTranslate(pointF.x, pointF.y);
            matrixArr2[i2].preRotate(f3);
            VuPSoDTsD vuPSoDTsD2 = vuPSoDTsDArr[i2];
            fArr[0] = vuPSoDTsD2.whjgU;
            fArr[1] = vuPSoDTsD2.ezDzCv6;
            matrixArr2[i2].mapPoints(fArr);
            matrixArr3[i2].reset();
            matrixArr3[i2].setTranslate(fArr[0], fArr[1]);
            matrixArr3[i2].preRotate(f3);
            i2 = i3;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        int i4 = 0;
        for (i = 4; i4 < i; i = 4) {
            VuPSoDTsD vuPSoDTsD3 = vuPSoDTsDArr[i4];
            vuPSoDTsD3.getClass();
            fArr[Ads_z] = 0.0f;
            fArr[1] = vuPSoDTsD3.f6rOkeW;
            matrixArr2[i4].mapPoints(fArr);
            if (i4 == 0) {
                path.moveTo(fArr[Ads_z], fArr[1]);
            } else {
                path.lineTo(fArr[Ads_z], fArr[1]);
            }
            vuPSoDTsDArr[i4].whjgU(matrixArr2[i4], path);
            if (qv0Var3 != null) {
                VuPSoDTsD vuPSoDTsD4 = vuPSoDTsDArr[i4];
                Matrix matrix = matrixArr2[i4];
                Graphics_AW12RYq0k aW12RYq0k = (Graphics_AW12RYq0k) qv0Var3.ADIKda;
                BitSet bitSet = aW12RYq0k.ul9uLJUM;
                vuPSoDTsD4.getClass();
                f2 = 0.0f;
                bitSet.set(i4, Ads_z);
                Graphics_lYw1D[] lyw1dArr = aW12RYq0k.whjgU;
                vuPSoDTsD4.f6rOkeW(vuPSoDTsD4.l844Z);
                lyw1dArr[i4] = new Graphics_VYzosW4(new ArrayList(vuPSoDTsD4.HFMOOd6dn), new Matrix(matrix));
            } else {
                f2 = 0.0f;
            }
            Path path4 = (Path) this.K9OlLG;
            VuPSoDTsD vuPSoDTsD5 = (VuPSoDTsD) this.qLct9R1Ik;
            int i5 = i4 + 1;
            int i6 = i5 % 4;
            VuPSoDTsD vuPSoDTsD6 = vuPSoDTsDArr[i4];
            fArr[0] = vuPSoDTsD6.whjgU;
            fArr[1] = vuPSoDTsD6.ezDzCv6;
            matrixArr2[i4].mapPoints(fArr);
            float[] fArr2 = (float[]) this.rGxYDgGQl;
            VuPSoDTsD vuPSoDTsD7 = vuPSoDTsDArr[i6];
            vuPSoDTsD7.getClass();
            fArr2[0] = f2;
            fArr2[1] = vuPSoDTsD7.f6rOkeW;
            matrixArr2[i6].mapPoints(fArr2);
            VuPSoDTsD[] vuPSoDTsDArr2 = vuPSoDTsDArr;
            Matrix[] matrixArr5 = matrixArr2;
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, f2);
            VuPSoDTsD vuPSoDTsD8 = vuPSoDTsDArr2[i4];
            fArr[0] = vuPSoDTsD8.whjgU;
            fArr[1] = vuPSoDTsD8.ezDzCv6;
            matrixArr5[i4].mapPoints(fArr);
            if (i4 == 1 || i4 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            vuPSoDTsD5.ul9uLJUM(TimelineKeyframeEngine.ezDzCv6, 270.0f, TimelineKeyframeEngine.ezDzCv6);
            (i4 != 1 ? i4 != 2 ? i4 != 3 ? (Graphics_yhKfRoIU) zmknse0bb.AAWjF6fH : (Graphics_yhKfRoIU) zmknse0bb.ADIKda : (Graphics_yhKfRoIU) zmknse0bb.ETXmI : (Graphics_yhKfRoIU) zmknse0bb.QVd7WzeM).getClass();
            vuPSoDTsD5.ezDzCv6(max, TimelineKeyframeEngine.ezDzCv6);
            path4.reset();
            vuPSoDTsD5.whjgU(matrixArr4[i4], path4);
            if (this.ADIKda && (whjgU(path4, i4) || whjgU(path4, i6))) {
                path4.UI_op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = vuPSoDTsD5.f6rOkeW;
                matrixArr4[i4].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                vuPSoDTsD5.whjgU(matrixArr4[i4], path2);
            } else {
                vuPSoDTsD5.whjgU(matrixArr4[i4], path);
            }
            if (qv0Var != null) {
                Matrix matrix2 = matrixArr4[i4];
                qv0Var2 = qv0Var;
                Graphics_AW12RYq0k aW12RYq0k2 = (Graphics_AW12RYq0k) qv0Var2.ADIKda;
                z2 = false;
                aW12RYq0k2.ul9uLJUM.set(i4 + 4, false);
                Graphics_lYw1D[] lyw1dArr2 = aW12RYq0k2.ezDzCv6;
                vuPSoDTsD5.f6rOkeW(vuPSoDTsD5.l844Z);
                lyw1dArr2[i4] = new Graphics_VYzosW4(new ArrayList(vuPSoDTsD5.HFMOOd6dn), new Matrix(matrix2));
            } else {
                qv0Var2 = qv0Var;
                z2 = false;
            }
            Ads_z = z2;
            qv0Var3 = qv0Var2;
            i4 = i5;
            vuPSoDTsDArr = vuPSoDTsDArr2;
            matrixArr2 = matrixArr5;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.UI_op(path2, Path.Op.UNION);
    }

    public void l844Z() {
        PoseTrack_ATPsxy9L.QsFrG(!this.ADIKda);
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) this.ETXmI;
            if (i >= arrayList.size()) {
                this.ADIKda = true;
                return;
            }
            tx1 tx1Var = (tx1) arrayList.get(i);
            LyrUgTu(tx1Var);
            ((HashSet) this.VqSO4Lt).add(tx1Var);
            i++;
        }
    }

    public g8 pCMOplmOO(int i, List list, w62 w62Var) {
        ArrayList arrayList = (ArrayList) this.ETXmI;
        if (!list.isEmpty()) {
            this.rGxYDgGQl = w62Var;
            for (int i2 = i; i2 < list.size() + i; i2++) {
                tx1 tx1Var = (tx1) list.get(i2 - i);
                if (i2 > 0) {
                    tx1 tx1Var2 = (tx1) arrayList.get(i2 - 1);
                    tx1Var.ul9uLJUM = tx1Var2.f6rOkeW.wZgCypW.whjgU.f6rOkeW() + tx1Var2.ul9uLJUM;
                    tx1Var.l844Z = false;
                    tx1Var.ezDzCv6.clear();
                } else {
                    tx1Var.ul9uLJUM = 0;
                    tx1Var.l844Z = false;
                    tx1Var.ezDzCv6.clear();
                }
                int f6rOkeW = tx1Var.f6rOkeW.wZgCypW.whjgU.f6rOkeW();
                for (int i3 = i2; i3 < arrayList.size(); i3++) {
                    ((tx1) arrayList.get(i3)).ul9uLJUM += f6rOkeW;
                }
                arrayList.add(i2, tx1Var);
                ((HashMap) this.LyrUgTu).put(tx1Var.whjgU, tx1Var);
                if (this.ADIKda) {
                    LyrUgTu(tx1Var);
                    if (((IdentityHashMap) this.yzolvGg).isEmpty()) {
                        ((HashSet) this.VqSO4Lt).add(tx1Var);
                    } else {
                        sx1 sx1Var = (sx1) ((HashMap) this.K9OlLG).get(tx1Var);
                        if (sx1Var != null) {
                            sx1Var.f6rOkeW.K9OlLG(sx1Var.whjgU);
                        }
                    }
                }
            }
        }
        return UgSSdblux();
    }

    @Override // defpackage.r40
    public zm0 ul9uLJUM() {
        return (zm0) this.LyrUgTu;
    }

    public void wZgCypW(tx1 tx1Var) {
        if (tx1Var.l844Z && tx1Var.ezDzCv6.isEmpty()) {
            sx1 sx1Var = (sx1) ((HashMap) this.K9OlLG).remove(tx1Var);
            sx1Var.getClass();
            e52 e52Var = sx1Var.f6rOkeW;
            e52Var.VqSO4Lt(sx1Var.whjgU);
            qx1 qx1Var = sx1Var.ezDzCv6;
            e52Var.ETXmI(qx1Var);
            e52Var.yzolvGg(qx1Var);
            ((HashSet) this.VqSO4Lt).remove(tx1Var);
        }
    }

    public boolean whjgU(Path path, int i) {
        Path path2 = (Path) this.VqSO4Lt;
        path2.reset();
        ((VuPSoDTsD[]) this.AAWjF6fH)[i].whjgU(((Matrix[]) this.QVd7WzeM)[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.UI_op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public void yzolvGg(int i, int i2) {
        ArrayList arrayList = (ArrayList) this.ETXmI;
        while (true) {
            i2--;
            if (i2 < i) {
                return;
            }
            tx1 tx1Var = (tx1) arrayList.remove(i2);
            ((HashMap) this.LyrUgTu).remove(tx1Var.whjgU);
            int i3 = -tx1Var.f6rOkeW.wZgCypW.whjgU.f6rOkeW();
            for (int i4 = i2; i4 < arrayList.size(); i4++) {
                ((tx1) arrayList.get(i4)).ul9uLJUM += i3;
            }
            tx1Var.l844Z = true;
            if (this.ADIKda) {
                wZgCypW(tx1Var);
            }
        }
    }

    public Ads_WhJm0pmzs(MediaCodec_yw1 yw1Var, MLInfer_a02 a02Var, rm0 rm0Var, s02 s02Var, O2Vci o2Vci) {
        this.AAWjF6fH = s02Var;
        this.QVd7WzeM = o2Vci;
        this.wZgCypW = yw1Var;
        this.rGxYDgGQl = new w62();
        this.yzolvGg = new IdentityHashMap();
        this.LyrUgTu = new HashMap();
        this.ETXmI = new ArrayList();
        this.qLct9R1Ik = a02Var;
        this.rj2oTU = rm0Var;
        this.K9OlLG = new HashMap();
        this.VqSO4Lt = new HashSet();
    }

    public Ads_WhJm0pmzs(Context context, r80 r80Var, mn0 mn0Var, vQk05GH vqk05gh, zm0 zm0Var, pq pqVar, UI_zs zsVar, ah ahVar, boolean Ads_z, Graphics_he0 he0Var, ba0 ba0Var, da0 da0Var) {
        this.AAWjF6fH = context;
        this.QVd7WzeM = r80Var;
        this.ETXmI = mn0Var;
        this.yzolvGg = vqk05gh;
        this.LyrUgTu = zm0Var;
        this.wZgCypW = pqVar;
        this.K9OlLG = zsVar;
        this.VqSO4Lt = ahVar;
        this.ADIKda = Ads_z;
        this.qLct9R1Ik = he0Var;
        this.rj2oTU = ba0Var;
        this.rGxYDgGQl = da0Var;
    }
}
