.class public final Lcom/alluka/keyflawx/style/LayerStyleComposeBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final renderShapeStyleSection(JLPoseTrack_A9wpCYS;I)V
    .locals 6

    invoke-static {}, Lcom/alluka/keyflawx/style/LayerStyleManager;->KFWzVXZUa()V

    const/4 p3, 0x0

    invoke-static {p3}, Lcom/alluka/keyflawx/style/LayerStyleManager;->wMfnL4Ss(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-static {p3}, Lcom/alluka/keyflawx/style/LayerStyleManager;->DPcYq08IPM(Ljava/lang/String;)V

    invoke-static {p0, p1}, Lcom/alluka/keyflawx/style/LayerStyleManager;->UycxZ1sk(J)J

    move-result-wide p0

    new-instance v0, LXMP7Y9O;

    invoke-direct {v0, p3, p0, p1}, LXMP7Y9O;-><init>(Ljava/lang/String;J)V

    sget-object v1, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    sget-object v2, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    invoke-virtual {v1, v2}, LAg92vGOx1;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v1

    new-instance v2, LUI_feqAqVb2;

    invoke-direct {v2, p3, p0, p1}, LUI_feqAqVb2;-><init>(Ljava/lang/String;J)V

    const/16 v4, 0x30

    const/4 v5, 0x0

    move-object v3, p2

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/viewinterop/X5PRUel;->f6rOkeW(LdLG4I;LxxxBs8;LdLG4I;LPoseTrack_A9wpCYS;II)V

    return-void
.end method

.method public static final renderTextStyleSection(Ljava/lang/String;JLPoseTrack_A9wpCYS;I)V
    .locals 6

    invoke-static {}, Lcom/alluka/keyflawx/style/LayerStyleManager;->KFWzVXZUa()V

    invoke-static {p0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->wMfnL4Ss(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/alluka/keyflawx/style/LayerStyleManager;->DPcYq08IPM(Ljava/lang/String;)V

    invoke-static {p1, p2}, Lcom/alluka/keyflawx/style/LayerStyleManager;->UycxZ1sk(J)J

    move-result-wide p1

    new-instance v0, LrvuByso;

    invoke-direct {v0, p0, p1, p2}, LrvuByso;-><init>(Ljava/lang/String;J)V

    sget-object p4, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    sget-object v1, Landroidx/compose/foundation/layout/K1RHrz;->ezDzCv6:Landroidx/compose/foundation/layout/FillElement;

    invoke-virtual {p4, v1}, LAg92vGOx1;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v1

    new-instance v2, LUI_utUwpx0AMU;

    invoke-direct {v2, p0, p1, p2}, LUI_utUwpx0AMU;-><init>(Ljava/lang/String;J)V

    const/16 v4, 0x30

    const/4 v5, 0x0

    move-object v3, p3

    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/viewinterop/X5PRUel;->f6rOkeW(LdLG4I;LxxxBs8;LdLG4I;LPoseTrack_A9wpCYS;II)V

    return-void
.end method
