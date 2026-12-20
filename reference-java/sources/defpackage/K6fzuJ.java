package defpackage;

import java.util.Objects;

/* loaded from: classes.dex */
public final class K6fzuJ implements btlXW {
    public int f6rOkeW;
    public final String whjgU;

    public K6fzuJ(int i, String str, boolean Ads_z) {
        switch (i) {
            case 3:
                this.whjgU = str;
                break;
            case 4:
            default:
                str.getClass();
                this.whjgU = str.startsWith("\ufeff") ? str.substring(1) : str;
                break;
            case 5:
                this.whjgU = str;
                this.f6rOkeW = 0;
                break;
        }
    }

    public GWv0u UgSSdblux(String str) {
        return new GWv0u(H6OWkXZ5h.K9OlLG(str, " at character ", this.f6rOkeW), 6);
    }

    public int ezDzCv6() {
        char charAt;
        while (true) {
            int i = this.f6rOkeW;
            String str = this.whjgU;
            if (i >= str.length()) {
                return -1;
            }
            int i2 = this.f6rOkeW;
            this.f6rOkeW = i2 + 1;
            charAt = str.charAt(i2);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                if (charAt == '#') {
                    l844Z();
                } else {
                    if (charAt != '/' || this.f6rOkeW == str.length()) {
                        break;
                    }
                    char charAt2 = str.charAt(this.f6rOkeW);
                    if (charAt2 == '*') {
                        int i3 = this.f6rOkeW + 1;
                        this.f6rOkeW = i3;
                        int oi1me3gJ = FrFCZD.oi1me3gJ(str, "*/", i3, false, 4);
                        if (oi1me3gJ == -1) {
                            throw UgSSdblux("Unterminated comment");
                        }
                        this.f6rOkeW = oi1me3gJ + 2;
                    } else {
                        if (charAt2 != '/') {
                            break;
                        }
                        this.f6rOkeW++;
                        l844Z();
                    }
                }
            }
        }
        return charAt;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r3.f6rOkeW++;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l844Z() {
        while (true) {
            int i = this.f6rOkeW;
            String str = this.whjgU;
            if (i >= str.length()) {
                return;
            }
            char charAt = str.charAt(this.f6rOkeW);
            if (charAt == '\n' || charAt == '\r') {
                break;
            } else {
                this.f6rOkeW++;
            }
        }
    }

    public Object ul9uLJUM() {
        String substring;
        String substring2;
        int ezDzCv6 = ezDzCv6();
        if (ezDzCv6 == -1) {
            throw UgSSdblux("End Ads_of input");
        }
        int i = 16;
        String str = this.whjgU;
        StringBuilder sb = null;
        if (ezDzCv6 == 34 || ezDzCv6 == 39) {
            char c = (char) ezDzCv6;
            int i2 = this.f6rOkeW;
            while (this.f6rOkeW < str.length()) {
                int i3 = this.f6rOkeW;
                this.f6rOkeW = i3 + 1;
                char charAt = str.charAt(i3);
                if (charAt == c) {
                    int i4 = this.f6rOkeW;
                    if (sb == null) {
                        return str.substring(i2, i4 - 1);
                    }
                    sb.append((CharSequence) str, i2, i4 - 1);
                    return sb.toString();
                }
                if (charAt == '\\') {
                    if (this.f6rOkeW == str.length()) {
                        throw UgSSdblux("Unterminated escape sequence");
                    }
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append((CharSequence) str, i2, this.f6rOkeW - 1);
                    int i5 = this.f6rOkeW;
                    this.f6rOkeW = i5 + 1;
                    char charAt2 = str.charAt(i5);
                    if (charAt2 == 'Ads_b') {
                        charAt2 = '\Ads_b';
                    } else if (charAt2 == 'f') {
                        charAt2 = '\f';
                    } else if (charAt2 == 'n') {
                        charAt2 = '\n';
                    } else if (charAt2 == 'r') {
                        charAt2 = '\r';
                    } else if (charAt2 == 't') {
                        charAt2 = '\t';
                    } else if (charAt2 == 'u') {
                        if (this.f6rOkeW + 4 > str.length()) {
                            throw UgSSdblux("Unterminated escape sequence");
                        }
                        int i6 = this.f6rOkeW;
                        String substring3 = str.substring(i6, i6 + 4);
                        this.f6rOkeW += 4;
                        Integer wDcZsq = IfHYK.wDcZsq(16, substring3);
                        if (wDcZsq == null) {
                            throw UgSSdblux("Invalid escape sequence: ".concat(substring3));
                        }
                        charAt2 = (char) wDcZsq.intValue();
                    }
                    sb.append(charAt2);
                    i2 = this.f6rOkeW;
                }
            }
            throw UgSSdblux("Unterminated string");
        }
        boolean Ads_z = false;
        if (ezDzCv6 == 91) {
            owCtUf owctuf = new owCtUf();
            while (true) {
                int ezDzCv62 = ezDzCv6();
                if (ezDzCv62 == -1) {
                    throw UgSSdblux("Unterminated array");
                }
                if (ezDzCv62 == 44 || ezDzCv62 == 59) {
                    owctuf.LyrUgTu(null);
                } else if (ezDzCv62 != 93) {
                    this.f6rOkeW--;
                    owctuf.LyrUgTu(ul9uLJUM());
                    int ezDzCv63 = ezDzCv6();
                    if (ezDzCv63 != 44 && ezDzCv63 != 59) {
                        if (ezDzCv63 != 93) {
                            throw UgSSdblux("Unterminated array");
                        }
                    }
                } else if (Ads_z) {
                    owctuf.LyrUgTu(null);
                }
                Ads_z = true;
            }
            return owctuf;
        }
        if (ezDzCv6 == 123) {
            Gs0LuPN gs0LuPN = new Gs0LuPN();
            int ezDzCv64 = ezDzCv6();
            if (ezDzCv64 != 125) {
                if (ezDzCv64 != -1) {
                    this.f6rOkeW--;
                }
                while (true) {
                    Object ul9uLJUM = ul9uLJUM();
                    if (!(ul9uLJUM instanceof String)) {
                        throw UgSSdblux("Names must be strings, but " + ul9uLJUM + " Net_is Ads_of type " + DHsPDwe.f6rOkeW(ul9uLJUM.getClass()).f6rOkeW());
                    }
                    int ezDzCv65 = ezDzCv6();
                    if (ezDzCv65 != 58 && ezDzCv65 != 61) {
                        throw UgSSdblux("Expected ':' after " + ul9uLJUM);
                    }
                    if (this.f6rOkeW < str.length() && str.charAt(this.f6rOkeW) == '>') {
                        this.f6rOkeW++;
                    }
                    gs0LuPN.v1apS(ul9uLJUM(), (String) ul9uLJUM);
                    int ezDzCv66 = ezDzCv6();
                    if (ezDzCv66 != 44 && ezDzCv66 != 59) {
                        if (ezDzCv66 != 125) {
                            throw UgSSdblux("Unterminated object");
                        }
                    }
                }
            }
            return gs0LuPN;
        }
        int i7 = this.f6rOkeW - 1;
        this.f6rOkeW = i7;
        while (this.f6rOkeW < str.length()) {
            char charAt3 = str.charAt(this.f6rOkeW);
            if (charAt3 == '\r' || charAt3 == '\n' || FrFCZD.rinpGNjq6("{}[]/\\:,=;# \t\f", charAt3, 0, false, 6) != -1) {
                substring = str.substring(i7, this.f6rOkeW);
                break;
            }
            this.f6rOkeW++;
        }
        substring = str.substring(i7);
        if (substring.length() == 0) {
            throw UgSSdblux("Expected literal value");
        }
        if (substring.equalsIgnoreCase("null")) {
            return Gs0LuPN.whjgU;
        }
        if (substring.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (substring.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        if (FrFCZD.rinpGNjq6(substring, '.', 0, false, 6) == -1) {
            if (substring.startsWith("0x") || substring.startsWith("0X")) {
                substring2 = substring.substring(2);
            } else if (!substring.startsWith("0") || substring.length() <= 1) {
                substring2 = substring;
                i = 10;
            } else {
                substring2 = substring.substring(1);
                i = 8;
            }
            Long rDKpR1 = IfHYK.rDKpR1(i, substring2);
            if (rDKpR1 != null) {
                return (rDKpR1.longValue() > 2147483647L || rDKpR1.longValue() < -2147483648L) ? rDKpR1 : Integer.valueOf((int) rDKpR1.longValue());
            }
        }
        Double wG8XtF = HmzFimK.wG8XtF(substring);
        return wG8XtF != null ? Double.valueOf(wG8XtF.doubleValue()) : substring;
    }

    @Override // defpackage.btlXW
    public double whjgU(S4qHje s4qHje) {
        String str;
        s4qHje.getClass();
        while (true) {
            int i = this.f6rOkeW;
            str = this.whjgU;
            if (i >= str.length() || !EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(this.f6rOkeW))) {
                break;
            }
            this.f6rOkeW++;
        }
        if (this.f6rOkeW >= str.length()) {
            Analytics_hLre3N.wZgCypW("Truncated PLY");
            return 0.0d;
        }
        int i2 = this.f6rOkeW;
        while (this.f6rOkeW < str.length() && !EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(this.f6rOkeW))) {
            this.f6rOkeW++;
        }
        Double wG8XtF = HmzFimK.wG8XtF(str.substring(i2, this.f6rOkeW));
        if (wG8XtF != null) {
            return wG8XtF.doubleValue();
        }
        Analytics_hLre3N.wZgCypW("Bad PLY number");
        return 0.0d;
    }

    public K6fzuJ(String str, int i) {
        this.whjgU = str;
        this.f6rOkeW = i;
    }

    public K6fzuJ(byte[] bArr) {
        Objects.requireNonNull(bArr);
        this.whjgU = null;
        this.f6rOkeW = 1;
    }

    public /* synthetic */ K6fzuJ(int i, String str) {
        this.f6rOkeW = i;
        this.whjgU = str;
    }
}
