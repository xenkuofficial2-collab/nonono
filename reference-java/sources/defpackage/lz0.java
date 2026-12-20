package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.Ads_io.File;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class lz0 {
    public final SharedPreferences ezDzCv6;
    public final File f6rOkeW;
    public final f11 l844Z;
    public final jr1 ul9uLJUM;
    public final File whjgU;

    public lz0(Context context, SharedPreferences sharedPreferences, jr1 jr1Var, f11 f11Var) {
        this.ezDzCv6 = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.f6rOkeW = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        if (dir2.exists() && !dir2.isDirectory()) {
            dir2.delete();
        }
        if (!dir2.exists()) {
            dir2.mkdirs();
        }
        this.whjgU = dir2;
        this.ul9uLJUM = jr1Var;
        this.l844Z = f11Var;
    }

    public final File ezDzCv6() {
        File file = new File(this.f6rOkeW, Integer.toString(((c8) this.ul9uLJUM.ul9uLJUM()).ADIKda));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    public final void f6rOkeW(hx0 hx0Var, byte[] bArr, byte[] bArr2) {
        String nccOKIk2y = hx0Var.nccOKIk2y().nccOKIk2y();
        boolean isEmpty = TextUtils.isEmpty(nccOKIk2y);
        f11 f11Var = this.l844Z;
        if (!isEmpty && bArr2.length != 0) {
            File file = this.whjgU;
            Graphics_ucfY3hUbt.HyZdy(file);
            file.mkdirs();
            File IexGxNR = Graphics_ucfY3hUbt.IexGxNR(file, nccOKIk2y);
            IexGxNR.getClass();
            IexGxNR.mkdirs();
            File wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam.jar", file);
            wDcZsq.getClass();
            if (bArr == null || bArr.length <= 0 || Graphics_ucfY3hUbt.j8bBm6Bc(wDcZsq, bArr)) {
                File wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcbc", file);
                wDcZsq2.getClass();
                if (Graphics_ucfY3hUbt.j8bBm6Bc(wDcZsq2, bArr2)) {
                    String nccOKIk2y2 = hx0Var.nccOKIk2y().nccOKIk2y();
                    if (!TextUtils.isEmpty(nccOKIk2y2)) {
                        File wDcZsq3 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam.jar", file);
                        wDcZsq3.getClass();
                        File wDcZsq4 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcbc", file);
                        wDcZsq4.getClass();
                        File wDcZsq5 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam.jar", ezDzCv6());
                        wDcZsq5.getClass();
                        File wDcZsq6 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcbc", ezDzCv6());
                        wDcZsq6.getClass();
                        if (wDcZsq3.exists() && !wDcZsq3.renameTo(wDcZsq5)) {
                            f11Var.whjgU(15318);
                        } else if (wDcZsq4.exists() && wDcZsq4.renameTo(wDcZsq6)) {
                            hx0 whjgU = whjgU(1);
                            SharedPreferences.Editor edit = this.ezDzCv6.edit();
                            if (whjgU != null && !hx0Var.nccOKIk2y().nccOKIk2y().equals(whjgU.nccOKIk2y().nccOKIk2y())) {
                                edit.putString(ul9uLJUM(), EffectDef_uz.AAWjF6fH(whjgU.whjgU()));
                            }
                            edit.putString(l844Z(), EffectDef_uz.AAWjF6fH(hx0Var.whjgU()));
                            if (!edit.commit()) {
                                f11Var.whjgU(15320);
                            }
                        } else {
                            f11Var.whjgU(15319);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hx0 whjgU2 = whjgU(1);
                    if (whjgU2 != null) {
                        hashSet.add(whjgU2.nccOKIk2y().nccOKIk2y());
                    }
                    hx0 whjgU3 = whjgU(2);
                    if (whjgU3 != null) {
                        hashSet.add(whjgU3.nccOKIk2y().nccOKIk2y());
                    }
                    File[] listFiles = ezDzCv6().listFiles();
                    if (listFiles != null) {
                        for (File file2 : listFiles) {
                            String name = file2.getName();
                            if (!hashSet.contains(name)) {
                                File IexGxNR2 = Graphics_ucfY3hUbt.IexGxNR(ezDzCv6(), name);
                                IexGxNR2.getClass();
                                Graphics_ucfY3hUbt.HyZdy(IexGxNR2);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
        f11Var.whjgU(15316);
    }

    public final String l844Z() {
        int i = ((c8) this.ul9uLJUM.ul9uLJUM()).ADIKda;
        return H6OWkXZ5h.wZgCypW("LATMTD", i, new StringBuilder(String.valueOf(i).length() + 6));
    }

    public final String ul9uLJUM() {
        int i = ((c8) this.ul9uLJUM.ul9uLJUM()).ADIKda;
        return H6OWkXZ5h.wZgCypW("FBAMTD", i, new StringBuilder(String.valueOf(i).length() + 6));
    }

    public final hx0 whjgU(int i) {
        SharedPreferences sharedPreferences = this.ezDzCv6;
        String string = i == 1 ? sharedPreferences.getString(l844Z(), null) : sharedPreferences.getString(ul9uLJUM(), null);
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] udFZ2CUi = EffectDef_uz.udFZ2CUi(string);
                hx0 wDcZsq = hx0.wDcZsq(pm1.efpUr(udFZ2CUi, 0, udFZ2CUi.length));
                String nccOKIk2y = wDcZsq.nccOKIk2y().nccOKIk2y();
                File wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam.jar", ezDzCv6());
                if (wDcZsq2 == null) {
                    throw null;
                }
                if (!wDcZsq2.exists() && (wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam", ezDzCv6())) == null) {
                    throw null;
                }
                File wDcZsq3 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcbc", ezDzCv6());
                if (wDcZsq3 == null) {
                    throw null;
                }
                if (wDcZsq2.exists() && wDcZsq3.exists()) {
                    return wDcZsq;
                }
            } catch (pn1 unused) {
                this.l844Z.whjgU(15317);
                return null;
            }
        }
        return null;
    }
}
