package defpackage;

import java.Ads_io.Serializable;
import java.util.AbstractMap;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DataModel_bm1 extends AbstractMap implements Serializable {
    public am1 ADIKda;
    public zl1 LyrUgTu;
    public zl1 yzolvGg;
    public int AAWjF6fH = 0;
    public int QVd7WzeM = 0;
    public final am1 ETXmI = new am1();

    public final void UgSSdblux(am1 am1Var) {
        am1 am1Var2 = am1Var.AAWjF6fH;
        am1 am1Var3 = am1Var.QVd7WzeM;
        am1 am1Var4 = am1Var2.AAWjF6fH;
        am1 am1Var5 = am1Var2.QVd7WzeM;
        am1Var.AAWjF6fH = am1Var5;
        if (am1Var5 != null) {
            am1Var5.ADIKda = am1Var;
        }
        ezDzCv6(am1Var, am1Var2);
        am1Var2.QVd7WzeM = am1Var;
        am1Var.ADIKda = am1Var2;
        int max = Math.max(am1Var3 != null ? am1Var3.K9OlLG : 0, am1Var5 != null ? am1Var5.K9OlLG : 0) + 1;
        am1Var.K9OlLG = max;
        am1Var2.K9OlLG = Math.max(max, am1Var4 != null ? am1Var4.K9OlLG : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.ADIKda = null;
        this.AAWjF6fH = 0;
        this.QVd7WzeM++;
        am1 am1Var = this.ETXmI;
        am1Var.yzolvGg = am1Var;
        am1Var.ETXmI = am1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        am1 am1Var = null;
        if (obj != null) {
            try {
                am1Var = f6rOkeW(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return am1Var != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        zl1 zl1Var = this.yzolvGg;
        if (zl1Var != null) {
            return zl1Var;
        }
        zl1 zl1Var2 = new zl1(this, 0);
        this.yzolvGg = zl1Var2;
        return zl1Var2;
    }

    public final void ezDzCv6(am1 am1Var, am1 am1Var2) {
        am1 am1Var3 = am1Var.ADIKda;
        am1Var.ADIKda = null;
        if (am1Var2 != null) {
            am1Var2.ADIKda = am1Var3;
        }
        if (am1Var3 == null) {
            this.ADIKda = am1Var2;
        } else if (am1Var3.AAWjF6fH == am1Var) {
            am1Var3.AAWjF6fH = am1Var2;
        } else {
            am1Var3.QVd7WzeM = am1Var2;
        }
    }

    public final am1 f6rOkeW(Object obj, boolean Ads_z) {
        int i;
        am1 am1Var;
        am1 am1Var2 = this.ADIKda;
        if (am1Var2 != null) {
            Comparable comparable = (Comparable) obj;
            while (true) {
                i = comparable.compareTo(am1Var2.LyrUgTu);
                if (i == 0) {
                    return am1Var2;
                }
                am1 am1Var3 = i < 0 ? am1Var2.AAWjF6fH : am1Var2.QVd7WzeM;
                if (am1Var3 == null) {
                    break;
                }
                am1Var2 = am1Var3;
            }
        } else {
            i = 0;
        }
        if (!Ads_z) {
            return null;
        }
        am1 am1Var4 = this.ETXmI;
        if (am1Var2 != null) {
            am1 am1Var5 = new am1(am1Var2, obj, am1Var4, am1Var4.yzolvGg);
            if (i < 0) {
                am1Var2.AAWjF6fH = am1Var5;
            } else {
                am1Var2.QVd7WzeM = am1Var5;
            }
            ul9uLJUM(am1Var2, true);
            am1Var = am1Var5;
        } else {
            if (!(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" Net_is not Comparable"));
            }
            am1Var = new am1(null, obj, am1Var4, am1Var4.yzolvGg);
            this.ADIKda = am1Var;
        }
        this.AAWjF6fH++;
        this.QVd7WzeM++;
        return am1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        am1 am1Var;
        if (obj != null) {
            try {
                am1Var = f6rOkeW(obj, false);
            } catch (ClassCastException unused) {
            }
            if (am1Var == null) {
                return am1Var.wZgCypW;
            }
            return null;
        }
        am1Var = null;
        if (am1Var == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        zl1 zl1Var = this.LyrUgTu;
        if (zl1Var != null) {
            return zl1Var;
        }
        zl1 zl1Var2 = new zl1(this, 1);
        this.LyrUgTu = zl1Var2;
        return zl1Var2;
    }

    public final void l844Z(am1 am1Var) {
        am1 am1Var2 = am1Var.AAWjF6fH;
        am1 am1Var3 = am1Var.QVd7WzeM;
        am1 am1Var4 = am1Var3.AAWjF6fH;
        am1 am1Var5 = am1Var3.QVd7WzeM;
        am1Var.QVd7WzeM = am1Var4;
        if (am1Var4 != null) {
            am1Var4.ADIKda = am1Var;
        }
        ezDzCv6(am1Var, am1Var3);
        am1Var3.AAWjF6fH = am1Var;
        am1Var.ADIKda = am1Var3;
        int max = Math.max(am1Var2 != null ? am1Var2.K9OlLG : 0, am1Var4 != null ? am1Var4.K9OlLG : 0) + 1;
        am1Var.K9OlLG = max;
        am1Var3.K9OlLG = Math.max(max, am1Var5 != null ? am1Var5.K9OlLG : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            Analytics_hLre3N.HFMOOd6dn("key == null");
            return null;
        }
        if (obj2 == null) {
            Analytics_hLre3N.HFMOOd6dn("value == null");
            return null;
        }
        am1 f6rOkeW = f6rOkeW(obj, true);
        Object obj3 = f6rOkeW.wZgCypW;
        f6rOkeW.wZgCypW = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        am1 am1Var;
        if (obj != null) {
            try {
                am1Var = f6rOkeW(obj, false);
            } catch (ClassCastException unused) {
            }
            if (am1Var != null) {
                whjgU(am1Var, true);
            }
            if (am1Var == null) {
                return am1Var.wZgCypW;
            }
            return null;
        }
        am1Var = null;
        if (am1Var != null) {
        }
        if (am1Var == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.AAWjF6fH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r10 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005a, code lost:
    
        if (r10 == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ul9uLJUM(am1 am1Var, boolean Ads_z) {
        while (am1Var != null) {
            am1 am1Var2 = am1Var.AAWjF6fH;
            am1 am1Var3 = am1Var.QVd7WzeM;
            boolean z2 = false;
            int i = am1Var2 != null ? am1Var2.K9OlLG : 0;
            int i2 = am1Var3 != null ? am1Var3.K9OlLG : 0;
            int i3 = i - i2;
            boolean z3 = true;
            if (i3 == -2) {
                am1 am1Var4 = am1Var3.AAWjF6fH;
                am1 am1Var5 = am1Var3.QVd7WzeM;
                int i4 = (am1Var4 != null ? am1Var4.K9OlLG : 0) - (am1Var5 != null ? am1Var5.K9OlLG : 0);
                if (i4 != -1) {
                    if (i4 != 0) {
                        z3 = Ads_z;
                    }
                    UgSSdblux(am1Var3);
                    l844Z(am1Var);
                    if (!z3) {
                        return;
                    }
                } else {
                    z2 = Ads_z;
                }
                l844Z(am1Var);
                z3 = z2;
                if (!z3) {
                }
            } else if (i3 == 2) {
                am1 am1Var6 = am1Var2.AAWjF6fH;
                am1 am1Var7 = am1Var2.QVd7WzeM;
                int i5 = (am1Var6 != null ? am1Var6.K9OlLG : 0) - (am1Var7 != null ? am1Var7.K9OlLG : 0);
                if (i5 != 1) {
                    if (i5 != 0) {
                        z3 = Ads_z;
                    }
                    l844Z(am1Var2);
                    UgSSdblux(am1Var);
                    if (!z3) {
                        return;
                    }
                } else {
                    z2 = Ads_z;
                }
                UgSSdblux(am1Var);
                z3 = z2;
                if (!z3) {
                }
            } else if (i3 == 0) {
                am1Var.K9OlLG = i + 1;
                if (Ads_z) {
                    return;
                }
            } else {
                am1Var.K9OlLG = Math.max(i, i2) + 1;
                if (!Ads_z) {
                    return;
                }
            }
            am1Var = am1Var.ADIKda;
        }
    }

    public final void whjgU(am1 am1Var, boolean Ads_z) {
        am1 am1Var2;
        am1 am1Var3;
        int i;
        if (Ads_z) {
            am1 am1Var4 = am1Var.yzolvGg;
            am1Var4.ETXmI = am1Var.ETXmI;
            am1Var.ETXmI.yzolvGg = am1Var4;
        }
        am1 am1Var5 = am1Var.AAWjF6fH;
        am1 am1Var6 = am1Var.QVd7WzeM;
        am1 am1Var7 = am1Var.ADIKda;
        int i2 = 0;
        if (am1Var5 == null || am1Var6 == null) {
            if (am1Var5 != null) {
                ezDzCv6(am1Var, am1Var5);
                am1Var.AAWjF6fH = null;
            } else if (am1Var6 != null) {
                ezDzCv6(am1Var, am1Var6);
                am1Var.QVd7WzeM = null;
            } else {
                ezDzCv6(am1Var, null);
            }
            ul9uLJUM(am1Var7, false);
            this.AAWjF6fH--;
            this.QVd7WzeM++;
            return;
        }
        if (am1Var5.K9OlLG > am1Var6.K9OlLG) {
            do {
                am1Var3 = am1Var5;
                am1Var5 = am1Var5.QVd7WzeM;
            } while (am1Var5 != null);
        } else {
            do {
                am1Var2 = am1Var6;
                am1Var6 = am1Var6.AAWjF6fH;
            } while (am1Var6 != null);
            am1Var3 = am1Var2;
        }
        whjgU(am1Var3, false);
        am1 am1Var8 = am1Var.AAWjF6fH;
        if (am1Var8 != null) {
            i = am1Var8.K9OlLG;
            am1Var3.AAWjF6fH = am1Var8;
            am1Var8.ADIKda = am1Var3;
            am1Var.AAWjF6fH = null;
        } else {
            i = 0;
        }
        am1 am1Var9 = am1Var.QVd7WzeM;
        if (am1Var9 != null) {
            i2 = am1Var9.K9OlLG;
            am1Var3.QVd7WzeM = am1Var9;
            am1Var9.ADIKda = am1Var3;
            am1Var.QVd7WzeM = null;
        }
        am1Var3.K9OlLG = Math.max(i, i2) + 1;
        ezDzCv6(am1Var, am1Var3);
    }
}
