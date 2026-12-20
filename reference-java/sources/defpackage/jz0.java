package defpackage;

import android.content.Context;
import android.os.Build;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes2.dex */
public final class jz0 implements lu0 {
    public final String ezDzCv6;
    public final Context f6rOkeW;
    public final long l844Z;
    public final long ul9uLJUM;
    public final UI_t01 whjgU;

    public jz0(Context context, zv0 zv0Var, UI_t01 t01Var) {
        this.f6rOkeW = context;
        this.ezDzCv6 = zv0Var.EdgpIq();
        this.ul9uLJUM = zv0Var.QsFrG();
        this.l844Z = zv0Var.CaRhJh1();
        this.whjgU = t01Var;
    }

    @Override // defpackage.lu0
    public final HashMap ETXmI() {
        HashMap ezDzCv6 = this.whjgU.ezDzCv6();
        f6rOkeW(ezDzCv6);
        return ezDzCv6;
    }

    @Override // defpackage.lu0
    public final HashMap UgSSdblux() {
        HashMap whjgU = this.whjgU.whjgU(this.f6rOkeW, null);
        f6rOkeW(whjgU);
        return whjgU;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(HashMap hashMap) {
        String str;
        String str2;
        Long l;
        h2YQEP h2yqep;
        String str3;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hashMap.put("v", this.ezDzCv6);
        hashMap.put("t", new Throwable());
        long j = -1;
        try {
            h2yqep = (h2YQEP) hashMap.get("gs");
        } catch (ClassCastException | ExecutionException | TimeoutException unused) {
        } catch (InterruptedException unused2) {
            str = "E";
            str2 = null;
            l = null;
        }
        if (h2yqep != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                if (h2yqep.isDone()) {
                }
            }
            g4 g4Var = (g4) h2yqep.get(this.ul9uLJUM, timeUnit);
            if (g4Var != null) {
                if (g4Var.hRCPsn()) {
                    h5 ZcicS = g4Var.ZcicS();
                    if (ZcicS.wDcZsq()) {
                        pm1 JDp16 = ZcicS.JDp16();
                        Charset charset = StandardCharsets.ISO_8859_1;
                        JDp16.getClass();
                        str3 = JDp16.yzolvGg() == 0 ? "" : JDp16.rj2oTU();
                    } else {
                        str3 = null;
                    }
                    try {
                        l = ZcicS.nccOKIk2y() ? Long.valueOf(ZcicS.efpUr()) : null;
                        try {
                            str2 = ZcicS.wG8XtF() ? ZcicS.YjE2wtb2() : null;
                            r4 = str3;
                        } catch (ClassCastException | ExecutionException | TimeoutException unused3) {
                            str2 = null;
                            r4 = str3;
                            str = "E";
                            if (str.equals("E")) {
                            }
                            hashMap.put("int", str);
                            if (r4 != null) {
                            }
                            if (l != null) {
                            }
                            if (str2 != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        } catch (InterruptedException unused4) {
                            str2 = null;
                            r4 = str3;
                            str = "E";
                            Thread.currentThread().interrupt();
                            if (str.equals("E")) {
                            }
                            hashMap.put("int", str);
                            if (r4 != null) {
                            }
                            if (l != null) {
                            }
                            if (str2 != null) {
                            }
                            hashMap.put("UI_gv", Long.valueOf(j));
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused5) {
                        str2 = null;
                        l = null;
                    } catch (InterruptedException unused6) {
                        str2 = null;
                        l = null;
                    }
                } else {
                    str2 = null;
                    l = null;
                }
                try {
                    str = g4Var.Kw4VCW3().length() > 1 ? g4Var.Kw4VCW3() : "E";
                    try {
                        if (g4Var.NrZbcH()) {
                            j = g4Var.DVehOvVpO();
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused7) {
                    } catch (InterruptedException unused8) {
                        Thread.currentThread().interrupt();
                    }
                } catch (ClassCastException | ExecutionException | TimeoutException unused9) {
                    str = "E";
                    if (str.equals("E")) {
                    }
                    hashMap.put("int", str);
                    if (r4 != null) {
                    }
                    if (l != null) {
                    }
                    if (str2 != null) {
                    }
                    hashMap.put("UI_gv", Long.valueOf(j));
                } catch (InterruptedException unused10) {
                    str = "E";
                    Thread.currentThread().interrupt();
                    if (str.equals("E")) {
                    }
                    hashMap.put("int", str);
                    if (r4 != null) {
                    }
                    if (l != null) {
                    }
                    if (str2 != null) {
                    }
                    hashMap.put("UI_gv", Long.valueOf(j));
                }
                if (str.equals("E")) {
                    try {
                        h2YQEP h2yqep2 = (h2YQEP) hashMap.get("ai");
                        if (h2yqep2 != null) {
                            String str4 = (String) h2yqep2.get(this.l844Z, timeUnit);
                            if (!PoseTrack_m6rBuRHqC.Nz1TwXGk(str4)) {
                                str = str4;
                            }
                        }
                    } catch (ClassCastException | ExecutionException | TimeoutException unused11) {
                    } catch (InterruptedException unused12) {
                        Thread.currentThread().interrupt();
                    }
                }
                hashMap.put("int", str);
                if (r4 != null) {
                    hashMap.put("att", r4);
                }
                if (l != null) {
                    hashMap.put("attts", l);
                }
                if (str2 != null) {
                    hashMap.put("attkid", str2);
                }
                hashMap.put("UI_gv", Long.valueOf(j));
            }
        }
        str = "E";
        str2 = null;
        l = null;
        if (str.equals("E")) {
        }
        hashMap.put("int", str);
        if (r4 != null) {
        }
        if (l != null) {
        }
        if (str2 != null) {
        }
        hashMap.put("UI_gv", Long.valueOf(j));
    }

    @Override // defpackage.lu0
    public final HashMap ul9uLJUM() {
        HashMap f6rOkeW = this.whjgU.f6rOkeW();
        f6rOkeW(f6rOkeW);
        return f6rOkeW;
    }

    @Override // defpackage.lu0
    public final HashMap whjgU() {
        HashMap hashMap = new HashMap();
        hashMap.put("t", new Throwable());
        return hashMap;
    }
}
