package defpackage;

import java.Ads_io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class AsrAa extends UI_wm1 {
    public long AAWjF6fH;
    public long[] ETXmI;
    public long[] QVd7WzeM;

    public static HashMap A18VK(xi0 xi0Var) {
        int pCMOplmOO = xi0Var.pCMOplmOO();
        HashMap hashMap = new HashMap(pCMOplmOO);
        for (int i = 0; i < pCMOplmOO; i++) {
            String zPZt4ZDH = zPZt4ZDH(xi0Var);
            Serializable E9Jdjt = E9Jdjt(xi0Var.BeCsUfuE(), xi0Var);
            if (E9Jdjt != null) {
                hashMap.put(zPZt4ZDH, E9Jdjt);
            }
        }
        return hashMap;
    }

    public static Serializable E9Jdjt(int i, xi0 xi0Var) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(xi0Var.ul9uLJUM()));
        }
        if (i == 1) {
            return Boolean.valueOf(xi0Var.BeCsUfuE() == 1);
        }
        if (i == 2) {
            return zPZt4ZDH(xi0Var);
        }
        if (i != 3) {
            if (i == 8) {
                return A18VK(xi0Var);
            }
            if (i != 10) {
                if (i != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(xi0Var.ul9uLJUM()));
                xi0Var.lfEweIeJ(2);
                return date;
            }
            int pCMOplmOO = xi0Var.pCMOplmOO();
            ArrayList arrayList = new ArrayList(pCMOplmOO);
            for (int i2 = 0; i2 < pCMOplmOO; i2++) {
                Serializable E9Jdjt = E9Jdjt(xi0Var.BeCsUfuE(), xi0Var);
                if (E9Jdjt != null) {
                    arrayList.add(E9Jdjt);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String zPZt4ZDH = zPZt4ZDH(xi0Var);
            int BeCsUfuE = xi0Var.BeCsUfuE();
            if (BeCsUfuE == 9) {
                return hashMap;
            }
            Serializable E9Jdjt2 = E9Jdjt(BeCsUfuE, xi0Var);
            if (E9Jdjt2 != null) {
                hashMap.put(zPZt4ZDH, E9Jdjt2);
            }
        }
    }

    public static String zPZt4ZDH(xi0 xi0Var) {
        int jFnKp = xi0Var.jFnKp();
        int i = xi0Var.whjgU;
        xi0Var.lfEweIeJ(jFnKp);
        return new String(xi0Var.f6rOkeW, i, jFnKp);
    }
}
