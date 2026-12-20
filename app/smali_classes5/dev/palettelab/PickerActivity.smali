.class public Ldev/palettelab/PickerActivity;
.super Landroid/app/Activity;
.source "PickerActivity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldev/palettelab/PickerActivity$Callback;
    }
.end annotation


# static fields
.field private static pending:Ldev/palettelab/PickerActivity$Callback;


# instance fields
.field private req:I


# direct methods
.method public constructor <init>()V
    .registers 1

    .prologue
    .line 8
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method public static launch(Landroid/app/Activity;Landroid/content/Intent;ILdev/palettelab/PickerActivity$Callback;)V
    .registers 6

    .prologue
    .line 15
    sput-object p3, Ldev/palettelab/PickerActivity;->pending:Ldev/palettelab/PickerActivity$Callback;

    .line 16
    new-instance v0, Landroid/content/Intent;

    const-class v1, Ldev/palettelab/PickerActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 17
    const-string v1, "pick"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 18
    const-string v1, "req"

    invoke-virtual {v0, v1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 20
    return-void
.end method


# virtual methods
.method protected onActivityResult(IILandroid/content/Intent;)V
    .registers 6

    .prologue
    .line 33
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    .line 34
    sget-object v0, Ldev/palettelab/PickerActivity;->pending:Ldev/palettelab/PickerActivity$Callback;

    .line 35
    const/4 v1, 0x0

    sput-object v1, Ldev/palettelab/PickerActivity;->pending:Ldev/palettelab/PickerActivity$Callback;

    .line 36
    if-eqz v0, :cond_d

    :try_start_a
    invoke-interface {v0, p1, p2, p3}, Ldev/palettelab/PickerActivity$Callback;->onResult(IILandroid/content/Intent;)V
    :try_end_d
    .catchall {:try_start_a .. :try_end_d} :catchall_11

    :cond_d
    invoke-virtual {p0}, Ldev/palettelab/PickerActivity;->finish()V

    .line 37
    return-void

    .line 36
    :catchall_11
    move-exception v0

    invoke-virtual {p0}, Ldev/palettelab/PickerActivity;->finish()V

    throw v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 5

    .prologue
    .line 23
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 24
    invoke-virtual {p0}, Ldev/palettelab/PickerActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "req"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Ldev/palettelab/PickerActivity;->req:I

    .line 25
    if-nez p1, :cond_23

    .line 27
    :try_start_12
    invoke-virtual {p0}, Ldev/palettelab/PickerActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "pick"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object v0

    check-cast v0, Landroid/content/Intent;

    iget v1, p0, Ldev/palettelab/PickerActivity;->req:I

    invoke-virtual {p0, v0, v1}, Ldev/palettelab/PickerActivity;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_23
    .catch Ljava/lang/Throwable; {:try_start_12 .. :try_end_23} :catch_24

    .line 30
    :cond_23
    :goto_23
    return-void

    .line 28
    :catch_24
    move-exception v0

    const/4 v0, 0x0

    sput-object v0, Ldev/palettelab/PickerActivity;->pending:Ldev/palettelab/PickerActivity$Callback;

    invoke-virtual {p0}, Ldev/palettelab/PickerActivity;->finish()V

    goto :goto_23
.end method
