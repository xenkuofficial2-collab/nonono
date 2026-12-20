package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.UnaryExpression;

/* loaded from: classes2.dex */
public final class ba1 implements y71, qo0 {
    public static final ba1 ETXmI;
    public static final ba1 K9OlLG;
    public static final ba1 LyrUgTu;
    public static final ba1 QVd7WzeM;
    public static final ba1 VqSO4Lt;
    public static final ba1 qLct9R1Ik;
    public static final ba1 rGxYDgGQl;
    public static final ba1 rj2oTU;
    public static final ba1 wZgCypW;
    public static final ba1 yzolvGg;
    public final String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    static {
        int i = 0;
        QVd7WzeM = new ba1("TINK", i);
        ETXmI = new ba1("CRUNCHY", i);
        yzolvGg = new ba1("NO_PREFIX", i);
        int i2 = 1;
        LyrUgTu = new ba1("TINK", i2);
        wZgCypW = new ba1("CRUNCHY", i2);
        K9OlLG = new ba1("NO_PREFIX", i2);
        int i3 = 2;
        VqSO4Lt = new ba1("TINK", i3);
        qLct9R1Ik = new ba1("CRUNCHY", i3);
        rj2oTU = new ba1("LEGACY", i3);
        rGxYDgGQl = new ba1("NO_PREFIX", i3);
    }

    public /* synthetic */ ba1(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    public static int f6rOkeW(AstNode astNode) {
        if (astNode instanceof UnaryExpression) {
            AstNode operand = ((UnaryExpression) astNode).getOperand();
            operand.getClass();
            return f6rOkeW(operand);
        }
        if (astNode instanceof InfixExpression) {
            AstNode right = ((InfixExpression) astNode).getRight();
            right.getClass();
            return f6rOkeW(right);
        }
        if (!(astNode instanceof ConditionalExpression)) {
            return astNode.getLength() + astNode.getAbsolutePosition();
        }
        AstNode falseExpression = ((ConditionalExpression) astNode).getFalseExpression();
        falseExpression.getClass();
        return f6rOkeW(falseExpression);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM(this.AAWjF6fH, th);
    }

    public String ezDzCv6(int i, List list, int i2) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str = this.AAWjF6fH;
            if (!hasNext) {
                sb.append((CharSequence) str, i, i2);
                return sb.toString();
            }
            AstNode astNode = (AstNode) it.next();
            sb.append((CharSequence) str, i, ul9uLJUM(astNode));
            sb.append(whjgU(astNode));
            i = f6rOkeW(astNode);
        }
    }

    public String l844Z(AstNode astNode) {
        Map map = D9sXKQ.f6rOkeW;
        if (D9sXKQ.f6rOkeW(astNode)) {
            return whjgU(astNode);
        }
        int ul9uLJUM = ul9uLJUM(astNode);
        int f6rOkeW = f6rOkeW(astNode);
        ArrayList arrayList = new ArrayList();
        astNode.visit(new MLInfer_ZNhSUO(astNode, 13, arrayList));
        return ezDzCv6(ul9uLJUM, BVWVeKmIb.pKfbhz1(arrayList, new pLeqNID(20, this)), f6rOkeW);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
    }

    public String toString() {
        int i = this.ADIKda;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
            case 1:
            case 2:
                return str;
            case 3:
                return lwH0w.K9OlLG(new StringBuilder("<"), str, '>');
            default:
                return super.toString();
        }
    }

    public int ul9uLJUM(AstNode astNode) {
        String str;
        astNode.getClass();
        if (astNode instanceof UnaryExpression) {
            UnaryExpression unaryExpression = (UnaryExpression) astNode;
            AstNode operand = unaryExpression.getOperand();
            operand.getClass();
            int ul9uLJUM = ul9uLJUM(operand);
            String str2 = (String) D9sXKQ.whjgU.get(Integer.valueOf(unaryExpression.getOperator()));
            while (true) {
                str = this.AAWjF6fH;
                if (ul9uLJUM <= 0 || !EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(ul9uLJUM - 1))) {
                    break;
                }
                ul9uLJUM--;
            }
            return (str2 == null || ul9uLJUM < str2.length() || !str.regionMatches(ul9uLJUM - str2.length(), str2, 0, str2.length())) ? unaryExpression.getAbsolutePosition() : ul9uLJUM - str2.length();
        }
        if (astNode instanceof InfixExpression) {
            InfixExpression infixExpression = (InfixExpression) astNode;
            int absolutePosition = infixExpression.getAbsolutePosition();
            AstNode left = infixExpression.getLeft();
            left.getClass();
            return Math.min(absolutePosition, ul9uLJUM(left));
        }
        if (!(astNode instanceof ConditionalExpression)) {
            return astNode.getAbsolutePosition();
        }
        ConditionalExpression conditionalExpression = (ConditionalExpression) astNode;
        int absolutePosition2 = conditionalExpression.getAbsolutePosition();
        AstNode testExpression = conditionalExpression.getTestExpression();
        testExpression.getClass();
        return Math.min(absolutePosition2, ul9uLJUM(testExpression));
    }

    @Override // defpackage.qo0
    public Object wZgCypW(Object obj) {
        ((SQLiteDatabase) obj).delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{this.AAWjF6fH, Integer.toString(0)});
        return null;
    }

    public String whjgU(AstNode astNode) {
        String str;
        boolean Ads_z = astNode instanceof Assignment;
        String str2 = this.AAWjF6fH;
        int i = 0;
        if (Ads_z) {
            Assignment assignment = (Assignment) astNode;
            AstNode left = assignment.getLeft();
            left.getClass();
            String l844Z = l844Z(left);
            Object EdgpIq = P70L5.EdgpIq(Integer.valueOf(assignment.getOperator()), D9sXKQ.f6rOkeW);
            AstNode left2 = assignment.getLeft();
            left2.getClass();
            AstNode right = assignment.getRight();
            right.getClass();
            int ul9uLJUM = ul9uLJUM(right);
            for (int f6rOkeW = f6rOkeW(left2); f6rOkeW < ul9uLJUM; f6rOkeW++) {
                if (str2.charAt(f6rOkeW) == '\n') {
                    i++;
                }
            }
            String nxY6Wnl = T2AXuk0.nxY6Wnl(i, "\n");
            str = nxY6Wnl.length() != 0 ? nxY6Wnl : " ";
            AstNode right2 = assignment.getRight();
            right2.getClass();
            String l844Z2 = l844Z(right2);
            StringBuilder sb = new StringBuilder();
            sb.append(l844Z);
            sb.append(" = ");
            sb.append(EdgpIq);
            sb.append("(");
            sb.append(l844Z);
            return x81uH1X.wZgCypW(sb, ",", str, l844Z2, ")");
        }
        if (!(astNode instanceof InfixExpression)) {
            if (!(astNode instanceof UnaryExpression)) {
                throw new IllegalStateException("not a rewrite target: ".concat(astNode.getClass().getSimpleName()).toString());
            }
            UnaryExpression unaryExpression = (UnaryExpression) astNode;
            AstNode operand = unaryExpression.getOperand();
            operand.getClass();
            int ul9uLJUM2 = ul9uLJUM(operand);
            for (int ul9uLJUM3 = ul9uLJUM(astNode); ul9uLJUM3 < ul9uLJUM2; ul9uLJUM3++) {
                if (str2.charAt(ul9uLJUM3) == '\n') {
                    i++;
                }
            }
            String nxY6Wnl2 = T2AXuk0.nxY6Wnl(i, "\n");
            AstNode operand2 = unaryExpression.getOperand();
            operand2.getClass();
            return H6OWkXZ5h.rj2oTU("$neg(", nxY6Wnl2, l844Z(operand2), ")");
        }
        InfixExpression infixExpression = (InfixExpression) astNode;
        Object EdgpIq2 = P70L5.EdgpIq(Integer.valueOf(infixExpression.getOperator()), D9sXKQ.f6rOkeW);
        AstNode left3 = infixExpression.getLeft();
        left3.getClass();
        String l844Z3 = l844Z(left3);
        AstNode left4 = infixExpression.getLeft();
        left4.getClass();
        AstNode right3 = infixExpression.getRight();
        right3.getClass();
        int ul9uLJUM4 = ul9uLJUM(right3);
        for (int f6rOkeW2 = f6rOkeW(left4); f6rOkeW2 < ul9uLJUM4; f6rOkeW2++) {
            if (str2.charAt(f6rOkeW2) == '\n') {
                i++;
            }
        }
        String nxY6Wnl3 = T2AXuk0.nxY6Wnl(i, "\n");
        str = nxY6Wnl3.length() != 0 ? nxY6Wnl3 : " ";
        AstNode right4 = infixExpression.getRight();
        right4.getClass();
        String l844Z4 = l844Z(right4);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(EdgpIq2);
        sb2.append("(");
        sb2.append(l844Z3);
        sb2.append(",");
        sb2.append(str);
        return H6OWkXZ5h.rGxYDgGQl(l844Z4, ")", sb2);
    }
}
