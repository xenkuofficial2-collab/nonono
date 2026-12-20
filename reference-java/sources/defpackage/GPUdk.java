package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Comparator;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class GPUdk extends Yg7sa7J implements Comparable {
    public final boolean JDp16;
    public final MLInfer_Ov0u16d9 K9OlLG;
    public final int LjzdkTaiR;
    public final boolean LyrUgTu;
    public final int O6GpiiET;
    public final boolean VqSO4Lt;
    public final int YjE2wtb2;
    public final int efpUr;
    public final int kYyJL6z;
    public final int nccOKIk2y;
    public final int qLct9R1Ik;
    public final boolean rDKpR1;
    public final int rGxYDgGQl;
    public final int rj2oTU;
    public final boolean u7AVZt5;
    public final boolean v1apS;
    public final boolean wDcZsq;
    public final int wG8XtF;
    public final String wZgCypW;
    public final int yzolvGg;

    public GPUdk(int i, b9 b9Var, int i2, MLInfer_Ov0u16d9 ov0u16d9, int i3, boolean Ads_z, gZoDuG gzodug) {
        super(i, b9Var, i2);
        int i4;
        int i5;
        int hashCode;
        int i6;
        boolean z2;
        this.K9OlLG = ov0u16d9;
        boolean z3 = ov0u16d9.nccOKIk2y;
        h41 h41Var = ov0u16d9.K9OlLG;
        h41 h41Var2 = ov0u16d9.ETXmI;
        int i7 = 1;
        int Ads_i8 = true != z3 ? 16 : 24;
        this.wZgCypW = nMQlWfB.HFMOOd6dn(this.ETXmI.ul9uLJUM);
        this.VqSO4Lt = MediaCodec_z42.BeCsUfuE(i3, false);
        int UI_i9 = 0;
        while (true) {
            i4 = Integer.MAX_VALUE;
            if (UI_i9 >= h41Var2.size()) {
                i5 = 0;
                UI_i9 = Integer.MAX_VALUE;
                break;
            } else {
                i5 = nMQlWfB.pCMOplmOO(this.ETXmI, (String) h41Var2.get(UI_i9), false);
                if (i5 > 0) {
                    break;
                } else {
                    UI_i9++;
                }
            }
        }
        this.rj2oTU = UI_i9;
        this.qLct9R1Ik = i5;
        int i10 = this.ETXmI.UgSSdblux;
        this.rGxYDgGQl = (i10 == 0 || i10 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        this.O6GpiiET = nMQlWfB.ADIKda(this.ETXmI, ov0u16d9.yzolvGg);
        i42 i42Var = this.ETXmI;
        int i11 = i42Var.UgSSdblux;
        this.v1apS = i11 == 0 || (i11 & 1) != 0;
        this.u7AVZt5 = 1 == (i42Var.l844Z & 1);
        String str = i42Var.wZgCypW;
        this.rDKpR1 = str != null && ((hashCode = str.hashCode()) == -2123537834 ? str.equals("audio/eac3-joc") : !(hashCode == 187078297 ? !str.equals("audio/ac4") : !(hashCode == 1504698186 && str.equals("audio/iamf"))));
        int i12 = i42Var.j8bBm6Bc;
        this.nccOKIk2y = i12;
        this.efpUr = i42Var.IexGxNR;
        int i13 = i42Var.AAWjF6fH;
        this.wG8XtF = i13;
        this.LyrUgTu = (i13 == -1 || i13 <= ov0u16d9.wZgCypW) && (i12 == -1 || i12 <= ov0u16d9.LyrUgTu) && gzodug.wZgCypW(i42Var);
        String str2 = to0.f6rOkeW;
        String[] split = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        for (int i14 = 0; i14 < split.length; i14++) {
            split[i14] = to0.VqSO4Lt(split[i14]);
        }
        int i15 = 0;
        while (true) {
            if (i15 >= split.length) {
                i6 = 0;
                i15 = Integer.MAX_VALUE;
                break;
            } else {
                i6 = nMQlWfB.pCMOplmOO(this.ETXmI, split[i15], false);
                if (i6 > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.LjzdkTaiR = i15;
        this.kYyJL6z = i6;
        int i16 = 0;
        while (true) {
            if (i16 >= h41Var.size()) {
                break;
            }
            String str3 = this.ETXmI.wZgCypW;
            if (str3 != null && str3.equals(h41Var.get(i16))) {
                i4 = i16;
                break;
            }
            i16++;
        }
        this.YjE2wtb2 = i4;
        this.wDcZsq = (i3 & 384) == 128;
        this.JDp16 = (i3 & 64) == 64;
        MLInfer_Ov0u16d9 ov0u16d92 = this.K9OlLG;
        if (MediaCodec_z42.BeCsUfuE(i3, ov0u16d92.wG8XtF) && ((z2 = this.LyrUgTu) || ov0u16d92.u7AVZt5)) {
            ov0u16d92.VqSO4Lt.getClass();
            if (MediaCodec_z42.BeCsUfuE(i3, false) && z2 && this.ETXmI.AAWjF6fH != -1 && ((ov0u16d92.YjE2wtb2 || !Ads_z) && (Ads_i8 & i3) != 0)) {
                i7 = 2;
            }
        } else {
            i7 = 0;
        }
        this.yzolvGg = i7;
    }

    @Override // java.lang.Comparable
    /* renamed from: ezDzCv6, reason: merged with bridge method [inline-methods] */
    public final int compareTo(GPUdk gPUdk) {
        boolean Ads_z = this.VqSO4Lt;
        boolean z2 = this.LyrUgTu;
        Comparator t51Var = (z2 && Ads_z) ? nMQlWfB.QVd7WzeM : new DataModel_t51();
        y31 ul9uLJUM = y31.f6rOkeW.ul9uLJUM(Ads_z, gPUdk.VqSO4Lt);
        Integer valueOf = Integer.valueOf(this.rj2oTU);
        Integer valueOf2 = Integer.valueOf(gPUdk.rj2oTU);
        DataModel_k51 k51Var = DataModel_k51.QVd7WzeM;
        y31 f6rOkeW = ul9uLJUM.f6rOkeW(valueOf, valueOf2, k51Var).whjgU(this.qLct9R1Ik, gPUdk.qLct9R1Ik).whjgU(this.rGxYDgGQl, gPUdk.rGxYDgGQl).f6rOkeW(Integer.valueOf(this.O6GpiiET), Integer.valueOf(gPUdk.O6GpiiET), k51Var).ul9uLJUM(this.u7AVZt5, gPUdk.u7AVZt5).ul9uLJUM(this.v1apS, gPUdk.v1apS).f6rOkeW(Integer.valueOf(this.LjzdkTaiR), Integer.valueOf(gPUdk.LjzdkTaiR), k51Var).whjgU(this.kYyJL6z, gPUdk.kYyJL6z).ul9uLJUM(z2, gPUdk.LyrUgTu).f6rOkeW(Integer.valueOf(this.YjE2wtb2), Integer.valueOf(gPUdk.YjE2wtb2), k51Var);
        this.K9OlLG.getClass();
        y31 f6rOkeW2 = f6rOkeW.ul9uLJUM(this.wDcZsq, gPUdk.wDcZsq).ul9uLJUM(this.JDp16, gPUdk.JDp16).ul9uLJUM(this.rDKpR1, gPUdk.rDKpR1).f6rOkeW(Integer.valueOf(this.nccOKIk2y), Integer.valueOf(gPUdk.nccOKIk2y), t51Var).f6rOkeW(Integer.valueOf(this.efpUr), Integer.valueOf(gPUdk.efpUr), t51Var);
        if (Objects.equals(this.wZgCypW, gPUdk.wZgCypW)) {
            f6rOkeW2 = f6rOkeW2.f6rOkeW(Integer.valueOf(this.wG8XtF), Integer.valueOf(gPUdk.wG8XtF), t51Var);
        }
        return f6rOkeW2.l844Z();
    }

    @Override // defpackage.Yg7sa7J
    public final int f6rOkeW() {
        return this.yzolvGg;
    }

    @Override // defpackage.Yg7sa7J
    public final /* bridge */ /* synthetic */ boolean whjgU(Yg7sa7J yg7sa7J) {
        String str;
        int i;
        GPUdk gPUdk = (GPUdk) yg7sa7J;
        this.K9OlLG.getClass();
        i42 i42Var = this.ETXmI;
        int i2 = i42Var.j8bBm6Bc;
        if (i2 == -1) {
            return false;
        }
        i42 i42Var2 = gPUdk.ETXmI;
        return i2 == i42Var2.j8bBm6Bc && (str = i42Var.wZgCypW) != null && TextUtils.equals(str, i42Var2.wZgCypW) && (i = i42Var.IexGxNR) != -1 && i == i42Var2.IexGxNR && this.wDcZsq == gPUdk.wDcZsq && this.JDp16 == gPUdk.JDp16;
    }
}
