.class public final Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOeH2scV0n;
.implements LdLG4I;


# static fields
.field public static final INSTANCE:Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;->INSTANCE:Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()Ljava/lang/Object;
    .locals 3

    sget-object v0, LUI_jTFKwsnk9;->VjuiSz15:Landroid/app/Dialog;

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, LUI_rfDOEE8y6;

    const/16 v2, 0xe

    invoke-direct {v1, v2}, LUI_rfDOEE8y6;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    sget-object v0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0}, Lcom/alluka/keyflawx/effects/loader/SuiteOnClick;->f6rOkeW()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
