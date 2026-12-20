.class public final LPoseTrack_ULOuGBIy;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:LQSmcwHoKz;

.field public final synthetic ADIKda:LxxxBs8;

.field public final synthetic ETXmI:F

.field public final synthetic K9OlLG:LOeH2scV0n;

.field public final synthetic LyrUgTu:Lfz3a4;

.field public final synthetic QVd7WzeM:J

.field public final synthetic VqSO4Lt:F

.field public final synthetic qLct9R1Ik:LPoseTrack_I5TUgJER;

.field public final synthetic wZgCypW:Z

.field public final synthetic yzolvGg:LPNx7Pcb6;


# direct methods
.method public constructor <init>(LxxxBs8;LQSmcwHoKz;JFLPNx7Pcb6;Lfz3a4;ZLOeH2scV0n;FLPoseTrack_I5TUgJER;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_ULOuGBIy;->ADIKda:LxxxBs8;

    iput-object p2, p0, LPoseTrack_ULOuGBIy;->AAWjF6fH:LQSmcwHoKz;

    iput-wide p3, p0, LPoseTrack_ULOuGBIy;->QVd7WzeM:J

    iput p5, p0, LPoseTrack_ULOuGBIy;->ETXmI:F

    iput-object p6, p0, LPoseTrack_ULOuGBIy;->yzolvGg:LPNx7Pcb6;

    iput-object p7, p0, LPoseTrack_ULOuGBIy;->LyrUgTu:Lfz3a4;

    iput-boolean p8, p0, LPoseTrack_ULOuGBIy;->wZgCypW:Z

    iput-object p9, p0, LPoseTrack_ULOuGBIy;->K9OlLG:LOeH2scV0n;

    iput p10, p0, LPoseTrack_ULOuGBIy;->VqSO4Lt:F

    iput-object p11, p0, LPoseTrack_ULOuGBIy;->qLct9R1Ik:LPoseTrack_I5TUgJER;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LPoseTrack_A9wpCYS;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    and-int/lit8 v3, v2, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v3, v4, :cond_0

    move v3, v6

    goto :goto_0

    :cond_0
    move v3, v5

    :goto_0
    and-int/2addr v2, v6

    invoke-virtual {v1, v2, v3}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object v2, LFoxmjk;->f6rOkeW:LtJZwnV;

    sget-object v2, Landroidx/compose/material3/MinimumInteractiveModifier;->f6rOkeW:Landroidx/compose/material3/MinimumInteractiveModifier;

    iget-object v3, v0, LPoseTrack_ULOuGBIy;->ADIKda:LxxxBs8;

    invoke-interface {v3, v2}, LxxxBs8;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v7

    iget-wide v2, v0, LPoseTrack_ULOuGBIy;->QVd7WzeM:J

    iget v4, v0, LPoseTrack_ULOuGBIy;->ETXmI:F

    invoke-static {v2, v3, v4, v1}, LPoseTrack_FkG7Z0;->ezDzCv6(JFLPoseTrack_A9wpCYS;)J

    move-result-wide v9

    sget-object v2, LRyRPy;->pCMOplmOO:LjKCVpB2J;

    invoke-virtual {v1, v2}, LPoseTrack_A9wpCYS;->QVd7WzeM(LGYt7G;)Ljava/lang/Object;

    move-result-object v2

    iget v3, v0, LPoseTrack_ULOuGBIy;->VqSO4Lt:F

    check-cast v2, LRIs4oPKOG;

    invoke-interface {v2, v3}, LRIs4oPKOG;->JYycKj(F)F

    move-result v12

    iget-object v8, v0, LPoseTrack_ULOuGBIy;->AAWjF6fH:LQSmcwHoKz;

    iget-object v11, v0, LPoseTrack_ULOuGBIy;->yzolvGg:LPNx7Pcb6;

    invoke-static/range {v7 .. v12}, LPoseTrack_FkG7Z0;->whjgU(LxxxBs8;LQSmcwHoKz;JLPNx7Pcb6;F)LxxxBs8;

    move-result-object v13

    const/4 v2, 0x0

    const/4 v3, 0x7

    invoke-static {v2, v3, v5}, LJw7CVvN;->f6rOkeW(FIZ)LhUwKQA0KD;

    move-result-object v15

    iget-object v2, v0, LPoseTrack_ULOuGBIy;->K9OlLG:LOeH2scV0n;

    const/16 v19, 0x18

    iget-object v14, v0, LPoseTrack_ULOuGBIy;->LyrUgTu:Lfz3a4;

    iget-boolean v3, v0, LPoseTrack_ULOuGBIy;->wZgCypW:Z

    const/16 v17, 0x0

    move-object/from16 v18, v2

    move/from16 v16, v3

    invoke-static/range {v13 .. v19}, Landroidx/compose/foundation/X5PRUel;->UgSSdblux(LxxxBs8;Lfz3a4;LhUwKQA0KD;ZLwiscaxPx;LOeH2scV0n;I)LxxxBs8;

    move-result-object v2

    invoke-static {v2}, LEffectDef_t4;->l844Z(LxxxBs8;)LxxxBs8;

    move-result-object v2

    sget-object v3, LDepthMeshTextureRenderer;->QVd7WzeM:LdJrprtRJ;

    invoke-static {v3, v6}, Lwu3fxQOM;->ul9uLJUM(LnLLrn971;Z)LBrWb7v;

    move-result-object v3

    invoke-static {v1}, LTimeline_lEaEuxc;->YjE2wtb2(LPoseTrack_A9wpCYS;)I

    move-result v4

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v7

    invoke-static {v1, v2}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v2

    sget-object v8, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    iget-boolean v9, v1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v9, :cond_1

    invoke-virtual {v1, v8}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_1
    sget-object v8, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v8, v3}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v3, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v3, v7}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v3, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v7, v1, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v7, :cond_2

    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3

    :cond_2
    invoke-static {v4, v1, v4, v3}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_3
    sget-object v3, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v1, v3, v2}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    iget-object v0, v0, LPoseTrack_ULOuGBIy;->qLct9R1Ik:LPoseTrack_I5TUgJER;

    invoke-static {v5, v0, v1, v6}, LlwH0w;->O6GpiiET(ILPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;Z)V

    goto :goto_2

    :cond_4
    invoke-virtual {v1}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_2
    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method
