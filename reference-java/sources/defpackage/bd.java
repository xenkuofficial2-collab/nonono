package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class bd {
    public final Object ezDzCv6;
    public final LinkedList f6rOkeW = new LinkedList();
    public final LinkedHashMap whjgU;

    public bd(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.whjgU = linkedHashMap;
        this.ezDzCv6 = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final zc ul9uLJUM() {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        return new zc(SystemClock.elapsedRealtime(), null, null);
    }

    public final void ezDzCv6(String str, String str2) {
        MLInfer_uJAF4F f6rOkeW;
        if (TextUtils.isEmpty(str2) || (f6rOkeW = h32.YjE2wtb2.pCMOplmOO.f6rOkeW()) == null) {
            return;
        }
        synchronized (this.ezDzCv6) {
            vc vcVar = (vc) ((HashMap) f6rOkeW.ETXmI).get(str);
            if (vcVar == null) {
                vcVar = vc.whjgU;
            }
            LinkedHashMap linkedHashMap = this.whjgU;
            linkedHashMap.put(str, vcVar.f6rOkeW((String) linkedHashMap.get(str), str2));
        }
    }

    public final void f6rOkeW(zc zcVar, long j, String... strArr) {
        synchronized (this.ezDzCv6) {
            this.f6rOkeW.add(new zc(j, strArr[0], zcVar));
        }
    }

    public final ad whjgU() {
        ad adVar;
        boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap hashMap = new HashMap();
        synchronized (this.ezDzCv6) {
            try {
                LinkedList<zc> linkedList = this.f6rOkeW;
                for (zc zcVar : linkedList) {
                    long j = zcVar.f6rOkeW;
                    String str = zcVar.whjgU;
                    zc zcVar2 = zcVar.ezDzCv6;
                    if (zcVar2 != null && j > 0) {
                        long j2 = j - zcVar2.f6rOkeW;
                        sb.append(str);
                        sb.append('.');
                        sb.append(j2);
                        sb.append(',');
                        if (booleanValue) {
                            boolean containsKey = hashMap.containsKey(Long.valueOf(zcVar2.f6rOkeW));
                            long j3 = zcVar2.f6rOkeW;
                            if (containsKey) {
                                StringBuilder sb2 = (StringBuilder) hashMap.get(Long.valueOf(j3));
                                sb2.append('+');
                                sb2.append(str);
                            } else {
                                hashMap.put(Long.valueOf(j3), new StringBuilder(str));
                            }
                        }
                    }
                }
                linkedList.clear();
                String str2 = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (booleanValue) {
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append('.');
                        long longValue = ((Long) entry.getKey()).longValue();
                        h32 h32Var = h32.YjE2wtb2;
                        h32Var.QVd7WzeM.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        h32Var.QVd7WzeM.getClass();
                        sb3.append((longValue - SystemClock.elapsedRealtime()) + currentTimeMillis);
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    str2 = sb3.toString();
                }
                adVar = new ad(sb.toString(), str2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return adVar;
    }
}
