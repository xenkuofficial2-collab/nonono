package defpackage;

import android.content.SharedPreferences;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ew implements bw {
    public final /* synthetic */ int f6rOkeW;
    public final ms1 whjgU;

    public /* synthetic */ ew(ms1 ms1Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = ms1Var;
    }

    @Override // defpackage.bw
    public final void f6rOkeW(HashMap hashMap) {
        int intValue;
        int intValue2;
        switch (this.f6rOkeW) {
            case 0:
                boolean parseBoolean = Boolean.parseBoolean((String) hashMap.get("content_url_opted_out"));
                ms1 ms1Var = this.whjgU;
                ms1Var.ADIKda();
                synchronized (ms1Var.f6rOkeW) {
                    try {
                        if (ms1Var.O6GpiiET == parseBoolean) {
                            return;
                        }
                        ms1Var.O6GpiiET = parseBoolean;
                        SharedPreferences.Editor editor = ms1Var.HFMOOd6dn;
                        if (editor != null) {
                            editor.putBoolean("content_url_opted_out", parseBoolean);
                            ms1Var.HFMOOd6dn.apply();
                        }
                        ms1Var.AAWjF6fH();
                        return;
                    } finally {
                    }
                }
            case 1:
                boolean parseBoolean2 = Boolean.parseBoolean((String) hashMap.get("content_vertical_opted_out"));
                ms1 ms1Var2 = this.whjgU;
                ms1Var2.ADIKda();
                synchronized (ms1Var2.f6rOkeW) {
                    try {
                        if (ms1Var2.v1apS == parseBoolean2) {
                            return;
                        }
                        ms1Var2.v1apS = parseBoolean2;
                        SharedPreferences.Editor editor2 = ms1Var2.HFMOOd6dn;
                        if (editor2 != null) {
                            editor2.putBoolean("content_vertical_opted_out", parseBoolean2);
                            ms1Var2.HFMOOd6dn.apply();
                        }
                        ms1Var2.AAWjF6fH();
                        return;
                    } finally {
                    }
                }
            case 2:
                String str = (String) hashMap.get("default_queue_capacity");
                if (str == null || (intValue = Float.valueOf(str).intValue()) <= 0) {
                    return;
                }
                ms1 ms1Var3 = this.whjgU;
                ms1Var3.ADIKda();
                synchronized (ms1Var3.f6rOkeW) {
                    try {
                        if (ms1Var3.lfEweIeJ == intValue) {
                            return;
                        }
                        ms1Var3.lfEweIeJ = intValue;
                        SharedPreferences.Editor editor3 = ms1Var3.HFMOOd6dn;
                        if (editor3 != null) {
                            editor3.putInt("default_queue_capacity", intValue);
                            ms1Var3.HFMOOd6dn.apply();
                        }
                        ms1Var3.AAWjF6fH();
                        return;
                    } finally {
                    }
                }
            default:
                String str2 = (String) hashMap.get("total_inflight_ad_limit");
                if (str2 == null || (intValue2 = Float.valueOf(str2).intValue()) <= 0) {
                    return;
                }
                ms1 ms1Var4 = this.whjgU;
                ms1Var4.ADIKda();
                synchronized (ms1Var4.f6rOkeW) {
                    try {
                        if (ms1Var4.rDKpR1 == intValue2) {
                            return;
                        }
                        ms1Var4.rDKpR1 = intValue2;
                        SharedPreferences.Editor editor4 = ms1Var4.HFMOOd6dn;
                        if (editor4 != null) {
                            editor4.putInt("total_inflight_ad_limit", intValue2);
                            ms1Var4.HFMOOd6dn.apply();
                        }
                        ms1Var4.AAWjF6fH();
                        return;
                    } finally {
                    }
                }
        }
    }
}
