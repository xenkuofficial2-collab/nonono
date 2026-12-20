.class public final synthetic Lgt;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt21;


# instance fields
.field public final synthetic AAWjF6fH:LC9ZOf8Kr8;

.field public final synthetic ADIKda:Landroid/content/Context;

.field public final synthetic ETXmI:Z

.field public final synthetic K9OlLG:LvQk05GH;

.field public final synthetic LjzdkTaiR:Lda0;

.field public final synthetic LyrUgTu:LUI_c6;

.field public final synthetic O6GpiiET:Lbn0;

.field public final synthetic QVd7WzeM:Ljava/lang/String;

.field public final synthetic VqSO4Lt:Lcy1;

.field public final synthetic kYyJL6z:LGraphics_he0;

.field public final synthetic qLct9R1Ik:LMediaCodec_y40;

.field public final synthetic rGxYDgGQl:Lzm0;

.field public final synthetic rj2oTU:Lja;

.field public final synthetic v1apS:LUI_nn0;

.field public final synthetic wZgCypW:Ljd;

.field public final synthetic yzolvGg:Z


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;LC9ZOf8Kr8;Ljava/lang/String;ZZLUI_c6;Ljd;LvQk05GH;Lcy1;LMediaCodec_y40;Lja;Lzm0;Lbn0;LUI_nn0;Lda0;LGraphics_he0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lgt;->ADIKda:Landroid/content/Context;

    iput-object p2, p0, Lgt;->AAWjF6fH:LC9ZOf8Kr8;

    iput-object p3, p0, Lgt;->QVd7WzeM:Ljava/lang/String;

    iput-boolean p4, p0, Lgt;->ETXmI:Z

    iput-boolean p5, p0, Lgt;->yzolvGg:Z

    iput-object p6, p0, Lgt;->LyrUgTu:LUI_c6;

    iput-object p7, p0, Lgt;->wZgCypW:Ljd;

    iput-object p8, p0, Lgt;->K9OlLG:LvQk05GH;

    iput-object p9, p0, Lgt;->VqSO4Lt:Lcy1;

    iput-object p10, p0, Lgt;->qLct9R1Ik:LMediaCodec_y40;

    iput-object p11, p0, Lgt;->rj2oTU:Lja;

    iput-object p12, p0, Lgt;->rGxYDgGQl:Lzm0;

    iput-object p13, p0, Lgt;->O6GpiiET:Lbn0;

    iput-object p14, p0, Lgt;->v1apS:LUI_nn0;

    iput-object p15, p0, Lgt;->LjzdkTaiR:Lda0;

    move-object/from16 p1, p16

    iput-object p1, p0, Lgt;->kYyJL6z:LGraphics_he0;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()Ljava/lang/Object;
    .locals 19

    move-object/from16 v0, p0

    iget-object v2, v0, Lgt;->AAWjF6fH:LC9ZOf8Kr8;

    iget-object v3, v0, Lgt;->QVd7WzeM:Ljava/lang/String;

    iget-boolean v4, v0, Lgt;->ETXmI:Z

    iget-boolean v14, v0, Lgt;->yzolvGg:Z

    iget-object v15, v0, Lgt;->kYyJL6z:LGraphics_he0;

    iget-object v1, v0, Lgt;->LjzdkTaiR:Lda0;

    iget-object v8, v0, Lgt;->VqSO4Lt:Lcy1;

    iget-object v9, v0, Lgt;->qLct9R1Ik:LMediaCodec_y40;

    iget-object v7, v0, Lgt;->rj2oTU:Lja;

    iget-object v11, v0, Lgt;->rGxYDgGQl:Lzm0;

    iget-object v12, v0, Lgt;->O6GpiiET:Lbn0;

    iget-object v13, v0, Lgt;->v1apS:LUI_nn0;

    iget-object v5, v0, Lgt;->LyrUgTu:LUI_c6;

    iget-object v6, v0, Lgt;->wZgCypW:Ljd;

    move-object v10, v7

    iget-object v7, v0, Lgt;->K9OlLG:LvQk05GH;

    iget-object v0, v0, Lgt;->ADIKda:Landroid/content/Context;

    const/16 v16, 0x108

    :try_start_0
    invoke-static/range {v16 .. v16}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    move/from16 v16, v14

    new-instance v14, LUI_lt;

    sget v17, LGraphics_st;->nATouEU:I

    move-object/from16 v17, v1

    new-instance v1, Lgu;

    invoke-direct {v1, v0}, Landroid/content/MutableContextWrapper;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v0}, Lgu;->setBaseContext(Landroid/content/Context;)V

    new-instance v0, LGraphics_st;

    move-object/from16 v18, v15

    move-object/from16 v15, v17

    invoke-direct/range {v0 .. v13}, LGraphics_st;-><init>(Lgu;LC9ZOf8Kr8;Ljava/lang/String;ZLUI_c6;Ljd;LvQk05GH;Lcy1;LMediaCodec_y40;Lja;Lzm0;Lbn0;LUI_nn0;)V

    invoke-direct {v14, v0, v15}, LUI_lt;-><init>(LGraphics_st;Lda0;)V

    sget-object v0, Lh32;->YjE2wtb2:Lh32;

    iget-object v0, v0, Lh32;->UgSSdblux:Ljz1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LGraphics_xt;

    new-instance v9, Lnl;

    invoke-virtual {v14}, LUI_lt;->tGbU5au()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Llc;

    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Llc;-><init>(Landroid/content/Context;I)V

    invoke-direct {v9, v14, v0, v1}, Lnl;-><init>(LUI_lt;Landroid/content/Context;Llc;)V

    move-object v7, v10

    move-object v6, v14

    move/from16 v8, v16

    move-object/from16 v10, v18

    invoke-direct/range {v5 .. v10}, LGraphics_xt;-><init>(LUI_lt;Lja;ZLnl;LGraphics_he0;)V

    invoke-interface {v6, v5}, LUI_zs;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    new-instance v0, LUI_ys;

    invoke-direct {v0, v6}, LUI_ys;-><init>(LUI_lt;)V

    invoke-interface {v6, v0}, LUI_zs;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    return-object v6

    :catchall_0
    move-exception v0

    invoke-static {}, Landroid/net/TrafficStats;->clearThreadStatsTag()V

    throw v0
.end method
