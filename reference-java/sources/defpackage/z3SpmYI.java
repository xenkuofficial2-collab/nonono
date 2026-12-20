package defpackage;

import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.Ads_io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class z3SpmYI {
    public static final z3SpmYI whjgU;
    public final HashMap f6rOkeW;

    static {
        DepthMeshTextureRenderer.A05T2PMh("Data");
        z3SpmYI z3spmyi = new z3SpmYI(new HashMap());
        ezDzCv6(z3spmyi);
        whjgU = z3spmyi;
    }

    public z3SpmYI(z3SpmYI z3spmyi) {
        this.f6rOkeW = new HashMap(z3spmyi.f6rOkeW);
    }

    public static byte[] ezDzCv6(z3SpmYI z3spmyi) {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        try {
            objectOutputStream.writeInt(z3spmyi.f6rOkeW.size());
            for (Map.Entry entry : z3spmyi.f6rOkeW.entrySet()) {
                objectOutputStream.writeUTF((String) entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException unused2) {
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused3) {
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            Analytics_xd5R7wH.UgSSdblux("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        } catch (IOException unused4) {
            objectOutputStream2 = objectOutputStream;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException unused5) {
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused6) {
            }
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException unused7) {
                }
            }
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException unused8) {
                throw th;
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:19:0x0031
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1179)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static defpackage.z3SpmYI f6rOkeW(byte[] r5) {
        /*
            int r0 = r5.length
            r1 = 10240(0x2800, float:1.4349E-41)
            r2 = 0
            if (r0 > r1) goto L4b
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.Ads_io.ByteArrayInputStream r1 = new java.Ads_io.ByteArrayInputStream
            r1.<init>(r5)
            java.Ads_io.ObjectInputStream r5 = new java.Ads_io.ObjectInputStream     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L3f
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L35 java.lang.Throwable -> L3f
            int r2 = r5.readInt()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2c
        L19:
            if (r2 <= 0) goto L2e
            java.lang.String r3 = r5.readUTF()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2c
            java.lang.Object r4 = r5.readObject()     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2c
            r0.put(r3, r4)     // Catch: java.lang.Throwable -> L29 java.lang.Throwable -> L2c
            int r2 = r2 + (-1)
            goto L19
        L29:
            r0 = move-exception
            r2 = r5
            goto L36
        L2c:
            r2 = r5
            goto L3f
        L2e:
            r5.close()     // Catch: java.Ads_io.IOException -> L31
        L31:
            r1.close()     // Catch: java.Ads_io.IOException -> L45
            goto L45
        L35:
            r0 = move-exception
        L36:
            if (r2 == 0) goto L3b
            r2.close()     // Catch: java.Ads_io.IOException -> L3b
        L3b:
            r1.close()     // Catch: java.Ads_io.IOException -> L3e
        L3e:
            throw r0
        L3f:
            if (r2 == 0) goto L31
            r2.close()     // Catch: java.Ads_io.IOException -> L31
            goto L31
        L45:
            z3SpmYI r5 = new z3SpmYI
            r5.<init>(r0)
            return r5
        L4b:
            java.lang.String r5 = "Data cannot occupy more than 10240 bytes when serialized"
            defpackage.Analytics_xd5R7wH.UgSSdblux(r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3SpmYI.f6rOkeW(byte[]):z3SpmYI");
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && z3SpmYI.class == obj.getClass()) {
                HashMap hashMap = ((z3SpmYI) obj).f6rOkeW;
                HashMap hashMap2 = this.f6rOkeW;
                Set<String> keySet = hashMap2.keySet();
                if (keySet.equals(hashMap.keySet())) {
                    for (String str : keySet) {
                        Object obj2 = hashMap2.get(str);
                        Object obj3 = hashMap.get(str);
                        if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode() * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Data {");
        HashMap hashMap = this.f6rOkeW;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(str);
                sb.append(" : ");
                Object obj = hashMap.get(str);
                if (obj instanceof Object[]) {
                    sb.append(Arrays.toString((Object[]) obj));
                } else {
                    sb.append(obj);
                }
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public final String whjgU(String str) {
        Object obj = this.f6rOkeW.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public z3SpmYI(HashMap hashMap) {
        this.f6rOkeW = new HashMap(hashMap);
    }
}
