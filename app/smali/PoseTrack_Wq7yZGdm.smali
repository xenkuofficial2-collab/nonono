.class public final LPoseTrack_Wq7yZGdm;
.super LUI_wm1;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:LNJIyadCz;

.field public final ETXmI:I

.field public final synthetic K9OlLG:I

.field public final synthetic LyrUgTu:LPoseTrack_SJR6O0;

.field public final QVd7WzeM:LQshAU5w3;

.field public final synthetic VqSO4Lt:J

.field public final synthetic wZgCypW:I

.field public final synthetic yzolvGg:LQshAU5w3;


# direct methods
.method public constructor <init>(LNJIyadCz;LQshAU5w3;ILPoseTrack_SJR6O0;IIJ)V
    .locals 0

    iput-object p2, p0, LPoseTrack_Wq7yZGdm;->yzolvGg:LQshAU5w3;

    iput-object p4, p0, LPoseTrack_Wq7yZGdm;->LyrUgTu:LPoseTrack_SJR6O0;

    iput p5, p0, LPoseTrack_Wq7yZGdm;->wZgCypW:I

    iput p6, p0, LPoseTrack_Wq7yZGdm;->K9OlLG:I

    iput-wide p7, p0, LPoseTrack_Wq7yZGdm;->VqSO4Lt:J

    const/4 p4, 0x3

    invoke-direct {p0, p4}, LUI_wm1;-><init>(I)V

    iput-object p1, p0, LPoseTrack_Wq7yZGdm;->AAWjF6fH:LNJIyadCz;

    iput-object p2, p0, LPoseTrack_Wq7yZGdm;->QVd7WzeM:LQshAU5w3;

    iput p3, p0, LPoseTrack_Wq7yZGdm;->ETXmI:I

    return-void
.end method


# virtual methods
.method public final zPZt4ZDH(IJIII)LPoseTrack_LHyLa1wa;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget-object v2, v0, LPoseTrack_Wq7yZGdm;->AAWjF6fH:LNJIyadCz;

    invoke-virtual {v2, v1}, LNJIyadCz;->ezDzCv6(I)Ljava/lang/Object;

    move-result-object v3

    iget-object v2, v2, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-virtual {v2, v1}, LEffectDef_lr;->LjzdkTaiR(I)Ljava/lang/Object;

    move-result-object v11

    iget-object v2, v0, LPoseTrack_Wq7yZGdm;->QVd7WzeM:LQshAU5w3;

    move-wide/from16 v13, p2

    invoke-virtual {v0, v2, v1, v13, v14}, LUI_wm1;->NUNRJ(LQshAU5w3;IJ)Ljava/util/List;

    move-result-object v8

    invoke-static {v13, v14}, Luj7tU9;->UgSSdblux(J)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {v13, v14}, Luj7tU9;->AAWjF6fH(J)I

    move-result v2

    goto :goto_0

    :cond_0
    invoke-static {v13, v14}, Luj7tU9;->l844Z(J)Z

    move-result v2

    if-nez v2, :cond_1

    const-string v2, "does not have fixed height"

    invoke-static {v2}, LDpV6Uo;->f6rOkeW(Ljava/lang/String;)V

    :cond_1
    invoke-static {v13, v14}, Luj7tU9;->ADIKda(J)I

    move-result v2

    :goto_0
    iget-object v4, v0, LPoseTrack_Wq7yZGdm;->yzolvGg:LQshAU5w3;

    iget-object v4, v4, LQshAU5w3;->AAWjF6fH:LcbGm3L;

    invoke-interface {v4}, Lg31EN;->getLayoutDirection()Lbf7HG;

    move-result-object v5

    iget-object v4, v0, LPoseTrack_Wq7yZGdm;->LyrUgTu:LPoseTrack_SJR6O0;

    iget-object v12, v4, LPoseTrack_SJR6O0;->yzolvGg:Landroidx/compose/foundation/lazy/layout/BJ6if9D7;

    new-instance v4, LPoseTrack_LHyLa1wa;

    iget v7, v0, LPoseTrack_Wq7yZGdm;->K9OlLG:I

    iget-wide v9, v0, LPoseTrack_Wq7yZGdm;->VqSO4Lt:J

    iget v6, v0, LPoseTrack_Wq7yZGdm;->wZgCypW:I

    move-object v0, v3

    move v3, v2

    move-object v2, v0

    move/from16 v15, p4

    move/from16 v16, p5

    move-object v0, v4

    move/from16 v4, p6

    invoke-direct/range {v0 .. v16}, LPoseTrack_LHyLa1wa;-><init>(ILjava/lang/Object;IILbf7HG;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/BJ6if9D7;JII)V

    return-object v0
.end method
