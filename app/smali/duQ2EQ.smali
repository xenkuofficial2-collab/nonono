.class public abstract LduQ2EQ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LDataModel_yluye;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDataModel_yluye;

    sget-object v1, LiSrlW8ZYG;->ADIKda:LiSrlW8ZYG;

    invoke-direct {v0, v1, v1}, LDataModel_yluye;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v0, LduQ2EQ;->f6rOkeW:LDataModel_yluye;

    return-void
.end method

.method public static final f6rOkeW(LZmx3Uz2p;Ljava/util/List;LPoseTrack_A9wpCYS;I)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    const v4, -0x6af76057

    invoke-virtual {v2, v4}, LPoseTrack_A9wpCYS;->tGbU5au(I)LPoseTrack_A9wpCYS;

    and-int/lit8 v4, v3, 0x6

    if-nez v4, :cond_1

    invoke-virtual {v2, v0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int/2addr v4, v3

    goto :goto_1

    :cond_1
    move v4, v3

    :goto_1
    and-int/lit8 v5, v3, 0x30

    if-nez v5, :cond_3

    invoke-virtual {v2, v1}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v4, v5

    :cond_3
    and-int/lit8 v5, v4, 0x13

    const/16 v6, 0x12

    const/4 v8, 0x1

    if-eq v5, v6, :cond_4

    move v5, v8

    goto :goto_3

    :cond_4
    const/4 v5, 0x0

    :goto_3
    and-int/2addr v4, v8

    invoke-virtual {v2, v4, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_4
    if-ge v5, v4, :cond_9

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LEMVySC3;

    iget-object v9, v6, LEMVySC3;->f6rOkeW:Ljava/lang/Object;

    check-cast v9, LGDlMcAC;

    iget v10, v6, LEMVySC3;->whjgU:I

    iget v6, v6, LEMVySC3;->ezDzCv6:I

    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LFIgRr;->f6rOkeW:Lss1;

    if-ne v11, v12, :cond_5

    sget-object v11, LPoseTrack_Onhx0;->ul9uLJUM:LPoseTrack_Onhx0;

    invoke-virtual {v2, v11}, LPoseTrack_A9wpCYS;->IlzY9q(Ljava/lang/Object;)V

    :cond_5
    check-cast v11, LBrWb7v;

    iget-wide v12, v2, LPoseTrack_A9wpCYS;->UhKhm3qDn:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->yzolvGg()LSLvc5Mh;

    move-result-object v13

    sget-object v14, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    invoke-static {v2, v14}, LEffectDef_wMIEmhTEE;->hnbcH(LPoseTrack_A9wpCYS;LxxxBs8;)LxxxBs8;

    move-result-object v14

    sget-object v15, LmsyZfDThs;->whjgU:LaeKBw8qF;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LaeKBw8qF;->whjgU:LKJ6awnFR5;

    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->WfEYtijf()V

    const/16 v16, 0x0

    iget-boolean v7, v2, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-eqz v7, :cond_6

    invoke-virtual {v2, v15}, LPoseTrack_A9wpCYS;->ETXmI(LOeH2scV0n;)V

    goto :goto_5

    :cond_6
    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->tbvUv()V

    :goto_5
    sget-object v7, LaeKBw8qF;->UgSSdblux:LPoseTrack_B4nhmkOZi;

    invoke-static {v2, v7, v11}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, LaeKBw8qF;->l844Z:LPoseTrack_B4nhmkOZi;

    invoke-static {v2, v7, v13}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    sget-object v7, LaeKBw8qF;->HFMOOd6dn:LPoseTrack_B4nhmkOZi;

    iget-boolean v11, v2, LPoseTrack_A9wpCYS;->w1oFEcp8:Z

    if-nez v11, :cond_7

    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->NypfFTf()Ljava/lang/Object;

    move-result-object v11

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v11, v13}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_8

    :cond_7
    invoke-static {v12, v2, v12, v7}, Lv9PYFr2V;->rGxYDgGQl(ILPoseTrack_A9wpCYS;ILPoseTrack_B4nhmkOZi;)V

    :cond_8
    sget-object v7, LaeKBw8qF;->ul9uLJUM:LPoseTrack_B4nhmkOZi;

    invoke-static {v2, v7, v14}, LUI_s6jImW7A;->qLct9R1Ik(LPoseTrack_A9wpCYS;LHZG6iE9;Ljava/lang/Object;)V

    invoke-virtual {v0, v10, v6}, LZmx3Uz2p;->ezDzCv6(II)LZmx3Uz2p;

    move-result-object v6

    iget-object v6, v6, LZmx3Uz2p;->AAWjF6fH:Ljava/lang/String;

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v9, v6, v2, v7}, LGDlMcAC;->whjgU(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2, v8}, LPoseTrack_A9wpCYS;->VqSO4Lt(Z)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_9
    const/16 v16, 0x0

    goto :goto_6

    :cond_a
    const/16 v16, 0x0

    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_6
    invoke-virtual {v2}, LPoseTrack_A9wpCYS;->v1apS()Ld1j8kzvbl;

    move-result-object v2

    if-eqz v2, :cond_b

    new-instance v4, LPoseTrack_VmFU5i;

    move/from16 v5, v16

    invoke-direct {v4, v0, v1, v3, v5}, LPoseTrack_VmFU5i;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v4, v2, Ld1j8kzvbl;->ul9uLJUM:LHZG6iE9;

    :cond_b
    return-void
.end method
