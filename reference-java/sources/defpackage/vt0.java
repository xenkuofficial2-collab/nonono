package defpackage;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public abstract class vt0 {
    public static final Pattern f6rOkeW = Pattern.compile(".*\\.so$", 2);

    public static final void ezDzCv6(byte[] bArr, String str, dt0 dt0Var) {
        if (dt0Var == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(System.getProperty("os.arch"));
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        dt0Var.ul9uLJUM(4007, sb.toString());
    }

    public static boolean f6rOkeW(c8 c8Var) {
        int ordinal = c8Var.ordinal();
        return ordinal == 1 || ordinal == 2 || ordinal == 3 || ordinal == 4 || ordinal == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final c8 whjgU(Context context, dt0 dt0Var) {
        c8 c8Var;
        FileInputStream fileInputStream;
        byte[] bArr;
        File file = new File(new File(context.getApplicationInfo().dataDir), "lib");
        boolean exists = file.exists();
        c8 c8Var2 = c8.X86;
        c8 c8Var3 = c8.ARM7;
        c8 c8Var4 = c8.X86_64;
        c8 c8Var5 = c8.ARM64;
        c8 c8Var6 = c8.RISCV64;
        c8 c8Var7 = c8.UNKNOWN;
        c8 c8Var8 = c8.UNSUPPORTED;
        if (!exists) {
            if (dt0Var != null) {
                dt0Var.ul9uLJUM(5017, "No lib/");
                c8Var = c8Var7;
                if (c8Var != c8Var7) {
                    HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
                    String property = System.getProperty("os.arch");
                    if (TextUtils.isEmpty(property) || !hashSet.contains(property)) {
                        try {
                            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                            if (strArr != null && strArr.length > 0) {
                                property = strArr[0];
                            }
                        } catch (IllegalAccessException e) {
                            if (dt0Var != null) {
                                dt0Var.ezDzCv6(2024, 0L, e);
                            }
                        } catch (NoSuchFieldException e2) {
                            if (dt0Var != null) {
                                dt0Var.ezDzCv6(2024, 0L, e2);
                            }
                        }
                        property = Build.CPU_ABI;
                        if (property == null) {
                            property = Build.CPU_ABI2;
                        }
                    }
                    if (TextUtils.isEmpty(property)) {
                        ezDzCv6(null, "Empty dev arch", dt0Var);
                    } else if (!property.equalsIgnoreCase("i686") && !property.equalsIgnoreCase("x86")) {
                        if (property.equalsIgnoreCase("x86_64")) {
                            c8Var2 = c8Var4;
                        } else if (property.equalsIgnoreCase("arm64-v8a")) {
                            c8Var2 = c8Var5;
                        } else if (property.equalsIgnoreCase("armeabi-v7a") || property.equalsIgnoreCase("armv71")) {
                            c8Var2 = c8Var3;
                        } else if (property.equalsIgnoreCase("riscv64")) {
                            c8Var2 = c8Var6;
                        } else {
                            ezDzCv6(null, property, dt0Var);
                        }
                    }
                    c8Var2 = c8Var8;
                } else {
                    c8Var2 = c8Var;
                }
                if (dt0Var != null) {
                    dt0Var.ul9uLJUM(5018, c8Var2.name());
                }
                return c8Var2;
            }
            dt0Var = null;
            c8Var = c8Var7;
            if (c8Var != c8Var7) {
            }
            if (dt0Var != null) {
            }
            return c8Var2;
        }
        File[] listFiles = file.listFiles(new PZSzH75(f6rOkeW));
        if (listFiles == null || listFiles.length == 0) {
            if (dt0Var != null) {
                dt0Var.ul9uLJUM(5017, "No .so");
                c8Var = c8Var7;
                if (c8Var != c8Var7) {
                }
                if (dt0Var != null) {
                }
                return c8Var2;
            }
            dt0Var = null;
            c8Var = c8Var7;
            if (c8Var != c8Var7) {
            }
            if (dt0Var != null) {
            }
            return c8Var2;
        }
        try {
            fileInputStream = new FileInputStream(listFiles[0]);
            try {
                bArr = new byte[20];
            } finally {
            }
        } catch (IOException e3) {
            ezDzCv6(null, e3.toString(), dt0Var);
        }
        if (fileInputStream.read(bArr) == 20) {
            byte[] bArr2 = {0, 0};
            if (bArr[5] != 2) {
                bArr2[0] = bArr[19];
                bArr2[1] = bArr[18];
                short s = ByteBuffer.wrap(bArr2).getShort();
                if (s == 3) {
                    c8Var = c8Var2;
                } else if (s == 40) {
                    c8Var = c8Var3;
                } else if (s == 62) {
                    c8Var = c8Var4;
                } else if (s == 183) {
                    c8Var = c8Var5;
                } else if (s != 243) {
                    ezDzCv6(bArr, null, dt0Var);
                    c8Var = c8Var8;
                } else {
                    c8Var = c8Var6;
                }
                fileInputStream.close();
                if (c8Var != c8Var7) {
                }
                if (dt0Var != null) {
                }
                return c8Var2;
            }
            ezDzCv6(bArr, null, dt0Var);
        }
        fileInputStream.close();
        c8Var = c8Var8;
        if (c8Var != c8Var7) {
        }
        if (dt0Var != null) {
        }
        return c8Var2;
    }
}
