package defpackage;

/* loaded from: classes2.dex */
public final class c7YK6F implements Comparable {
    public static final long AAWjF6fH;
    public static final /* synthetic */ int ETXmI = 0;
    public static final long QVd7WzeM;
    public final long ADIKda;

    static {
        int i = EDjZcMe.f6rOkeW;
        AAWjF6fH = GLRender_Nah0nt.nccOKIk2y(4611686018427387903L);
        QVd7WzeM = GLRender_Nah0nt.nccOKIk2y(-4611686018427387903L);
    }

    public static final long UgSSdblux(long j) {
        long j2 = ((-(j >> 1)) << 1) + (((int) j) & 1);
        int i = EDjZcMe.f6rOkeW;
        return j2;
    }

    public static int ezDzCv6(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return EffectDef_kpF3wsvz.lfEweIeJ(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final long f6rOkeW(long j, long j2) {
        long j3 = j2 / 1000000;
        long j4 = j + j3;
        if (-4611686018426L > j4 || j4 >= 4611686018427L) {
            return GLRender_Nah0nt.nccOKIk2y(EffectDef_p54LN8d.BeCsUfuE(j4, -4611686018427387903L, 4611686018427387903L));
        }
        return GLRender_Nah0nt.wG8XtF((j4 * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final long l844Z(long j, r4kX6uByy r4kx6ubyy) {
        if (j == AAWjF6fH) {
            return Long.MAX_VALUE;
        }
        if (j == QVd7WzeM) {
            return Long.MIN_VALUE;
        }
        return r4kx6ubyy.ADIKda.convert(j >> 1, ((((int) j) & 1) == 0 ? r4kX6uByy.NANOSECONDS : r4kX6uByy.MILLISECONDS).ADIKda);
    }

    public static final boolean ul9uLJUM(long j) {
        return j == AAWjF6fH || j == QVd7WzeM;
    }

    public static final void whjgU(int i, int i2, int i3, String str, StringBuilder sb, boolean Ads_z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            String RJNeFuOXC = FrFCZD.RJNeFuOXC(i3, String.valueOf(i2));
            int i4 = -1;
            int length = RJNeFuOXC.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (RJNeFuOXC.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (Ads_z || i6 >= 3) {
                sb.append((CharSequence) RJNeFuOXC, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) RJNeFuOXC, 0, i6);
            }
        }
        sb.append(str);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ezDzCv6(this.ADIKda, ((c7YK6F) obj).ADIKda);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c7YK6F) {
            return this.ADIKda == ((c7YK6F) obj).ADIKda;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.ADIKda);
    }

    public final String toString() {
        int i;
        long j = this.ADIKda;
        if (j == 0) {
            return "0s";
        }
        if (j == AAWjF6fH) {
            return "Infinity";
        }
        if (j == QVd7WzeM) {
            return "-Infinity";
        }
        int i2 = 0;
        boolean Ads_z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (Ads_z) {
            sb.append('-');
        }
        if (j < 0) {
            j = UgSSdblux(j);
        }
        long l844Z = l844Z(j, r4kX6uByy.DAYS);
        int l844Z2 = ul9uLJUM(j) ? 0 : (int) (l844Z(j, r4kX6uByy.HOURS) % 24);
        int l844Z3 = ul9uLJUM(j) ? 0 : (int) (l844Z(j, r4kX6uByy.MINUTES) % 60);
        int l844Z4 = ul9uLJUM(j) ? 0 : (int) (l844Z(j, r4kX6uByy.SECONDS) % 60);
        if (ul9uLJUM(j)) {
            i = 0;
        } else {
            i = (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
        }
        boolean z2 = l844Z != 0;
        boolean z3 = l844Z2 != 0;
        boolean Ads_z4 = l844Z3 != 0;
        boolean z5 = (l844Z4 == 0 && i == 0) ? false : true;
        if (z2) {
            sb.append(l844Z);
            sb.append('d');
            i2 = 1;
        }
        if (z3 || (z2 && (Ads_z4 || z5))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(l844Z2);
            sb.append('h');
            i2 = i3;
        }
        if (Ads_z4 || (z5 && (z3 || z2))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(l844Z3);
            sb.append('m');
            i2 = i4;
        }
        if (z5) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (l844Z4 != 0 || z2 || z3 || Ads_z4) {
                whjgU(l844Z4, i, 9, "s", sb, false);
            } else if (i >= 1000000) {
                whjgU(i / 1000000, i % 1000000, 6, "ms", sb, false);
            } else if (i >= 1000) {
                whjgU(i / 1000, i % 1000, 3, "us", sb, false);
            } else {
                sb.append(i);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (Ads_z && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
